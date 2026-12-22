import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:widgets_web/widgets_web.dart';

Map<String, dynamic> _text(int id) => {'t': 'textText', 'id': id, 'p': {'data': 'x'}};

void main() {
  setUp(() => ewtActiveCallbackSink = (_, __) {});
  tearDown(() => ewtActiveCallbackSink = null);

  test('InkWell with no callback keys decodes every callback to null', () {
    final w = decodeEwtNode({
      't': 'inkWellInkWell',
      'id': 1,
      'p': {'child': _text(2)},
    }) as InkWell;
    expect(w.onTap, isNull);
    expect(w.onDoubleTap, isNull);
    expect(w.onLongPress, isNull);
    expect(w.onTapDown, isNull);
    expect(w.onHover, isNull);
  });

  test('InkWell with only onTap keeps onDoubleTap null', () {
    final w = decodeEwtNode({
      't': 'inkWellInkWell',
      'id': 1,
      'p': {'onTap': 4, 'child': _text(2)},
    }) as InkWell;
    expect(w.onTap, isNotNull);
    expect(w.onDoubleTap, isNull);
  });

  test('GestureDetector with only onTap keeps the double-tap callbacks null', () {
    final w = decodeEwtNode({
      't': 'gestureDetectorGestureDetector',
      'id': 1,
      'p': {'onTap': 4, 'child': _text(2)},
    }) as GestureDetector;
    expect(w.onTap, isNotNull);
    expect(w.onDoubleTap, isNull);
    expect(w.onDoubleTapDown, isNull);
    expect(w.onDoubleTapCancel, isNull);
  });

  test('FilledButton with no onPressed key is disabled', () {
    final w = decodeEwtNode({
      't': 'filledButtonFilledButton',
      'id': 1,
      'p': {'child': _text(2)},
    }) as FilledButton;
    expect(w.onPressed, isNull);
    expect(w.enabled, isFalse);
  });

  test('Switch with no onChanged key is disabled', () {
    final w = decodeEwtNode({
      't': 'switch_Switch_',
      'id': 1,
      'p': {'value': true},
    }) as Switch;
    expect(w.onChanged, isNull);
  });

  test('an arg-carrying callback Java set stays non-null', () {
    final w = decodeEwtNode({
      't': 'gestureDetectorGestureDetector',
      'id': 1,
      'p': {'onTapDown': 9, 'child': _text(2)},
    }) as GestureDetector;
    expect(w.onTapDown, isNotNull);
  });

  testWidgets('a tap on InkWell(onTap) fires without the double-tap wait', (tester) async {
    final calls = <int>[];
    ewtActiveCallbackSink = (id, _) => calls.add(id);
    final w = decodeEwtNode({
      't': 'inkWellInkWell',
      'id': 1,
      'p': {'onTap': 4, 'child': _text(2)},
    }) as Widget;
    await tester.pumpWidget(MaterialApp(home: Material(child: Center(child: w))));
    await tester.tap(find.byType(InkWell));
    await tester.pump();
    expect(calls, [4]);
  });
}
