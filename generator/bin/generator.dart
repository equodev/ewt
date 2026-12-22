import 'dart:io';
// import 'package:_fe_analyzer_shared/src/type_inference/nullability_suffix.dart';
// import 'package:analyzer/dart/ast/ast.dart';
import 'package:analyzer/dart/ast/ast.dart';
// import 'package:analyzer/src/generated/utilities_dart.dart';
// import 'package:analyzer/src/utilities/extensions/string.dart';
// import 'package:collection/collection.dart';
import 'package:analyzer/dart/element/type.dart';
import 'package:generator/diagnostics.dart';
import 'package:generator/gen.dart';
import 'package:generator/emit/variants_gen.dart';
import 'package:generator/report/gen_trace.dart';
import 'package:generator/report/gap_report.dart';
import 'package:generator/report/default_parity.dart';
import 'package:path/path.dart' as path;
import 'package:analyzer/dart/analysis/analysis_context_collection.dart';
import 'package:analyzer/dart/analysis/results.dart';
import 'package:analyzer/dart/element/element.dart';
// import 'package:analyzer/dart/element/type.dart';

Future<void> main(List<String> args) async {
  // --strict escalates any warn() emitted during generation to a non-zero
  // exit at the end of the run. Useful for CI, where "silent skip" widgets
  // now surface as failures. See lib/diagnostics.dart.
  Diagnostics.strict = args.contains('--strict');
  final gapReport = !args.contains('--no-gap-report');
  final gapTopArg = int.tryParse(args.firstWhere((a) => a.startsWith('--gap-top='), orElse: () => '').split('=').last);
  final gapTop = gapTopArg == null || gapTopArg < 1 ? 30 : gapTopArg;
  final trace = GenTrace.current = GenTrace();
  var sw = Stopwatch()..start();
  var preindexName = 'pregeneration_index.dart';
  var preindexCache = File(path.join('build', '$preindexName.ts'));
  var preindexFile = path.join('lib', preindexName);
  var lastModified = File(preindexFile).lastModifiedSync();
  if (!preindexCache.existsSync() || preindexCache.lastModifiedSync().isBefore(lastModified)) {
    var subclasses_widgets = await widgetsToGenerate(preindexFile);
    print('-- Parse $preindexName ${sw.elapsedReset}');
    PreGeneration(subclasses_widgets.$1)
      ..gen()
      ..write();
    print('-- PreGeneration ${sw.elapsedReset}');
    await preindexCache.create(recursive: true);
    await preindexCache.setLastModified(lastModified);
  } else {
    print('-- Skipped PreGeneration');
    trace.reused.addAll([GenTrace.repoRelative('../widgets/lib/subwidgets.dart'), GenTrace.repoRelative('./lib/subwidgets.dart')]);
  }

  var widgets = await widgetsToGenerate(path.join('lib', 'generation_index.dart'));
  print('-- Parse generation_index.dart ${sw.elapsedReset}');
  final generation = Generation(widgets.$1, widgets.$2)
    ..gen()
    ..write();
  print('-- Generation ${sw.elapsedReset}');

  // Emit per-widget variant catalogs + registry for the native render test suite.
  final variantsEmitter = VariantsEmitter(
      generation.processed
          .whereType<ClassElement>()
          .where((c) => !generation.droppedWidgets.contains(c)),
      (params) => Params.positionalNames(generation.types, params),
      (cls) {
        final gen = generation.types.getGen(cls);
        return gen is WidgetGen ? gen.javaGetterNames() : const {};
      },
      generation.types.supportsQuietly);
  for (final dartClass in widgets.$1) {
    variantsEmitter.emitForWidget(dartClass);
  }
  variantsEmitter.emitRegistry();
  print('-- VariantsEmitter ${sw.elapsedReset}');

  // Everything below only reads what the run did; it writes under build/
  // and never touches the generated sources.
  writeManifest(trace, path.join('build', 'generated_files.txt'));
  File(path.join('build', 'default_parity.txt'))
      .writeAsStringSync(DefaultParity.render(DefaultParity.losses(generation.types, trace)));
  print('-- DefaultParity ${sw.elapsedReset}');
  if (gapReport) {
    // Every generated file is on disk by now; a bug in the report must not
    // turn a good generation red. Not a warn(): --strict gates on generation.
    try {
      await GapReport.run(generation, trace, outDir: 'build', top: gapTop);
    } catch (e, st) {
      stderr.writeln('gap report failed (generated files are fine): $e\n$st');
    }
    print('-- GapReport ${sw.elapsedReset}');
  }

  if (Diagnostics.strict && Diagnostics.warned) {
    stderr.writeln('error: --strict mode: generation completed with warnings.');
    exit(1);
  }
}

extension on Stopwatch {
  get elapsedReset {
    final e = elapsed;
    reset();
    return e;
  }
}

Future<(Iterable<ClassElement>, Iterable<PrefixedIdentifier>)> widgetsToGenerate(String indexFile) async {
  var index = path.absolute(indexFile);
  var collection = AnalysisContextCollection (includedPaths: [index], sdkPath: getSdkPath());
  var ctx = collection.contextFor(index);
  var session = ctx.currentSession;
  var unitResult = await session.getResolvedUnit(index);
  if (unitResult is ResolvedUnitResult) {
    var widgetsToGenerate = unitResult.libraryElement.topLevelVariables;
    var dartClasses = widgetsToGenerate.where((w) => w.type.element is ClassElement).map((w) => w.type.element as ClassElement);
    var dartTopFunctions = widgetsToGenerate.where((e) => e.isConst).map((e) => e.constantInitializer as PrefixedIdentifier);
    return (dartClasses, dartTopFunctions);
  }
  return (<ClassElement>[], <PrefixedIdentifier>[]);
}

String getSdkPath() {
  final executable = path.split(Platform.resolvedExecutable);
  final cache = executable.indexOf('cache');
  return path.join(path.joinAll(executable.sublist(0, cache+1)), 'dart-sdk');
}
