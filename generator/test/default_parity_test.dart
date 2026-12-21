// The default-parity audit on real Flutter constructors: which unset params
// it reports as losing their default, and which it must not.

import 'package:analyzer/dart/element/element.dart';
import 'package:generator/gen.dart';
import 'package:generator/report/default_parity.dart';
import 'package:generator/report/gen_trace.dart';
import 'package:generator/types.dart';
import 'package:test/test.dart';

import '../bin/generator.dart' show widgetsToGenerate;

Future<void> main() async {
  late List<String> losses;

  setUpAll(() async {
    final (classes, _) = await widgetsToGenerate('test/fixtures/index_default_parity.dart');
    final widgets = classes.toList();
    final types = Types(widgets);
    final trace = GenTrace();
    GenTrace.current = trace;
    for (final w in widgets) {
      final gen = types.getGen(w);
      if (gen is WidgetGen) gen.gen();
    }
    GenTrace.current = null;
    losses = DefaultParity.losses(types, trace);
  });

  bool reports(String param) => losses.any((l) => l.startsWith('$param: '));

  test('a nullable param with a non-null default is reported: unset passes null', () {
    // Transform.rotate({..., this.alignment = Alignment.center, ...}) on an AlignmentGeometry? field.
    expect(losses, contains('Transform.rotate(alignment): default Alignment.center, unset passes null'));
    // Positioned.fill({this.left = 0.0, ...}) on double? fields.
    expect(reports('Positioned.fill(left)'), isTrue);
  });

  test('a nullable enum with a default is reported too', () {
    // FilledButton({..., super.clipBehavior = Clip.none, ...}) on a Clip? param.
    expect(reports('FilledButton(clipBehavior)'), isTrue);
  });

  test('a non-nullable param keeps its default and is not reported', () {
    // Opacity.alwaysIncludeSemantics = false, Transform.rotate.transformHitTests = true.
    expect(reports('Opacity(alwaysIncludeSemantics)'), isFalse);
    expect(reports('Transform.rotate(transformHitTests)'), isFalse);
  });

  test('a nullable param without a default is not reported: null is its value', () {
    expect(reports('Transform.rotate(origin)'), isFalse);
    expect(reports('Positioned(left)'), isFalse);
  });

  test('the rendered file states its count and one line per param', () {
    final text = DefaultParity.render(losses);
    expect(text, contains('# ${losses.length} params.'));
    expect(text.split('\n').where((l) => l.contains('unset passes')).length, losses.length);
  });
}
