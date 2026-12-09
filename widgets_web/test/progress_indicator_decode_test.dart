import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:widgets_web/factories_web_gen.dart';
import 'package:widgets_web/widgets_web.dart';

// A widget with an optional Animation param (ProgressIndicator.valueColor, SnackBar.animation,
// Image.opacity) had no web decoder at all: the generator kept every Animation param off the web,
// so a Java `CircularProgressIndicator().color(...)` logged `no decoder for factory
// "circularProgressIndicatorCircularProgressIndicator"` and drew nothing where the spinner goes.

/// Node map helper: mirrors the EwtNodeJson format produced by SerializingWidgetConstructors.
Map<String, dynamic> n(String type, Map<String, dynamic> params) =>
    {'t': type, 'id': 0, 'p': params, 'c': []};

const _accent = Color(0xFFFF433B);

Map<String, dynamic> spinner() => n('circularProgressIndicatorCircularProgressIndicator', {
      'color': n('colorColor', {'value': _accent.toARGB32()}),
    });

void main() {
  test('CircularProgressIndicator decodes with its colour, indeterminate', () {
    final w = decodeEwtNode(spinner());
    expect(w, isA<CircularProgressIndicator>());
    final indicator = w as CircularProgressIndicator;
    expect(indicator.color, _accent);
    expect(indicator.value, isNull);
    expect(indicator.valueColor, isNull);
  });

  testWidgets('the decoded spinner paints its arc in its colour', (tester) async {
    await tester.pumpWidget(MaterialApp(home: Center(child: decodeEwtWidget(spinner()))));
    // Indeterminate: it never settles, so advance the animation instead of pumpAndSettle.
    await tester.pump(const Duration(milliseconds: 300));
    expect(find.byType(CircularProgressIndicator), findsOneWidget);
    expect(tester.firstRenderObject(find.byType(CircularProgressIndicator)),
        paints..arc(color: _accent));
  });

  group('valueColor', () {
    // No Animation<Color?> producer is in the table yet; a test-only one stands in for it, to
    // prove the decoder casts to the param's own type (`as Animation` would be
    // Animation<dynamic> and fail).
    const stopped = 'testAlwaysStoppedColorAnimation';
    setUp(() => webFactories[stopped] =
        (p) => AlwaysStoppedAnimation<Color?>(decodeEwtNode(p['color'] as Map<String, dynamic>) as Color));
    tearDown(() => webFactories.remove(stopped));

    test('decodes as an Animation<Color?>', () {
      final w = decodeEwtNode(n('circularProgressIndicatorCircularProgressIndicator', {
        'valueColor': n(stopped, {'color': n('colorColor', {'value': _accent.toARGB32()})}),
      })) as CircularProgressIndicator;
      expect(w.valueColor, isA<Animation<Color?>>());
      expect(w.valueColor!.value, _accent);
    });
  });

  test('the other progress indicators decode too', () {
    expect(decodeEwtNode(n('circularProgressIndicatorAdaptive', {})), isA<CircularProgressIndicator>());
    expect(decodeEwtNode(n('linearProgressIndicatorLinearProgressIndicator', {'value': 0.4})),
        isA<LinearProgressIndicator>());
    expect(decodeEwtNode(n('refreshProgressIndicatorRefreshProgressIndicator', {})),
        isA<RefreshProgressIndicator>());
  });
}
