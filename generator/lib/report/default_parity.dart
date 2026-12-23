import 'package:analyzer/dart/element/element.dart';
import '../gen.dart';
import '../types.dart';
import 'gen_trace.dart';

/// Default parity: does a param that Java leaves unset reach Flutter the way
/// Flutter would have built it?
///
/// Dart applies a declared default only when the argument is left out. A
/// generated factory passes every argument, so it has to pass the default
/// itself. Where it passes something else (`alignment.objOrNul()` for
/// `this.alignment = Alignment.center`), the widget silently differs from the
/// same widget built in Flutter, and nothing fails: render variants only
/// check that it builds.
///
/// Native transport only: the web decoders are written by another emitter
/// (`to_json.dart`) and are not read here. Today they lose the same params.
///
/// This reads the expression each emitted factory really writes for each
/// optional param with a non-null default, and lists the ones that yield
/// something other than that default when the pointer is unset. The list is
/// a snapshot (`test/snapshots/default_parity.txt`): a fix makes it shorter,
/// and a line that appears is a default the change just lost.
class DefaultParity {
  /// Readers that turn an unset pointer into null: `objOrNul()`,
  /// `enumOrNul(Clip.values)`, and a callback converter with no `??`.
  static final _yieldsNull = RegExp(r'\.(?:\w+OrNul\([^()]*\)|to\w+Fn\(\))$');

  static List<String> losses(Types types, GenTrace trace) {
    final lines = <String>{};
    for (final factory in trace.factories.where((f) => f.emitted)) {
      final omitted = omittableParams(types, factory.node);
      for (final p in factory.node.formalParameters) {
        final loss = _lossOf(types, p, omitted);
        if (loss == null) continue;
        lines.add('${_label(factory)}(${p.name}): default ${Params.declaredDefault(p)}, $loss');
      }
    }
    return lines.toList()..sort();
  }

  /// What an unset [p] becomes instead of its default, or null when the
  /// default is kept (or there is none to keep).
  static String? _lossOf(Types types, FormalParameterElement p, List<FormalParameterElement> omitted) {
    if (!p.isOptional) return null;
    final declared = Params.declaredDefault(p);
    if (declared == null || declared == 'null') return null;
    // Not emitted at all: Flutter's default applies.
    if (!types.supportedType(p.type) || hasPrivateDefault(p)) return null;
    // Left out of the call when unset: Flutter's default applies.
    if (omitted.contains(p)) return null;

    var passed = Params.paramValue4D(types, p);
    if (p.isNamed) passed = passed.substring(passed.indexOf(': ') + 2);
    if (Params.defaultWhenUnset(p)) {
      // A three-state param: the default is kept only if the expression has
      // the unset arm with it. Without a default to write it was meant to be
      // left out, and was not (too many such params, or a positional one).
      final def = Params.unsetDefaultCode(p);
      final kept = def != null && passed.contains('${p.callName}.isUnset ? $def :');
      return kept ? null : 'unset passes null';
    }
    if (_yieldsNull.hasMatch(passed)) return 'unset passes null';
    if (passed.endsWith('.listOrEmpty()') && Params.defaultListCode(p) != null) {
      return 'unset passes []';
    }
    return null;
  }

  static String _label(FactoryOutcome factory) {
    final node = factory.node;
    return node is ConstructorElement ? invocationName(node) : '${factory.owner.name}.${node.name}';
  }

  static String render(List<String> losses) => [
        '# Emitted factory params whose Flutter default is lost when Java leaves them unset.',
        '# Native factories (factories_gen.dart); the web decoders are not audited.',
        '# Written by the generator (lib/report/default_parity.dart); do not edit.',
        '# A line that disappears is a fix. A line that appears is a regression: see',
        '# `H10` in the review evidence.',
        '# ${losses.length} params.',
        ...losses,
        '',
      ].join('\n');
}
