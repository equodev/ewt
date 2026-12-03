import 'dart:convert';
import 'dart:io';

import 'package:analyzer/dart/element/element.dart';
import 'package:path/path.dart' as path;

import '../gen.dart';
import 'gap_analysis.dart';
import 'gen_trace.dart';
import 'widget_universe.dart';

/// Writes the list of files the run produced. The `guard_generated` hook
/// reads it to refuse hand edits to generated files.
void writeManifest(GenTrace trace, String file) {
  final out = StringBuffer()
    ..writeln('# Files written by the last generator run. Generated: never edit by hand.')
    ..writeln('# Lists every generated file so tools can refuse hand edits to them.');
  for (final f in {...trace.written, ...trace.reused}.toList()..sort()) {
    out.writeln(f);
  }
  File(file)
    ..createSync(recursive: true)
    ..writeAsStringSync(out.toString());
}

/// `build/gap_report.{json,md}`: what the index is missing, and in which order
/// to add it.
///
/// Uncovered widgets are ranked by the cost of their transitive dependency
/// closure — most primitive first — so every batch ships widgets that work
/// end to end instead of half the dependencies of a large one.
class GapReport {
  static Future<void> run(Generation generation, GenTrace trace, {required String outDir, required int top}) async {
    final types = generation.types;
    final session = types.widgetElement!.session!;
    final universe = await WidgetUniverse.load(session);
    final analysis = GapAnalysis(types, types.widgets.toSet(), universe.classes);
    final report = GapReport._(analysis, universe, trace, generation, knownIssues()).._build();
    File(path.join(outDir, 'gap_report.json'))
      ..createSync(recursive: true)
      ..writeAsStringSync(const JsonEncoder.withIndent('  ').convert(report.json));
    File(path.join(outDir, 'gap_report.md')).writeAsStringSync(report.markdown(top));
  }

  final GapAnalysis analysis;
  final WidgetUniverse universe;
  final GenTrace trace;
  final Generation generation;

  /// Widget name → why it was left out on purpose. The generator's predicate
  /// can't see these (a Java name collision, an ffigen quirk), so a widget
  /// listed here is not ready however cheap its dependencies look.
  final Map<String, String> known;

  GapReport._(this.analysis, this.universe, this.trace, this.generation, this.known);

  /// Reads the two places a deferral is written down: `// X skipped: …`
  /// comments in the index and the `### \`X\`` sections of
  /// `docs/gen_structure.md` §4.
  static Map<String, String> knownIssues({String index = 'lib/generation_index.dart', String doc = '../docs/gen_structure.md'}) {
    final out = <String, String>{};
    final skipped = RegExp(r'^\s*//\s*(\w+)\s+skipped:\s*(.*)$');
    if (File(index).existsSync()) {
      for (final line in File(index).readAsLinesSync()) {
        final m = skipped.firstMatch(line);
        if (m != null) out.putIfAbsent(m.group(1)!, () => 'index: ${m.group(2)!.trim()}');
      }
    }
    if (File(doc).existsSync()) {
      final section = RegExp(r'^### `(\w+)');
      var inDeferred = false;
      for (final line in File(doc).readAsLinesSync()) {
        if (line.startsWith('## ')) inDeferred = line.startsWith('## 4.');
        final m = inDeferred ? section.firstMatch(line) : null;
        if (m != null) out.putIfAbsent(m.group(1)!, () => 'docs/gen_structure.md §4');
      }
    }
    return out;
  }

  final List<Map<String, Object?>> knownBlocked = [];

  final Map<String, _GapRow> gaps = {};
  final List<Map<String, Object?>> shells = [];
  final List<Map<String, Object?>> candidates = [];
  final List<Map<String, Object?>> deferred = [];
  final List<Map<String, Object?>> privateDefaults = [];
  late final List<String> unattributedWarns;
  late final Map<String, Object?> variants;
  int requiredNullableBlocks = 0;

  void _build() {
    _indexed();
    // The emission's own record of unsupported types, before the candidate
    // probe adds hypothetical ones to `visited`.
    unattributedWarns = [
      for (final t in analysis.types.unsupportedTypes)
        if (!analysis.visited.contains(t.getDisplayString())) t.getDisplayString(),
    ];
    _candidates();
    _variants();
  }

  // ----------------------------------------------------------- the index

  String _label(FunctionTypedElement f, ClassElement owner) {
    final n = factoryElementName(f);
    return n.isEmpty ? owner.name! : '${owner.name}.$n';
  }

  _GapRow _row(Leaf leaf) => gaps.putIfAbsent(leaf.gapKey, () => _GapRow(leaf, _indexLineFor(leaf)));

  String? _indexLineFor(Leaf leaf) {
    final e = leaf.element;
    if (e == null) return null;
    return switch (leaf.category) {
      GapCategory.missingClass || GapCategory.missingWidget => universe.indexLine(e),
      GapCategory.missingAbstract => switch (analysis.resolveAbstract(e).subclass) {
          final s? => universe.indexLine(s),
          null => null,
        },
      _ => null,
    };
  }

  void _indexed() {
    final blockersByClass = <ClassElement, Set<String>>{};
    for (final f in trace.factories) {
      final where = _label(f.node, f.owner);
      if (!f.emitted) {
        for (final p in f.node.formalParameters.where((p) => p.isRequired)) {
          final leaves = analysis.leavesOf(p.type);
          if (leaves.isEmpty) continue;
          if (p.isOptionalOnSurface) requiredNullableBlocks++;
          for (final leaf in leaves) {
            _row(leaf).blocks.add('$where(${p.name})');
            blockersByClass.putIfAbsent(f.owner, () => {}).add(leaf.gapKey);
          }
        }
        for (final leaf in analysis.leavesOf(f.node.returnType)) {
          _row(leaf).blocks.add('$where → ${f.node.returnType.getDisplayString()}');
          blockersByClass.putIfAbsent(f.owner, () => {}).add(leaf.gapKey);
        }
      } else {
        for (final p in f.node.formalParameters.where((p) => !p.isRequired)) {
          final leaves = analysis.leavesOf(p.type);
          for (final leaf in leaves) {
            _row(leaf).drops.add('$where(${p.name})');
          }
          if (leaves.isEmpty && hasPrivateDefault(p)) privateDefaults.add({'factory': where, 'param': p.name});
        }
      }
    }
    for (final c in trace.classes.values.where((c) => c.isShell)) {
      final blockers = blockersByClass[c.element]?.toList() ?? [];
      for (final b in blockers) {
        gaps[b]?.shells.add(c.element.name!);
      }
      shells.add({
        'class': c.element.name,
        'origin': c.inIndex ? 'index' : 'dependency',
        if (c.pulledBy != null) 'pulledBy': c.pulledBy!.name,
        'blockedBy': blockers.isEmpty ? ['no public constructor or static factory'] : blockers,
      });
    }
  }

  // ----------------------------------------------------- uncovered widgets

  void _candidates() {
    final plans = <ClassElement, Plan>{};
    final libOf = <ClassElement, String>{};
    for (final MapEntry(key: uri, value: widgets) in universe.coverageWidgets.entries) {
      for (final w in widgets) {
        if (analysis.index.contains(w)) continue;
        plans[w] = analysis.planFor(w);
        libOf[w] = uri.split('/').last.replaceAll('.dart', '');
      }
    }
    for (final w in plans.keys.where((w) => known.containsKey(w.name)).toList()) {
      final plan = plans.remove(w)!;
      knownBlocked.add({
        'widget': w.name,
        'library': libOf[w],
        'reason': known[w.name],
        'needs': [for (final i in _addOrder(plan.items)) _item(i)],
      });
    }
    knownBlocked.sort((a, b) => (a['widget'] as String).compareTo(b['widget'] as String));

    final share = <String, int>{};
    for (final plan in plans.values.where((p) => !p.isDeferred)) {
      for (final g in plan.items.map((i) => i.gapKey).toSet()) {
        share[g] = (share[g] ?? 0) + 1;
      }
    }
    for (final MapEntry(key: w, value: plan) in plans.entries) {
      for (final item in plan.items) {
        // A type only uncovered widgets need has no row yet: the index never
        // tried it. The row is the abstract type for a chosen subclass.
        final abstract = item.satisfiesElement;
        _row(abstract == null ? item : analysis.classLeaf(abstract)).closures.add(w.name!);
      }
    }
    int sharing(Plan p) => p.items.map((i) => i.gapKey).toSet().fold(0, (a, g) => a + (share[g] ?? 1) - 1);
    final ranked = plans.entries.where((e) => !e.value.isDeferred).toList()
      ..sort((a, b) {
        final pa = a.value, pb = b.value;
        if (pa.cost != pb.cost) return pa.cost!.compareTo(pb.cost!);
        if (pa.level != pb.level) return pa.level.compareTo(pb.level);
        final s = sharing(pb).compareTo(sharing(pa));
        if (s != 0) return s;
        if (pa.optionalMissing.length != pb.optionalMissing.length) {
          return pa.optionalMissing.length.compareTo(pb.optionalMissing.length);
        }
        return a.key.name!.compareTo(b.key.name!);
      });
    for (final (i, MapEntry(key: w, value: plan)) in ranked.indexed) {
      final ordered = _addOrder(plan.items);
      candidates.add({
        'rank': i + 1,
        'widget': w.name,
        'library': libOf[w],
        'level': plan.level,
        'cost': plan.cost,
        'via': plan.via == null ? null : _label(plan.via!, w),
        'needs': [for (final item in ordered) _item(item)],
        'shared': sharing(plan),
        'optionalMissing': plan.optionalMissing,
        ...?_verify(w, plan),
        'indexLines': [
          for (final item in ordered)
            if (item.category.isIndexAdd && item.element != null) universe.indexLine(item.element!),
          universe.indexLine(w),
        ],
      });
    }
    for (final MapEntry(key: w, value: plan) in plans.entries.where((e) => e.value.isDeferred)) {
      final blocking = plan.items.where((i) => i.category.cost == null).toList();
      deferred.add({
        'widget': w.name,
        'library': libOf[w],
        'blockedBy': [for (final i in blocking) _item(i)],
        'needs': [for (final i in _addOrder(plan.items)) _item(i)],
      });
    }
    deferred.sort((a, b) => (a['widget'] as String).compareTo(b['widget'] as String));
  }

  Map<String, Object?> _item(Leaf i) => {
        'key': i.key,
        'category': i.category.id,
        'label': i.label,
        if (i.satisfies != null) 'satisfies': i.satisfies,
        'cost': i.category.cost,
      };

  /// Dependencies first. Classes sort by their own plan level, which is
  /// always lower than that of whatever needs them; items with no plan of
  /// their own (shapes, arities) go first, since generator work has to land
  /// before the index lines that rely on it.
  List<Leaf> _addOrder(List<Leaf> items) {
    int level(Leaf l) => l.element == null ? 0 : analysis.planFor(l.element!).level;
    return [...items]..sort((a, b) => level(a).compareTo(level(b)));
  }

  /// Re-checks a plan made only of index additions by asking the generator's
  /// own predicate, with those classes added, whether the widget's chosen
  /// factory and the chosen factory of every class in the plan would now
  /// emit. Plans that need generator work can only be predicted.
  Map<String, Object?>? _verify(ClassElement w, Plan plan) {
    if (plan.via == null) return null;
    if (plan.items.any((i) => !i.category.isIndexAdd)) return {'verified': 'predicted'};
    final extra = [for (final i in plan.items) if (i.element != null) i.element!];
    final residual = <String>[];
    void check(ClassElement owner, FunctionTypedElement? via) {
      if (via == null) return;
      for (final p in via.formalParameters.where((p) => p.isRequired)) {
        if (!analysis.supportedWith(p.type, extra)) residual.add('${owner.name}.${p.name}: ${p.type.getDisplayString()}');
      }
    }

    check(w, plan.via);
    for (final i in plan.items) {
      if (i.element != null) check(i.element!, analysis.planFor(i.element!).via);
    }
    return {'verified': residual.isEmpty ? 'yes' : 'no', if (residual.isNotEmpty) 'residual': residual};
  }

  // ------------------------------------------------------------- variants

  void _variants() {
    final byStatus = <String, List<String>>{};
    final uncovered = <String, String>{};
    final noSample = <String, List<String>>{};
    for (final v in trace.variants.values) {
      byStatus.putIfAbsent(v.status, () => []).add(v.widget);
      if (v.reason != null) uncovered[v.widget] = v.reason!;
      for (final MapEntry(key: factory, value: type) in v.noSample.entries) {
        noSample.putIfAbsent(type, () => []).add('${v.widget}.$factory');
      }
    }
    variants = {
      'byStatus': {for (final e in byStatus.entries) e.key: e.value..sort()},
      'uncovered': {for (final w in uncovered.keys.toList()..sort()) w: uncovered[w]},
      'noSample': noSample,
    };
  }

  // --------------------------------------------------------------- output

  Map<String, Object?> get json => {
        'summary': _summary,
        'candidates': candidates,
        'deferred': deferred,
        'knownIssues': knownBlocked,
        'gaps': [for (final g in _sortedGaps) g.toJson()],
        'shells': shells,
        'privateDefaults': privateDefaults,
        'variants': variants,
        'warns': {'total': analysis.types.unsupportedTypes.length, 'unattributed': unattributedWarns},
      };

  Map<String, Object?> get _summary {
    final levels = <int, int>{};
    for (final c in candidates) {
      levels[c['level'] as int] = (levels[c['level'] as int] ?? 0) + 1;
    }
    final uncovered = candidates.length + deferred.length + knownBlocked.length;
    final covered = universe.coverageWidgets.values.expand((w) => w).length - uncovered;
    return {
      'coverage': {'covered': covered, 'total': covered + uncovered},
      'uncovered': uncovered,
      'byLevel': {for (final k in levels.keys.toList()..sort()) '$k': levels[k]},
      'deferred': deferred.length,
      'knownIssues': knownBlocked.length,
      'shells': shells.length,
      'requiredNullableBlocks': requiredNullableBlocks,
    };
  }

  List<_GapRow> get _sortedGaps => gaps.values.toList()
    ..sort((a, b) {
      final c = b.closures.length.compareTo(a.closures.length);
      if (c != 0) return c;
      final s = (b.blocks.length + b.drops.length).compareTo(a.blocks.length + a.drops.length);
      return s != 0 ? s : a.leaf.gapKey.compareTo(b.leaf.gapKey);
    });

  String markdown(int top) {
    final s = _summary;
    final cov = s['coverage'] as Map;
    final byLevel = (s['byLevel'] as Map).entries.map((e) => 'level ${e.key}: ${e.value}').join(', ');
    final out = StringBuffer()
      ..writeln('# Gap report')
      ..writeln()
      ..writeln('Coverage ${cov['covered']}/${cov['total']}. Uncovered widgets: ${s['uncovered']} '
          '($byLevel; deferred: ${s['deferred']}; left out on purpose: ${s['knownIssues']}). Shells: ${s['shells']}. '
          '`warn: unsupported type` lines: ${analysis.types.unsupportedTypes.length}, '
          '${unattributedWarns.length} not tied to any factory param.')
      ..writeln()
      ..writeln('## Next widgets')
      ..writeln()
      ..writeln('Most primitive first: ordered by the cost of everything each widget needs, transitively. '
          'Level 0 generates with only its own index line. Cost counts index lines as 1 and generator work higher. '
          '"Shared" counts how many other uncovered widgets need the same dependencies.')
      ..writeln()
      ..writeln('| # | Widget | Lib | Level | Cost | Needs, in add order | Shared | Partial | Check |')
      ..writeln('|---:|---|---|---:|---:|---|---:|---|---|');
    for (final c in candidates.take(top)) {
      final needs = (c['needs'] as List).map((n) => _needLabel(n as Map)).join(' → ');
      final partial = (c['optionalMissing'] as List).join(', ');
      out.writeln('| ${c['rank']} | `${c['widget']}` | ${c['library']} | ${c['level']} | ${c['cost']} | '
          '${needs.isEmpty ? '—' : needs} | ${c['shared']} | ${partial.isEmpty ? '—' : partial} | ${c['verified'] ?? '—'} |');
    }
    if (candidates.length > top) out.writeln('\n${candidates.length - top} more in `gap_report.json`.');

    out
      ..writeln()
      ..writeln('Index lines for the first ${top < candidates.length ? top : candidates.length}:')
      ..writeln()
      ..writeln('```dart');
    final seen = <String>{};
    for (final c in candidates.take(top)) {
      for (final l in c['indexLines'] as List) {
        if (seen.add(l as String)) out.writeln(l);
      }
    }
    out
      ..writeln('```')
      ..writeln()
      ..writeln('## Gaps')
      ..writeln()
      ..writeln('Each missing type once, with every place it bites. "Blocks" are factories the generator '
          'skipped; "drops" are optional params left out of emitted factories.')
      ..writeln()
      ..writeln('| Gap | Category | Cost | Fix | Uncovered widgets needing it | Blocks | Drops | Shells | Example |')
      ..writeln('|---|---|---:|---|---:|---:|---:|---:|---|');
    for (final g in _sortedGaps.take(top)) {
      final example = [...g.blocks, ...g.drops].take(1).join();
      out.writeln('| `${g.leaf.label}` | ${g.leaf.category.id} | ${g.leaf.category.cost ?? '∞'} | '
          '${g.indexLine != null ? '`${g.indexLine}`' : g.leaf.category.fix} | ${g.closures.length} | '
          '${g.blocks.length} | ${g.drops.length} | ${g.shells.length} | ${example.isEmpty ? '—' : '`$example`'} |');
    }

    out
      ..writeln()
      ..writeln('## Deferred widgets')
      ..writeln()
      ..writeln('Need something with no fix yet.')
      ..writeln();
    final byReason = <String, List<String>>{};
    for (final d in deferred) {
      final reasons = (d['blockedBy'] as List).map((b) => '${(b as Map)['category']}: ${b['label']}').toSet();
      for (final r in reasons.isEmpty ? {'unknown'} : reasons) {
        byReason.putIfAbsent(r, () => []).add(d['widget'] as String);
      }
    }
    for (final e in byReason.entries.toList()..sort((a, b) => b.value.length.compareTo(a.value.length))) {
      out.writeln('- **${e.key}** (${e.value.length}): ${e.value.join(', ')}');
    }

    out
      ..writeln()
      ..writeln('## Left out on purpose')
      ..writeln()
      ..writeln('Written down as skipped in the index or deferred in `docs/gen_structure.md` §4. '
          'They need the generator fix the note describes before an index line helps.')
      ..writeln();
    for (final k in knownBlocked) {
      out.writeln('- `${k['widget']}` — ${k['reason']}');
    }
    out
      ..writeln()
      ..writeln('## Shells')
      ..writeln()
      ..writeln('Concrete classes the generator emitted without any way to build them from Java.')
      ..writeln()
      ..writeln('| Class | Origin | Blocked by |')
      ..writeln('|---|---|---|');
    for (final sh in shells) {
      final origin = sh['origin'] == 'dependency' ? 'dependency of `${sh['pulledBy']}`' : 'index';
      out.writeln('| `${sh['class']}` | $origin | ${(sh['blockedBy'] as List).join(', ')} |');
    }

    final byStatus = variants['byStatus'] as Map<String, List<String>>;
    final uncovered = variants['uncovered'] as Map<String, String?>;
    final noSample = variants['noSample'] as Map<String, List<String>>;
    out
      ..writeln()
      ..writeln('## Variants coverage')
      ..writeln()
      ..writeln('Native render catalogs per widget: '
          '${byStatus.entries.map((e) => '${e.key} ${e.value.length}').join(', ')}.');
    if (uncovered.isNotEmpty) {
      out
        ..writeln()
        ..writeln('Widgets with no variant (the native suite reports the same reasons):')
        ..writeln();
      for (final MapEntry(key: w, value: reason) in uncovered.entries) {
        out.writeln('- `$w`: $reason');
      }
    }
    final pending = byStatus['pending'];
    if (pending != null && pending.isNotEmpty) out.writeln('- never reached the emitter: ${pending.join(', ')}');
    if (noSample.isNotEmpty) {
      out
        ..writeln()
        ..writeln('Factories with no variant because a required param has no sample in `type_samples.dart`:')
        ..writeln();
      for (final e in noSample.entries.toList()..sort((a, b) => b.value.length.compareTo(a.value.length))) {
        out.writeln('- `${e.key}`: ${e.value.join(', ')}');
      }
    }

    out
      ..writeln()
      ..writeln('## Warn lines not tied to a factory param')
      ..writeln()
      ..writeln('`warn: unsupported type` lines no constructor param explains. They come from getters, '
          'methods, or types recorded and then accepted (a `Future<T>` records `T`). '
          'Counting them does not measure progress.')
      ..writeln();
    for (final w in unattributedWarns) {
      out.writeln('- `$w`');
    }
    if (privateDefaults.isNotEmpty) {
      out
        ..writeln()
        ..writeln('## Params dropped for a private default')
        ..writeln();
      for (final p in privateDefaults) {
        out.writeln('- `${p['factory']}(${p['param']})`');
      }
    }
    return out.toString();
  }

  static String _needLabel(Map n) {
    final cat = n['category'] as String;
    final tag = cat == 'missing-class' || cat == 'missing-abstract' || cat == 'missing-widget' ? '' : ' [$cat]';
    final forType = n['satisfies'] == null ? '' : ' (for `${n['satisfies']}`)';
    return '`${n['label']}`$forType$tag';
  }
}

class _GapRow {
  final Leaf leaf;
  final String? indexLine;
  final List<String> blocks = [];
  final List<String> drops = [];
  final Set<String> closures = {};
  final Set<String> shells = {};

  _GapRow(this.leaf, this.indexLine);

  Map<String, Object?> toJson() => {
        'key': leaf.gapKey,
        'label': leaf.label,
        'category': leaf.category.id,
        'cost': leaf.category.cost,
        'fix': leaf.category.fix,
        if (indexLine != null) 'indexLine': indexLine,
        'uncoveredWidgetsNeedingIt': closures.toList()..sort(),
        'blocksFactories': blocks,
        'dropsOptionalParams': drops,
        'shells': shells.toList()..sort(),
      };
}
