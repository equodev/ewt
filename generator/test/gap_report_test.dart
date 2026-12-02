// The gap report reads the generator without changing it: these tests pin
// what it reports for real Flutter types, and that asking never leaks into
// the emission (no new `warn:` lines, no changed widget set).

import 'dart:io';

import 'package:analyzer/dart/analysis/results.dart';
import 'package:analyzer/dart/element/element.dart';
import 'package:analyzer/dart/element/type.dart';
import 'package:generator/report/gap_analysis.dart';
import 'package:generator/report/gap_report.dart';
import 'package:generator/report/gen_trace.dart';
import 'package:generator/report/widget_universe.dart';
import 'package:generator/types.dart';
import 'package:path/path.dart' as path;
import 'package:test/test.dart';

import '../bin/generator.dart' show widgetsToGenerate;

Future<void> main() async {
  late Types types;
  late WidgetUniverse universe;
  late GapAnalysis analysis;
  late List<ClassElement> fixture;

  setUpAll(() async {
    final (classes, _) = await widgetsToGenerate('test/fixtures/index_min.dart');
    types = Types(classes);
    final session = types.widgetElement!.session!;
    universe = await WidgetUniverse.load(session);
    analysis = GapAnalysis(types, types.widgets.toSet(), universe.classes);
    final lib = await session.getResolvedLibrary(path.absolute('test/fixtures/gap_fixture.dart'));
    fixture = (lib as ResolvedLibraryResult).element.classes;
  });

  ClassElement fx(String name) => fixture.firstWhere((c) => c.name == name);

  /// A fresh analysis over Flutter plus the fixture, so memoized answers from
  /// other tests can't hide an order dependence.
  GapAnalysis fresh() => GapAnalysis(types, types.widgets.toSet(), [...universe.classes, ...fixture]);

  ClassElement cls(String name) => universe.classes.firstWhere((c) => c.name == name);
  DartType field(String owner, String name) => cls(owner).fields.firstWhere((f) => f.name == name).type;
  DartType ctorParam(String owner, String name, {String ctor = 'new'}) => cls(owner)
      .constructors
      .firstWhere((c) => (c.name ?? 'new') == ctor)
      .formalParameters
      .firstWhere((p) => p.name == name)
      .type;
  Set<String> keys(Iterable<Leaf> leaves) => leaves.map((l) => l.key).toSet();

  group('sandbox', () {
    test('asking records nothing in the sets the emission prints from', () {
      final unsupported = types.unsupportedTypes;
      final before = {...unsupported};
      analysis.leavesOf(field('SliderThemeData', 'thumbSelector'));
      expect(identical(types.unsupportedTypes, unsupported), isTrue);
      expect(types.unsupportedTypes, before);
    });

    test('isolated puts every set back even when the body throws', () {
      final unsupported = types.unsupportedTypes;
      final required = types.requiredTypes;
      final widgets = types.widgets;
      expect(() => analysis.isolated(() => throw StateError('boom'), extra: [cls('Size')]), throwsStateError);
      expect(identical(types.unsupportedTypes, unsupported), isTrue);
      expect(identical(types.requiredTypes, required), isTrue);
      expect(identical(types.widgets, widgets), isTrue);
    });

    test('an extra class is supported only inside its sandbox', () {
      final size = cls('Size').thisType;
      expect(analysis.supported(size), isFalse);
      expect(analysis.supportedWith(size, [cls('Size')]), isTrue);
      // Straight to the generator's predicate, past the analysis memo.
      expect(analysis.isolated(() => types.supportedType(size)), isFalse);
    });
  });

  group('decompose', () {
    test('a 6-arg callback reports every missing piece and its arity, not just the first', () {
      // Thumb? Function(TextDirection, RangeValues, double, Size, Size, double)
      final leaves = analysis.leavesOf(field('SliderThemeData', 'thumbSelector'));
      expect(keys(leaves), containsAll(['RangeValues', 'Size', 'fn-arity:6']));
      expect(leaves.firstWhere((l) => l.key == 'fn-arity:6').category, GapCategory.functionShape);
    });

    test('a callback with every param supported is still unsupported past five args', () {
      final sixInts = fx('SixArgHolder').fields.firstWhere((f) => f.name == 'callback').type;
      expect(analysis.isolated(() => types.supportedType(sixInts)), isFalse);
      expect(keys(analysis.leavesOf(sixInts)), {'fn-arity:6'});
    });

    test('a Map<int, X> is only as supported as X', () {
      final columnWidths = field('Table', 'columnWidths');
      expect(analysis.supported(columnWidths), isFalse);
      final leaf = analysis.leavesOf(columnWidths).single;
      expect(leaf.key, 'TableColumnWidth');
      expect(leaf.category, GapCategory.missingAbstract);
    });

    test('List<double> is a container shape, not a missing class', () {
      final leaves = analysis.leavesOf(ctorParam('ColorFilter', 'matrix', ctor: 'matrix'));
      expect(keys(leaves), {'container:List<double>'});
      expect(leaves.single.category, GapCategory.containerShape);
    });

    test('an abstract type is satisfied through its cheapest concrete subclass', () {
      final provider = cls('ImageProvider');
      final via = analysis.resolveAbstract(provider);
      expect(via.category, GapCategory.missingAbstract);
      final costs = [
        for (final s in universe.classes)
          if (!s.isAbstract && s.allSupertypes.any((t) => t.element == provider))
            if (analysis.planFor(s).cost case final c?) c,
      ];
      expect(costs.length, greaterThan(1));
      expect(analysis.planFor(via.subclass!).cost, costs.reduce((a, b) => a < b ? a : b));
    });

    test('controllers and states are their own category', () {
      expect(analysis.classLeaf(cls('ScrollController')).category, GapCategory.controllerOrState);
      expect(analysis.classLeaf(cls('MenuController')).category, GapCategory.controllerOrState);
    });
  });

  group('plans', () {
    test('a widget whose required params are all supported is level 0', () {
      final plan = analysis.planFor(cls('Opacity'));
      expect(plan.items, isEmpty);
      expect(plan.cost, 0);
      expect(plan.level, 0);
    });

    test('a missing class enters the plan one level below the widget', () {
      final plan = analysis.planFor(cls('SizedOverflowBox'));
      expect(keys(plan.items), contains('Size'));
      expect(plan.level, 1);
      expect(plan.cost, greaterThanOrEqualTo(1));
      expect(analysis.planFor(cls('Size')).level, 0);
    });

    test('a required param typed with a specific widget is a dependency', () {
      final plan = analysis.planFor(cls('CupertinoTabScaffold'));
      final tabBar = plan.items.firstWhere((i) => i.key == 'CupertinoTabBar');
      expect(tabBar.category, GapCategory.missingWidget);
    });

    test('a static lookup that takes a BuildContext is not a way to build the widget', () {
      final plan = analysis.planFor(cls('Router'));
      expect(plan.via?.name, isNot('of'));
      expect(plan.via?.name, isNot('maybeOf'));
    });

    test('a class with nothing to call is deferred', () {
      final plan = analysis.planFor(cls('View'));
      expect(plan.isDeferred, isTrue);
    });
  });

  group('loops', () {
    // Wrapped(Shape inner) is a Shape: planning Wrapped asks how to support
    // Shape, which asks about Wrapped again.
    void expectStable(GapAnalysis a) {
      expect(a.resolveAbstract(fx('Shape')).subclass?.name, 'Plain');
      expect(keys(a.planFor(fx('Holder')).items), {'Plain'});
      expect(keys(a.planFor(fx('NeedsWrapped')).items), {'Wrapped', 'Plain'});
    }

    test('an abstract type is never satisfied by a subclass that needs it', () {
      final a = fresh();
      a.planFor(fx('Holder'));
      a.planFor(fx('NeedsWrapped'));
      expectStable(a);
    });

    test('the answer does not depend on which class is asked first', () {
      final a = fresh();
      a.planFor(fx('NeedsWrapped'));
      a.planFor(fx('Holder'));
      expectStable(a);
    });
  });

  group('known issues', () {
    test('reads "X skipped:" index comments and §4 sections of gen_structure.md', () {
      final dir = Directory.systemTemp.createTempSync('gap_report_test');
      addTearDown(() => dir.deleteSync(recursive: true));
      final index = File(path.join(dir.path, 'index.dart'))
        ..writeAsStringSync('w.Text? text;\n// Title skipped: name collides\n//   continued note\n');
      final doc = File(path.join(dir.path, 'doc.md'))
        ..writeAsStringSync('## 3. Testing\n### `NotDeferred`\n## 4. Deferred widgets\n### `Dismissible`\n'
            '### `DropdownMenu<T>`\n## 5. When to regenerate\n### `AlsoNot`\n');
      final known = GapReport.knownIssues(index: index.path, doc: doc.path);
      expect(known.keys, unorderedEquals(['Title', 'Dismissible', 'DropdownMenu']));
      expect(known['Title'], 'index: name collides');
    });
  });

  group('manifest', () {
    test('paths are repo-relative whatever the write site used', () {
      expect(GenTrace.repoRelative('../ewt.api/src/main/java/dev/equo/ewt/Text.java'),
          'ewt.api/src/main/java/dev/equo/ewt/Text.java');
      expect(GenTrace.repoRelative('./lib/subwidgets.dart'), 'generator/lib/subwidgets.dart');
    });

    test('lists every written or reused file once, sorted', () {
      final dir = Directory.systemTemp.createTempSync('gap_report_test');
      addTearDown(() => dir.deleteSync(recursive: true));
      final trace = GenTrace()
        ..wrote('../widgets/src/factories.h')
        ..wrote('../ewt.api/src/main/java/dev/equo/ewt/EWT.java')
        ..wrote('../widgets/src/factories.h');
      trace.reused.add('generator/lib/subwidgets.dart');
      final file = path.join(dir.path, 'generated_files.txt');
      writeManifest(trace, file);
      final lines = File(file).readAsLinesSync().where((l) => !l.startsWith('#')).toList();
      expect(lines, [
        'ewt.api/src/main/java/dev/equo/ewt/EWT.java',
        'generator/lib/subwidgets.dart',
        'widgets/src/factories.h',
      ]);
    });
  });
}
