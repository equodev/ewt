import 'package:analyzer/dart/analysis/results.dart';
import 'package:analyzer/dart/analysis/session.dart';
import 'package:analyzer/dart/element/element.dart';

/// The Flutter libraries whose widgets count toward coverage, and the index
/// prefix each one is imported under in `generation_index.dart`.
const coverageLibraries = <String>[
  'package:flutter/widgets.dart',
  'package:flutter/material.dart',
  'package:flutter/cupertino.dart',
];

const indexPrefixes = <String, String>{
  'package:flutter/widgets.dart': 'w.',
  'package:flutter/material.dart': 'm.',
  'package:flutter/cupertino.dart': 'c.',
  'package:flutter/gestures.dart': 'g.',
  'package:flutter/rendering.dart': '',
};

bool isWidgetClass(ClassElement element) {
  for (var t = element.supertype; t != null; t = t.element.supertype) {
    if (t.element.name == 'Widget') return true;
  }
  return false;
}

/// A class re-exported by several libraries is attributed to the one that
/// declares it (material re-exports much of widgets).
bool declaredIn(ClassElement c, String uri) {
  final src = c.library.uri.toString();
  return switch (uri) {
    'package:flutter/widgets.dart' => src.startsWith('package:flutter/src/widgets/'),
    'package:flutter/material.dart' => src.startsWith('package:flutter/src/material/'),
    'package:flutter/cupertino.dart' => src.startsWith('package:flutter/src/cupertino/'),
    _ => false,
  };
}

/// Classes reachable through the Flutter libraries the index imports, loaded
/// from the same analysis session as the index. Elements from another
/// session are different objects, so subtype checks against them would come
/// back false without any error.
class WidgetUniverse {
  /// Every public class exported by [indexPrefixes]' libraries.
  final List<ClassElement> classes;

  /// Concrete public widgets declared in [coverageLibraries], by library.
  final Map<String, List<ClassElement>> coverageWidgets;

  /// Class name → index line prefix (`w.`, `m.`…), first library wins.
  final Map<String, String> prefixOf;

  WidgetUniverse(this.classes, this.coverageWidgets, this.prefixOf);

  static Future<WidgetUniverse> load(AnalysisSession session) async {
    final classes = <ClassElement>{};
    final coverage = <String, List<ClassElement>>{};
    final prefixOf = <String, String>{};
    for (final MapEntry(key: uri, value: prefix) in indexPrefixes.entries) {
      final result = await session.getLibraryByUri(uri);
      if (result is! LibraryElementResult) continue;
      for (final e in result.element.exportNamespace.definedNames2.values) {
        if (e is! ClassElement || e.isPrivate) continue;
        classes.add(e);
        prefixOf.putIfAbsent(e.name!, () => prefix);
        if (coverageLibraries.contains(uri) && !e.isAbstract && isWidgetClass(e) && declaredIn(e, uri)) {
          coverage.putIfAbsent(uri, () => []).add(e);
        }
      }
    }
    return WidgetUniverse(classes.toList(), coverage, prefixOf);
  }

  String indexLine(ClassElement c) {
    final name = c.name!;
    return '${prefixOf[name] ?? 'w.'}$name? ${name[0].toLowerCase()}${name.substring(1)};';
  }
}
