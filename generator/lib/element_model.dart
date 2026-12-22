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

/// The name of the static factory a class declares for one of its
/// constructors, given the name the constructor is emitted under and the
/// names of the getters the Java class has ([javaGetters]).
///
/// It is that name, unless the factory takes no arguments and a getter has
/// it too: Java cannot hold a static `text()` next to the getter `text()`
/// (`Offstage({this.offstage = true})`, `CupertinoTextSelectionToolbarButton
/// .text` with its `text` field). The getter keeps the Flutter name and the
/// factory becomes `createText()`. The `EWT.*` entry points do not go
/// through this name.
String inClassFactoryName(Set<String> javaGetters, String factory, {required bool takesArguments}) =>
    !takesArguments && javaGetters.contains(factory)
        ? 'create${factory[0].toUpperCase()}${factory.substring(1)}'
        : factory;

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
