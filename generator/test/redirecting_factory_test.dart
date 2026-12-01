// A redirecting factory declares its params without defaults; the values live
// on the constructor it forwards to. The Dart factory has to honor them, or
// it passes null to a non-nullable param and the widget cannot be built
// unless the caller sets every one (AlertDialog.adaptive).

import 'package:analyzer/dart/element/element.dart';
import 'package:generator/gen.dart';
import 'package:generator/types.dart';
import 'package:test/test.dart';

import '../bin/generator.dart' show widgetsToGenerate;

Future<void> main() async {
  late String dart;
  setUpAll(() async {
    final (classes, _) = await widgetsToGenerate('test/fixtures/index_redirecting.dart');
    final widgets = classes.toList();
    final types = Types(widgets);
    final alertDialog = widgets.firstWhere((w) => w.name == 'AlertDialog');
    final gen = types.getGen(alertDialog) as WidgetGen..gen();
    final all = gen.genDartFactories();
    final start = all.indexOf(' alertDialogAdaptive(');
    dart = all.substring(start, all.indexOf('\n}', start));
  });

  test('a default stated on the redirect target is used', () {
    expect(dart, contains('insetAnimationDuration.objOr(const Duration(milliseconds: 100))'));
    expect(dart, contains('insetAnimationCurve.objOr(Curves.decelerate)'));
  });

  test('a non-nullable param with no default anywhere is left out when unset', () {
    expect(dart, contains('final w = insetPadding == ffi.nullptr'));
    // One call without the argument, one with it.
    expect('AlertDialog.adaptive('.allMatches(dart).length, 2);
    expect('insetPadding: '.allMatches(dart).length, 1);
  });

  test('null is never passed for a non-nullable param', () {
    expect(dart, isNot(contains('insetAnimationDuration.objOr(null)')));
    expect(dart, isNot(contains('insetAnimationCurve.objOr(null)')));
  });
}
