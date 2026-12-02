import 'package:analyzer/dart/element/element.dart';
import 'package:path/path.dart' as path;

/// Read-only record of what one generator run did: which files it wrote,
/// which classes it processed and why, which factories it emitted or
/// skipped, and what the variants emitter decided per widget.
///
/// The emitters only append to it; nothing in the emission path reads it, so
/// recording can never change the generated output. [current] is null unless
/// `bin/generator.dart` installs a trace, which keeps tests and tools that
/// drive the emitters directly unaffected.
class GenTrace {
  static GenTrace? current;

  /// Repo-relative paths written this run, in write order.
  final List<String> written = [];

  /// Repo-relative paths a cached step left in place without rewriting.
  final List<String> reused = [];

  final Map<ClassElement, ClassOutcome> classes = {};
  final List<FactoryOutcome> factories = [];
  final Map<String, VariantsOutcome> variants = {};

  final List<ClassElement> _processing = [];

  /// [file] is relative to the generator's working directory (`generator/`).
  void wrote(String file) => written.add(repoRelative(file));

  static String repoRelative(String file) =>
      path.normalize(path.join('generator', file)).replaceAll(r'\', '/');

  void enterClass(ClassElement c, {required bool inIndex}) {
    classes[c] = ClassOutcome(c, inIndex: inIndex, pulledBy: _processing.isEmpty ? null : _processing.last);
    _processing.add(c);
  }

  void exitClass(ClassElement c, {required bool hasMembers}) {
    classes[c]?.hasMembers = hasMembers;
    if (_processing.isNotEmpty && _processing.last == c) _processing.removeLast();
  }

  void factory(ClassElement owner, FunctionTypedElement node, {required bool emitted}) =>
      factories.add(FactoryOutcome(owner, node, emitted: emitted));

  VariantsOutcome variantsFor(String widget) => variants.putIfAbsent(widget, () => VariantsOutcome(widget));
}

class ClassOutcome {
  final ClassElement element;

  /// True when the class is declared in `generation_index.dart`; false when
  /// the generator pulled it in as a dependency of another class.
  final bool inIndex;

  /// The class whose processing queued this one, for dependencies.
  final ClassElement? pulledBy;
  bool hasMembers = false;

  ClassOutcome(this.element, {required this.inIndex, this.pulledBy});

  /// Concrete and processed, yet no factory, private const or companion
  /// method came out: the class exists in Java but cannot be built.
  bool get isShell => !hasMembers && !element.isAbstract;
}

class FactoryOutcome {
  final ClassElement owner;
  final FunctionTypedElement node;
  final bool emitted;

  FactoryOutcome(this.owner, this.node, {required this.emitted});
}

/// Why `VariantsEmitter.emitForWidget` produced, or did not produce, a
/// variants catalog for one widget.
class VariantsOutcome {
  final String widget;

  /// `emitted`, `uncovered` (a public widget with no variant, see [reason]),
  /// `private`, `non-widget`, `infra` or `abstract`.
  String status = 'pending';

  /// Why an `uncovered` widget has no variant: the same text the native suite
  /// prints for it (`WidgetVariantsRegistry.uncoveredWidgets()`).
  String? reason;

  /// Factory label → the type of a required param with no sample, for the
  /// factories left out for that cause.
  final Map<String, String> noSample = {};

  VariantsOutcome(this.widget);
}
