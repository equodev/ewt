// generator/lib/constructor_constraints.dart
//
// Reads, from a Flutter constructor's source, two things its signature does
// not say:
//
//   * the nullability constraints it states in its initializer `assert`s —
//     "one of these must be given", "these two cannot both be given" — so a
//     caller that picks which optional params to set can build an instance
//     the constructor accepts ([paramGroupsOf]);
//   * whether a param reaches the field of the same name unchanged
//     ([storesArgument]).
//
// The param types cannot express these rules (every member is declared
// nullable), and a release build strips the asserts, so an instance that
// breaks one is not rejected: it is built and fails later, inside the widget,
// with an unrelated null-check error.

import 'package:analyzer/dart/analysis/results.dart';
import 'package:analyzer/dart/ast/ast.dart';
import 'package:analyzer/dart/ast/token.dart';
import 'package:analyzer/dart/ast/visitor.dart';
import 'package:analyzer/dart/element/element.dart';

/// A set of constructor params constrained together by one assert.
class ParamGroup {
  /// Param names, in the order the assert mentions them.
  final List<String> names;

  /// At least one of [names] must be non-null.
  final bool atLeastOne;

  /// At most one of [names] may be non-null.
  final bool atMostOne;

  /// The first of [names] may only be non-null when all the others are
  /// null: it is an alternative to the rest taken together.
  final bool firstExcludesRest;

  const ParamGroup(this.names,
      {required this.atLeastOne, required this.atMostOne, this.firstExcludesRest = false});

  @override
  String toString() {
    if (firstExcludesRest) return '${names.first} excludes ${names.skip(1).join('/')}';
    final kind = atLeastOne && atMostOne
        ? 'exactly one of'
        : atLeastOne
            ? 'at least one of'
            : 'at most one of';
    return '$kind ${names.join('/')}';
  }
}

/// The nullability constraints [constructor] asserts over its own params.
///
/// Recognized assert conditions, where each operand is a param compared to
/// null:
///
///   * `a != null || b != null || …`        → at least one
///   * `a == null || b == null`             → at most one
///   * `!(a != null && b != null)`          → at most one
///   * `(a == null) != (b == null)`         → exactly one
///   * `(a != null && b == null) || (a == null && b != null)` → exactly one
///   * `a == null || (b ?? c ?? …) == null` → `a` excludes the rest
///
/// A condition joined with `&&` is read as one constraint per operand.
/// Anything else (ranges, relations between values) is ignored.
List<ParamGroup> paramGroupsOf(ConstructorElement constructor) {
  final declaration = _declarationOf(constructor);
  if (declaration == null) return const [];
  final params = {for (final p in constructor.formalParameters) p.name};

  final groups = <ParamGroup>[];
  for (final initializer in declaration.initializers) {
    if (initializer is! AssertInitializer) continue;
    for (final condition in _conjuncts(initializer.condition)) {
      final group = _groupOf(condition);
      if (group != null && group.names.every(params.contains)) groups.add(group);
    }
  }
  return groups;
}

ConstructorDeclaration? _declarationOf(ConstructorElement constructor) {
  final library = constructor.library;
  final parsed = library.session.getParsedLibraryByElement(library);
  if (parsed is! ParsedLibraryResult) return null;
  final node = parsed.getFragmentDeclaration(constructor.firstFragment)?.node;
  return node is ConstructorDeclaration ? node : null;
}

Expression _unwrap(Expression e) {
  while (e is ParenthesizedExpression) {
    e = e.expression;
  }
  return e;
}

Iterable<Expression> _conjuncts(Expression e) sync* {
  e = _unwrap(e);
  if (e is BinaryExpression && e.operator.type == TokenType.AMPERSAND_AMPERSAND) {
    yield* _conjuncts(e.leftOperand);
    yield* _conjuncts(e.rightOperand);
  } else {
    yield e;
  }
}

Iterable<Expression> _operands(Expression e, TokenType operator) sync* {
  e = _unwrap(e);
  if (e is BinaryExpression && e.operator.type == operator) {
    yield* _operands(e.leftOperand, operator);
    yield* _operands(e.rightOperand, operator);
  } else {
    yield e;
  }
}

/// `name == null` or `name != null`, as (name, isNullCheck).
(String, bool)? _nullTest(Expression e) {
  e = _unwrap(e);
  if (e is! BinaryExpression) return null;
  final isEq = e.operator.type == TokenType.EQ_EQ;
  if (!isEq && e.operator.type != TokenType.BANG_EQ) return null;
  final left = _unwrap(e.leftOperand), right = _unwrap(e.rightOperand);
  if (left is SimpleIdentifier && right is NullLiteral) return (left.name, isEq);
  if (right is SimpleIdentifier && left is NullLiteral) return (right.name, isEq);
  return null;
}

/// The names in `(b ?? c ?? …) == null`, which holds when all are null; null
/// for any other expression, including a plain `b == null`.
List<String>? _allNullTest(Expression e) {
  e = _unwrap(e);
  if (e is! BinaryExpression || e.operator.type != TokenType.EQ_EQ) return null;
  if (_unwrap(e.rightOperand) is! NullLiteral) return null;
  final operands = _operands(e.leftOperand, TokenType.QUESTION_QUESTION).map(_unwrap).toList();
  if (operands.length < 2 || operands.any((o) => o is! SimpleIdentifier)) return null;
  return [for (final o in operands) (o as SimpleIdentifier).name];
}

/// The names in [tests] when every test has the given polarity, else null.
List<String>? _namesIfAll(Iterable<Expression> tests, {required bool isNull}) {
  final names = <String>[];
  for (final t in tests) {
    final test = _nullTest(t);
    if (test == null || test.$2 != isNull) return null;
    names.add(test.$1);
  }
  return names;
}

ParamGroup? _groupOf(Expression condition) {
  condition = _unwrap(condition);

  // (a == null) != (b == null)
  if (condition is BinaryExpression && condition.operator.type == TokenType.BANG_EQ) {
    final left = _nullTest(condition.leftOperand), right = _nullTest(condition.rightOperand);
    if (left != null && right != null && left.$2 == right.$2) {
      return ParamGroup([left.$1, right.$1], atLeastOne: true, atMostOne: true);
    }
  }

  // !(a != null && b != null)
  if (condition is PrefixExpression && condition.operator.type == TokenType.BANG) {
    final names = _namesIfAll(
        _operands(condition.operand, TokenType.AMPERSAND_AMPERSAND), isNull: false);
    if (names != null && names.length == 2) {
      return ParamGroup(names, atLeastOne: false, atMostOne: true);
    }
    return null;
  }

  final disjuncts = _operands(condition, TokenType.BAR_BAR).toList();
  if (disjuncts.length < 2) return null;

  // a == null || (b ?? c ?? …) == null
  if (disjuncts.length == 2) {
    final first = _nullTest(disjuncts[0]);
    final rest = _allNullTest(disjuncts[1]);
    if (first != null && first.$2 && rest != null) {
      return ParamGroup([first.$1, ...rest],
          atLeastOne: false, atMostOne: false, firstExcludesRest: true);
    }
  }

  // (a != null && b == null) || (a == null && b != null)
  if (disjuncts.length == 2) {
    final cases = [
      for (final d in disjuncts) _operands(d, TokenType.AMPERSAND_AMPERSAND).map(_nullTest).toList()
    ];
    // The param a case gives: its only `!= null` test, next to one `== null`.
    String? given(List<(String, bool)?> tests) {
      if (tests.length != 2 || tests.any((t) => t == null)) return null;
      final set = [for (final t in tests) if (!t!.$2) t.$1];
      final unset = [for (final t in tests) if (t!.$2) t.$1];
      return set.length == 1 && unset.length == 1 && set.single != unset.single ? set.single : null;
    }

    final a = given(cases[0]), b = given(cases[1]);
    if (a != null && b != null && a != b) {
      final names = {for (final c in cases) for (final t in c) t!.$1};
      if (names.length == 2) return ParamGroup([a, b], atLeastOne: true, atMostOne: true);
    }
  }

  // a != null || b != null || …
  final nonNull = _namesIfAll(disjuncts, isNull: false);
  if (nonNull != null) return ParamGroup(nonNull, atLeastOne: true, atMostOne: false);

  // a == null || b == null  (with more operands it only says "not all of them")
  final isNull = _namesIfAll(disjuncts, isNull: true);
  if (isNull != null && isNull.length == 2) {
    return ParamGroup(isNull, atLeastOne: false, atMostOne: true);
  }
  return null;
}

/// True when the field named after [param] ends up holding the argument
/// unchanged, so a getter of that name must return what was passed.
///
/// That is the case when [param], declared by [constructor], is
///
///   * `this.x`;
///   * `super.x`, and the super constructor stores its `x`;
///   * a plain `x` the constructor copies as is: an initializer `x = x`,
///     `_x = x` (the private field behind a getter `x`) or `x = x ?? …`, or
///     an argument `x: x` (or `x` in the same position) to the `super(…)` /
///     `this(…)` call, to the constructor a redirecting factory names, or to
///     the constructor of its own class a factory body calls — and that
///     target stores its `x`.
///
/// False for a param the constructor transforms before storing
/// (`debugLabel = kReleaseMode ? null : debugLabel`), stores under another
/// name, hands to something other than the field, or drops.
bool storesArgument(ConstructorElement constructor, FormalParameterElement param,
    {int depth = 0}) {
  if (depth > 8) return false;
  if (param is FieldFormalParameterElement) return true;

  final name = param.name;
  if (name == null) return false;
  bool targetStores(ConstructorElement? target, FormalParameterElement? targetParam) =>
      target != null &&
      targetParam != null &&
      targetParam.name == name &&
      storesArgument(target, targetParam, depth: depth + 1);

  if (param is SuperFormalParameterElement) {
    return targetStores(constructor.superConstructor, param.superConstructorParameter);
  }

  final declaration = _declarationOf(constructor);
  if (declaration == null) return false;

  // factory Foo.bar({x}) = Target;
  if (declaration.redirectedConstructor != null) {
    final target = constructor.redirectedConstructor;
    return targetStores(target, _paramNamed(target, name));
  }

  for (final initializer in declaration.initializers) {
    if (initializer is ConstructorFieldInitializer) {
      final field = initializer.fieldName.name;
      if ((field == name || field == '_$name') && _keepsArgument(initializer.expression, name)) {
        return true;
      }
    } else if (initializer is SuperConstructorInvocation) {
      final target = constructor.superConstructor;
      if (targetStores(target, _forwardedTo(initializer.argumentList, name, target))) return true;
    } else if (initializer is RedirectingConstructorInvocation) {
      final target = constructor.redirectedConstructor;
      if (targetStores(target, _forwardedTo(initializer.argumentList, name, target))) return true;
    }
  }

  if (!constructor.isFactory) return false;

  // factory Foo.bar({x}) { …; return Foo(x: x); }
  final finder = _OwnConstructorCalls(constructor.enclosingElement, name);
  declaration.body.accept(finder);
  if (finder.shadowed) return false;
  for (final (target, arguments) in finder.calls) {
    if (targetStores(target, _forwardedTo(arguments, name, target))) return true;
  }
  return false;
}

/// `x`, or `x ?? fallback`: the value is the argument whenever one is given.
bool _keepsArgument(Expression e, String name) {
  e = _unwrap(e);
  if (e is BinaryExpression && e.operator.type == TokenType.QUESTION_QUESTION) {
    return _isReferenceTo(e.leftOperand, name);
  }
  return _isReferenceTo(e, name);
}

FormalParameterElement? _paramNamed(ConstructorElement? constructor, String name) =>
    constructor?.formalParameters.where((p) => p.name == name).firstOrNull;

bool _isReferenceTo(Expression e, String name) {
  e = _unwrap(e);
  return e is SimpleIdentifier && e.name == name;
}

/// The param of [target] that receives the bare identifier [name] in
/// [arguments], or null when [name] is not passed through unchanged.
FormalParameterElement? _forwardedTo(
    ArgumentList arguments, String name, ConstructorElement? target) {
  if (target == null) return null;
  var position = 0;
  for (final argument in arguments.arguments) {
    if (argument is NamedArgument) {
      if (_isReferenceTo(argument.argumentExpression, name)) {
        return _paramNamed(target, argument.name.lexeme);
      }
    } else {
      if (_isReferenceTo(argument.argumentExpression, name)) {
        final positional = target.formalParameters.where((p) => p.isPositional).toList();
        return position < positional.length ? positional[position] : null;
      }
      position++;
    }
  }
  return null;
}

/// Collects, in a factory body, the calls to constructors of the factory's
/// own class, and whether a local variable hides the param called [name].
class _OwnConstructorCalls extends RecursiveAstVisitor<void> {
  final InterfaceElement owner;
  final String name;
  final calls = <(ConstructorElement, ArgumentList)>[];
  bool shadowed = false;

  _OwnConstructorCalls(this.owner, this.name);

  void _record(String? typeName, String? constructorName, ArgumentList arguments) {
    if (typeName != owner.name) return;
    final target = owner.constructors
        .where((c) => (c.name ?? 'new') == (constructorName ?? 'new'))
        .firstOrNull;
    if (target != null) calls.add((target, arguments));
  }

  // A parsed (unresolved) `Foo(…)` / `Foo.named(…)` is a method invocation.
  @override
  void visitMethodInvocation(MethodInvocation node) {
    final target = node.target;
    if (target == null) {
      _record(node.methodName.name, null, node.argumentList);
    } else if (target is SimpleIdentifier) {
      _record(target.name, node.methodName.name, node.argumentList);
    }
    super.visitMethodInvocation(node);
  }

  @override
  void visitInstanceCreationExpression(InstanceCreationExpression node) {
    _record(node.constructorName.type.name.lexeme, node.constructorName.name?.name,
        node.argumentList);
    super.visitInstanceCreationExpression(node);
  }

  @override
  void visitVariableDeclaration(VariableDeclaration node) {
    if (node.name.lexeme == name) shadowed = true;
    super.visitVariableDeclaration(node);
  }
}
