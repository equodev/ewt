// A comm-fed EWT region for Swing-Evolve: subscribes to the region's per-region subtree channel
// on the SESSION comm (handed in by swing-evolve's foreignRegionBuilder) and rebuilds the EWT
// subtree from the serialized node tree. The mirror image of evolve-app's EwtWebRegion — kept in
// step with it — but driven over swing-evolve's instance comm (SwingCommBase) rather than Evolve's
// static EquoCommService, and keyed on the ForeignRegion/<compId>/… channels (swing-evolve
// ADR-040). Contains failures to this region.
import 'dart:async';
import 'dart:convert';
import 'dart:typed_data';

import 'package:flutter/material.dart';
import 'package:swingflutter/swingflutter.dart';
import 'package:widgets_web/widgets_web.dart';

/// Outcome of applying one transport envelope: the new retained root, and whether the region
/// must ask Java for a full resend (patch arrived with no base, or a path failed to resolve).
class EnvelopeOutcome {
  final Map<String, dynamic>? root;
  final bool requestFull;
  const EnvelopeOutcome(this.root, this.requestFull);
}

EnvelopeOutcome applyEnvelope(
    Map<String, dynamic>? root, Map<String, dynamic> env) {
  final kind = env['kind'];
  if (kind == 'full') {
    return EnvelopeOutcome((env['node'] as Map).cast<String, dynamic>(), false);
  }
  if (kind == 'patch') {
    if (root == null) return EnvelopeOutcome(null, true);
    return EnvelopeOutcome(applyPatch(root, env['ops'] as List<dynamic>), false);
  }
  return EnvelopeOutcome(root, true); // unknown kind -> desync, request a full snapshot
}

/// Per-channel subscriptions on one comm that only their current owner can drop.
///
/// The comm keeps one raw handler per channel and `remove` drops whichever is registered. When
/// Flutter re-mounts a region (the new State subscribes before the old one is disposed), the old
/// State's `dispose` would unsubscribe the new one, and every later frame on that channel would go
/// unheard: the region stays empty with no error. Only the State that subscribed last unsubscribes.
class ChannelOwners {
  final SwingCommBase _comm;
  final Map<String, Object> _owners = {};

  ChannelOwners._(this._comm);

  static final Expando<ChannelOwners> _perComm = Expando('ChannelOwners');

  /// The owners table of [comm]; one per comm, since each comm keeps its own handlers.
  static ChannelOwners of(SwingCommBase comm) =>
      _perComm[comm] ??= ChannelOwners._(comm);

  void subscribe(String channel, Object owner, void Function(Uint8List) handler) {
    _owners[channel] = owner;
    _comm.onBytes(channel, handler);
  }

  void unsubscribe(String channel, Object owner) {
    if (!identical(_owners[channel], owner)) return;
    _owners.remove(channel);
    _comm.remove(channel);
  }
}

class EwtSwingEvolveRegion extends StatefulWidget {
  final int id;
  final SwingCommBase comm;
  const EwtSwingEvolveRegion({super.key, required this.id, required this.comm});

  @override
  State<EwtSwingEvolveRegion> createState() => _EwtSwingEvolveRegionState();
}

class _EwtSwingEvolveRegionState extends State<EwtSwingEvolveRegion>
    with TickerProviderStateMixin {
  Map<String, dynamic>? _root;
  // Bumped with every node tree applied. The decoded subtree is retained between two of them, so
  // a mirror rebuild around this region (a Swing relayout) does not decode the whole map again.
  int _generation = 0;
  late final String _subtreeChannel = 'ForeignRegion/${widget.id}/subtree';
  late final String _animChannel = 'ForeignRegion/${widget.id}/anim';
  late final String _callbackChannel = 'ForeignRegion/${widget.id}/callback';
  late final ChannelOwners _channels = ChannelOwners.of(widget.comm);

  /// Persists across rebuilds: maps Java ctrlId → live Dart AnimationController.
  final Map<int, AnimationController> _controllers = {};

  /// Commands for a controller the tree has not created yet. A command can arrive right behind
  /// the snapshot that declares its controller, before the build that decodes it; it is applied
  /// once that build has run.
  final List<Map<String, dynamic>> _pendingAnims = [];

  @override
  void initState() {
    super.initState();
    _channels.subscribe(_subtreeChannel, this, _onSubtree);
    _channels.subscribe(_animChannel, this, _onAnimCommand);
    // Ask the Java side to (re)send this region's subtree now that our handler is registered, so a
    // first frame flushed from the comm buffer before we subscribed is not lost.
    _requestFull();
  }

  void _requestFull() => widget.comm.send('$_subtreeChannel/request');

  /// Sends a typed callback payload. The session codec (MessagePack primary) encodes the array and
  /// the Java side decodes it with Object.class — a List — exactly as the Evolve callback path does.
  void _sendCallback(List<Object?> payload) => widget.comm.send(_callbackChannel, payload);

  void _onSubtree(Uint8List bytes) {
    try {
      final env = json.decode(utf8.decode(bytes)) as Map<String, dynamic>;
      final outcome = applyEnvelope(_root, env);
      if (outcome.requestFull) {
        _requestFull();
        return;
      }
      setState(() {
        _root = outcome.root;
        _generation++;
      });
    } catch (e, st) {
      debugPrint('EWT swing-evolve region ${widget.id} subtree failed: $e\n$st');
      _requestFull();
    }
  }

  void _onAnimCommand(Uint8List bytes) {
    try {
      _applyAnimCommand(json.decode(utf8.decode(bytes)) as Map<String, dynamic>, deferUnknown: true);
    } catch (e, st) {
      debugPrint('EWT swing-evolve region ${widget.id} anim command failed: $e\n$st');
    }
  }

  /// Applies the commands held for controllers the last build has now created; one still unknown
  /// is dropped (its Future completed so the Java caller does not hang).
  void _drainPendingAnims() {
    if (!mounted || _pendingAnims.isEmpty) return;
    final held = List.of(_pendingAnims);
    _pendingAnims.clear();
    for (final cmd in held) {
      try {
        _applyAnimCommand(cmd, deferUnknown: false);
      } catch (e, st) {
        debugPrint('EWT swing-evolve region ${widget.id} anim command failed: $e\n$st');
      }
    }
  }

  void _applyAnimCommand(Map<String, dynamic> cmd, {required bool deferUnknown}) {
    final ctrlId = cmd['ctrlId'] as int;
    final action = cmd['action'] as String;
    final ctrl = _controllers[ctrlId];
    if (ctrl == null) {
      if (deferUnknown) {
        _pendingAnims.add(cmd);
        // Whether or not a tree is on its way, give the next frame's build the chance to create it.
        WidgetsBinding.instance.addPostFrameCallback((_) => _drainPendingAnims());
        WidgetsBinding.instance.scheduleFrame();
        return;
      }
      debugPrint('EWT swing-evolve anim: unknown ctrlId=$ctrlId action=$action');
      _maybeReplyCallback(cmd);
      return;
    }

    // Async format: `{"ctrlId":..,"action":"..","callbackId":..,"args":[..]}`. The action's
    // Future completes the Java-side one through the callback channel.
    if (cmd.containsKey('callbackId')) {
      final args = (cmd['args'] as List?) ?? const [];
      final fut = _invokeAsyncAction(ctrl, action, args);
      if (fut == null) {
        debugPrint('EWT swing-evolve anim: unknown async action=$action');
        _maybeReplyCallback(cmd);
        return;
      }
      fut.whenComplete(() => _maybeReplyCallback(cmd));
      return;
    }

    // Void format: setters carry their value as `action:<primitive>`.
    if (action.startsWith('setDuration:')) {
      ctrl.duration = Duration(milliseconds: int.parse(action.substring('setDuration:'.length)));
    } else if (action.startsWith('setReverseDuration:')) {
      ctrl.reverseDuration =
          Duration(milliseconds: int.parse(action.substring('setReverseDuration:'.length)));
    } else if (action.startsWith('setValue:')) {
      ctrl.value = double.parse(action.substring('setValue:'.length));
    } else if (action.startsWith('addStatusListener:')) {
      // The Java side holds the listener; echo each AnimationStatus change back by its
      // (negative) listener id so the receive side routes it to the registered sink.
      final listenerId = int.parse(action.substring('addStatusListener:'.length));
      ctrl.addStatusListener((status) => _sendCallback(<Object?>[listenerId, status.index]));
    } else {
      switch (action) {
        case 'stop': ctrl.stop();
        case 'reset': ctrl.reset();
        case 'repeat:reverse': ctrl.repeat(reverse: true);
        default: debugPrint('EWT swing-evolve anim: unknown action=$action');
      }
    }
  }

  /// Dispatches an async command by name; null if the action name is not recognized.
  Future<void>? _invokeAsyncAction(AnimationController ctrl, String action, List<dynamic> args) {
    switch (action) {
      case 'forward':
        return ctrl.forward();
      case 'reverse':
        return ctrl.reverse();
      case 'repeat':
        return ctrl.repeat();
      case 'toggle':
        return ctrl.toggle();
      case 'fling':
        return ctrl.fling(velocity: args.isNotEmpty ? (args[0] as num).toDouble() : 1.0);
      case 'animateTo':
        return ctrl.animateTo((args[0] as num).toDouble(),
            duration: Duration(milliseconds: (args[1] as num).toInt()));
      case 'animateBack':
        return ctrl.animateBack((args[0] as num).toDouble(),
            duration: Duration(milliseconds: (args[1] as num).toInt()));
      default:
        return null;
    }
  }

  /// Completes the Java-side Future of an async command, also when it failed here: the caller must
  /// not hang (the channel has no error variant yet; the debugPrint above says what went wrong).
  void _maybeReplyCallback(Map<String, dynamic> cmd) {
    final cbId = cmd['callbackId'];
    if (cbId is! int) return;
    _sendCallback(<Object?>[cbId, null]);
  }

  @override
  void dispose() {
    _channels.unsubscribe(_subtreeChannel, this);
    _channels.unsubscribe(_animChannel, this);
    for (final c in _controllers.values) {
      c.dispose();
    }
    _controllers.clear();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    final root = _root;
    if (root == null) return const SizedBox.shrink();
    return EwtRetainedSubtree(
      generation: _generation,
      builder: (context) => ClipRect(child: _decode(root, context)),
    );
  }

  Widget _decode(Map<String, dynamic> root, BuildContext context) {
    // Bind region globals for the synchronous decode: callback sink, build context, and the
    // animated-state ticker/registry so controller factories can wire up.
    ewtActiveBuildContext = context;
    ewtActiveCallbackSink = (cid, args) => _sendCallback([cid, ...args]);
    ewtActiveTickerProvider = this;
    ewtActiveControllerRegistry = _controllers;
    try {
      return decodeEwtWidget(root);
    } finally {
      ewtActiveCallbackSink = null;
      ewtActiveBuildContext = null;
      ewtActiveTickerProvider = null;
      ewtActiveControllerRegistry = null;
    }
  }
}
