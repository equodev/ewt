part of '../../gen.dart';

class ImmutableGen extends ObjStGen {
  ImmutableGen(super.types, super.dartClass);

  @override
  void writeJavaDecl(String extend, bool isInterface) {
    // First call the base ObjStGen implementation for common imports
    super.writeJavaDecl(extend, isInterface);
    // Then complete with the class declaration that would normally be done in WidgetGen
    ctx.javaFile.writeln(
        'public ${!dartClass.isAbstract ? 'class' : _isInterface ? 'interface' : 'abstract class'} $widgetClass$extend {');
  }

  @override
  void writeJavaConstructors() {
    if (!_isInterface) {
      // java-11 split: the builder holds only a foreign-free `int id` (inherited from
      // NativeObj.Base), so the class loads on any JVM >= 11. The FFM struct (MemorySegment)
      // stays inside the FFM WidgetConstructors, never on the builder surface.
      ctx.javaFile
          .writeln('  protected $widgetClass() {}');
      ctx.javaFile
        ..writeln('  $widgetClass(int id) {')
        ..writeln('    this.id = id;')
        ..writeln('    if (id <= 0) throw new RuntimeException("Failed to created widget $widgetClass");')
        // java-11 split: adopt the native struct the FFM factory just built (null on comm / bare-id
        // construction), so read-back getters can hand it back to the FFM impl. GC'd with this widget.
        ..writeln('    this.nativeStruct = factories().takeLastStruct();')
        ..writeln('  }');
    }
  }

  @override
  void writeJavaInstanceBody(String factoryName, Params jParams, FunctionTypedElement node) {
    if (node.returnType.element is EnumElement) {
      super.writeJavaInstanceBody(factoryName, jParams, node);
      return;
    }
    if (node.returnType is VoidType) {
      ctx.javaFile
        .writeln('    factories().$factoryName(${jParams.names});');
    } else {
      // Factory returns a foreign-free int id (see type4FFMRet); build via the int ctor.
      ctx.javaFile.writeln('    int id = factories().$factoryName(${jParams.names});');
      writeJavaReturnCheck(node.returnType, 'Failed to created widget $widgetClass');
      ctx.javaFile
        ..writeln(
            '    return new ${types.type4J(node.returnType)}(id);');
    }
  }

  @override
  MemberEmitter get memberEmitter => const ImmutableMemberEmitter();

  Iterable<FieldElement> callableFields() => getCallableFields(dartClass);

  @override
  Set<String> javaGetterNames() => {for (final f in structFields()) f.name!};

  /// The members of this class's C struct after `id`: the Java superclass's
  /// struct members first, then the fields this class declares.
  ///
  /// The Java class inherits its superclass's getters, and each of those
  /// reads `nativeStruct` at the superclass struct's offsets. `nativeStruct`
  /// is this class's own struct, so it has to begin with the superclass's
  /// layout or the inherited getter reads out of bounds (or, worse, in
  /// bounds on unrelated members).
  List<FieldElement> structFields() {
    final inherited = _javaSuperclassGen?.structFields() ?? const <FieldElement>[];
    final inheritedNames = {for (final f in inherited) f.name};
    return [
      ...inherited,
      ...callableFields().where((f) => !inheritedNames.contains(f.name)),
    ];
  }

  /// The generator of the class the emitted Java class extends, when that
  /// class lays its struct out the way this one does.
  ImmutableGen? get _javaSuperclassGen {
    final superclass = javaSuperclass;
    if (superclass == null) return null;
    final gen = types.getGen(superclass.element);
    return gen is ImmutableGen && gen.memberEmitter is ImmutableMemberEmitter ? gen : null;
  }
}
