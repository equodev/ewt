import 'package:analyzer/dart/element/element.dart';

extension CallSiteName on FormalParameterElement {
  /// The name a caller writes for this parameter: the public name of a private
  /// named parameter (`{this._padding}` is passed as `padding:`), or '' when
  /// the parameter is unnamed (a positional slot of a function type).
  String get callName => name ?? '';
}

/// The name a factory is emitted under: '' for an unnamed constructor, which
/// the element model names `new`.
String factoryElementName(FunctionTypedElement node) =>
    node is ConstructorElement && node.name == 'new' ? '' : node.name!;

/// How Dart source invokes [node]: `Class` or `Class.named` for a constructor,
/// the bare name for anything else.
String invocationName(FunctionTypedElement node) {
  if (node is! ConstructorElement) return node.displayName;
  final name = factoryElementName(node);
  final className = node.enclosingElement.name!;
  return name.isEmpty ? className : '$className.$name';
}

/// [element]'s fields in the order the emitted members follow: the declared
/// fields first, then the ones a getter or setter induces, each group in
/// source order.
List<FieldElement> fieldsInEmitOrder(InterfaceElement element) => [
      ...element.fields.where((f) => f.isOriginDeclaration),
      ...element.fields.where((f) => !f.isOriginDeclaration),
    ];
