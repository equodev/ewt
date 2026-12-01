// generator/lib/constructor_constraints.dart
//
// Reads the nullability constraints a Flutter constructor states in its
// initializer `assert`s — "one of these must be given", "these two cannot
// both be given" — so a caller that picks which optional params to set can
// build an instance the constructor accepts.
//
// The param types cannot express these rules (every member is declared
// nullable), and a release build strips the asserts, so an instance that
// breaks one is not rejected: it is built and fails later, inside the widget,
// with an unrelated null-check error.

import 'package:analyzer/dart/analysis/results.dart';
import 'package:analyzer/dart/ast/ast.dart';
import 'package:analyzer/dart/ast/token.dart';
import 'package:analyzer/dart/element/element.dart';

/// A set of constructor params constrained together by one assert.
class ParamGroup {
  /// Param names, in the order the assert mentions them.
  final List<String> names;

  /// At least one of [names] must be non-null.
  final bool atLeastOne;

  /// At most one of [names] may be non-null.
  final bool atMostOne;

  const ParamGroup(this.names, {required this.atLeastOne, required this.atMostOne});

  @override
  String toString() {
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
