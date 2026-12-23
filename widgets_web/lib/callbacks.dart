// EWT web callback wiring. Pure Dart, comm-free: the region injects a sink that forwards a
// callback id (and any value arg) over the Evolve comm; generated decoders call these helpers.
import 'package:flutter/widgets.dart';

typedef EwtCallbackSink = void Function(int callbackId, List<Object?> args);

// Set by the region immediately before decoding its subtree, cleared after. Decode is
// synchronous, so each wired closure captures its own region's sink.
EwtCallbackSink? ewtActiveCallbackSink;

// Zero-arg callback: sends [id] (no args). Null when Java sent no id (the callback is unset), so
// the widget sees the same null it gets on desktop; a no-op when there is an id but no sink.
VoidCallback? ewtWireCallback(Object? id) {
  if (id is! int) return null;
  final sink = ewtActiveCallbackSink;
  if (sink == null) return () {};
  return () => sink(id, const []);
}

// Value callback (bool/String/num): sends [id, value]. Typed as void Function(dynamic) so it is
// assignable to ValueChanged<bool> and ValueChanged<String>. Null when Java sent no id; a no-op
// when there is an id but no sink.
void Function(dynamic)? ewtWireValueCallback(Object? id) {
  if (id is! int) return null;
  final sink = ewtActiveCallbackSink;
  if (sink == null) return (_) {};
  return (v) => sink(id, [v]);
}

// Pointer callback: sends [id, fields], the fields Java's PointerEvent exposes. Typed on the
// PointerEvent base so it is assignable to every PointerXxxEventListener. Null when Java sent no
// id (the callback is unset), so the widget keeps its default as on desktop; a no-op with no sink.
void Function(PointerEvent)? ewtWirePointerCallback(Object? id) {
  if (id is! int) return null;
  final sink = ewtActiveCallbackSink;
  if (sink == null) return (_) {};
  return (e) => sink(id, [ewtPointerEventFields(e)]);
}

Map<String, Object> ewtPointerEventFields(PointerEvent e) => {
      'position': [e.position.dx, e.position.dy],
      'delta': [e.delta.dx, e.delta.dy],
      'pointer': e.pointer,
      'buttons': e.buttons,
      'down': e.down,
      'pressure': e.pressure,
      'distance': e.distance,
      'size': e.size,
    };

// The region's BuildContext, bound during the synchronous decode so context-resolving decoders
// (e.g. themeOf -> Theme.of(context)) resolve against the real widget tree.
BuildContext? ewtActiveBuildContext;

// Set by EwtWebRegion before decoding an animated subtree so subAnimatedStateAnimationController
// nodes can create AnimationControllers with a real vsync. Cleared after decode.
TickerProvider? ewtActiveTickerProvider;

// Shared controller registry for the region being decoded: maps Java-assigned ctrlId to the
// live Dart AnimationController. Persists across rebuilds so controllers are not recreated.
Map<int, AnimationController>? ewtActiveControllerRegistry;
