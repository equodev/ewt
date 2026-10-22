import 'dart:convert';
import 'dart:typed_data';

import 'package:ewt_swingevolve_app/ewt_swingevolve_region.dart';
import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:swingflutter/swingflutter.dart';

/// A comm that drops what it sends and lets a test deliver frames as the bridge would.
class _Comm extends SwingCommBase {
  _Comm() {
    markOpen();
  }

  /// Every frame sent, as (channel, decoded payload).
  final sent = <(String, Object?)>[];

  @override
  void rawSend(Uint8List frame) {
    final n = (frame[0] << 8) | frame[1];
    final name = utf8.decode(frame.sublist(2, 2 + n));
    final body = frame.sublist(2 + n);
    sent.add((name, body.isEmpty ? null : codec.decode(body)));
  }

  void deliver(String channel, String body) {
    final name = utf8.encode(channel);
    final payload = utf8.encode(body);
    receiveBinary(Uint8List.fromList(
        [(name.length >> 8) & 0xFF, name.length & 0xFF, ...name, ...payload]));
  }
}

/// Lets the comm's delivery queue run: handlers run as microtasks, not inside [receiveBinary].
Future<void> _drain() => Future<void>.delayed(Duration.zero);

void main() {
  group('applyEnvelope', () {
    test('a full frame replaces the root', () {
      final out = applyEnvelope(null, {
        'kind': 'full',
        'node': {'f': 'Text'},
      });
      expect(out.requestFull, isFalse);
      expect(out.root, {'f': 'Text'});
    });

    test('a patch with no base asks for a full resend', () {
      final out = applyEnvelope(null, {'kind': 'patch', 'ops': []});
      expect(out.requestFull, isTrue);
    });

    test('an unknown kind keeps the root and asks for a full resend', () {
      final root = <String, dynamic>{'f': 'Text'};
      final out = applyEnvelope(root, {'kind': 'bogus'});
      expect(out.requestFull, isTrue);
      expect(out.root, same(root));
    });
  });

  group('ChannelOwners', () {
    test('a re-mounted region keeps its subscription when the old one is disposed', () async {
      final comm = _Comm();
      final owners = ChannelOwners.of(comm);
      final heard = <String>[];
      final oldState = Object();
      final newState = Object();

      owners.subscribe('ForeignRegion/7/subtree', oldState, (_) => heard.add('old'));
      // Flutter re-mounts: the new State subscribes before the old one is disposed.
      owners.subscribe('ForeignRegion/7/subtree', newState, (_) => heard.add('new'));
      owners.unsubscribe('ForeignRegion/7/subtree', oldState);

      comm.deliver('ForeignRegion/7/subtree', '{}');
      await _drain();
      expect(heard, ['new']);
    });

    test('the current owner unsubscribes for real', () async {
      final comm = _Comm();
      final owners = ChannelOwners.of(comm);
      final heard = <String>[];
      final state = Object();

      owners.subscribe('ForeignRegion/7/anim', state, (_) => heard.add('x'));
      owners.unsubscribe('ForeignRegion/7/anim', state);

      comm.deliver('ForeignRegion/7/anim', '{}');
      await _drain();
      expect(heard, isEmpty);
    });

    test('each comm keeps its own owners', () {
      expect(ChannelOwners.of(_Comm()), isNot(same(ChannelOwners.of(_Comm()))));
    });
  });

  testWidgets('a command that arrives before its controller applies once the tree builds it',
      (tester) async {
    final comm = _Comm();
    await tester.pumpWidget(Directionality(
        textDirection: TextDirection.ltr,
        child: EwtSwingEvolveRegion(id: 3, comm: comm)));

    // The motion first — as when a client (re)subscribes and Java replays it behind the snapshot.
    comm.deliver('ForeignRegion/3/anim', '{"ctrlId":1,"action":"repeat","callbackId":1000000,"args":[]}');
    comm.deliver('ForeignRegion/3/subtree', json.encode({
      'kind': 'full',
      'node': {
        't': 'rotationTransitionRotationTransition', 'id': 9, 'c': [],
        'p': {
          'turns': {
            't': 'subAnimatedStateAnimationController', 'id': 1, 'c': [],
            'p': {
              'ctrlId': 1,
              'duration': {'t': 'durationDuration', 'id': 2, 'p': {'milliseconds': 1000}, 'c': []},
            },
          },
        },
      },
    }));
    await tester.pump();
    await tester.pump(const Duration(milliseconds: 250));

    final turns = tester.widget<RotationTransition>(find.byType(RotationTransition)).turns
        as AnimationController;
    expect(turns.isAnimating, isTrue, reason: 'the repeat held for the unbuilt controller ran');
    await tester.pumpWidget(const SizedBox());
  });

  testWidgets('a tap on a decoded button reaches Java on the region callback channel',
      (tester) async {
    final comm = _Comm();
    await tester.pumpWidget(MaterialApp(home: EwtSwingEvolveRegion(id: 4, comm: comm)));
    comm.deliver('ForeignRegion/4/subtree', json.encode({
      'kind': 'full',
      'node': {
        't': 'filledButtonFilledButton', 'id': 1, 'c': [],
        'p': {
          'onPressed': 7,
          'child': {'t': 'textText', 'id': 2, 'c': [], 'p': {'data': 'Go'}},
        },
      },
    }));
    await tester.pump();
    comm.sent.clear();

    await tester.tap(find.text('Go'));
    await tester.pump();

    final callbacks = comm.sent.where((f) => f.$1 == 'ForeignRegion/4/callback').toList();
    expect(callbacks, hasLength(1));
    expect(callbacks.single.$2, [7], reason: 'the payload EwtSwingRegion.resolveCallback reads');
  });
}
