part of '../../gen.dart';

class WidgetGen implements AGen {
  Types types;
  ClassElement dartClass;
  String widgetClass;
  String widgetField;
  final EmitContext ctx = EmitContext();

  bool hasMembers = false;

  bool _isInterface = false;

  /// Optional companion class (named `<TargetClass>Methods` in generation_index.dart).
  /// Its public static methods whose first parameter is typed as the target class are
  /// emitted as instance methods on this widget's Java file — first param becomes the
  /// implicit receiver via `this.id`.
  ClassElement? methodsCompanion;

  WidgetGen(this.types, this.dartClass):
        widgetClass = dartClass.name!,
        widgetField = escapeReserved('${dartClass.name![0].toLowerCase()}${dartClass.name!.substring(1)}');

  String objType() => 'DartObj';

  @override
  String dartToC(String theVar) => '_addWidget($theVar)';

  bool _isSupportedFactory(FunctionTypedElement n) =>
      !n.formalParameters.any((p) => p.isRequired && !types.supportedType(p.type)) &&
      types.supportedType(n.returnType);

  /// True for abstract *classes* (not interfaces) that expose Dart `factory`
  /// constructors we can generate — currently `ImageFilter` and `ColorFilter`
  /// (see emit/special/image_filter_gen.dart / color_filter_gen.dart).
  ///
  /// Skips (a) abstract classes that Java would emit as interfaces (Animation,
  /// Future, EdgeInsetsGeometry) since interfaces can't hold `static factories`
  /// nor Immutables `@Builder.Factory`; and (b) abstract classes that already
  /// have a concrete subclass in the widget set (e.g. `BorderRadiusGeometry`
  /// has `BorderRadius` — emitting factories on both would produce
  /// Java-illegal covariant static-hiding). The membership decision lives on
  /// each generator subclass via [isAbstractFactoryHost] — no scattered
  /// allowlist to keep in sync.
  bool get _hasAbstractFactoryCtors {
    if (!dartClass.isAbstract) return false;
    if (!isAbstractFactoryHost) return false;
    return dartClass.constructors.where((f) => f.isPublic && f.isFactory)
        .any(_isSupportedFactory);
  }

  /// Java rejects `<T extends Object?>`; strip nullable / Object bounds so
  /// generic widgets (Draggable, TweenAnimationBuilder, etc.) emit valid Java.
  /// Kept naked on the class declaration to preserve compatibility with existing
  /// consumers (e.g. `AnimationController extends Animation<Double>`, which
  /// would not satisfy a `T extends NativeObj` constraint).
  String _sanitizeTypeParam(TypeParameterElement tp) {
    final bound = tp.bound;
    if (bound == null || bound.isDartCoreObject) return tp.name!;
    return '${tp.name} extends ${types.type4J(bound)}';
  }

  /// Type-parameter prefix for static factory methods on generic widgets.
  /// Constrains unbounded params to `T extends NativeObj` so marshaling through
  /// `ptrObj(Optional<T>)` compiles at the call site.
  String get _factoryTypeParamPrefix {
    if (dartClass.typeParameters.isEmpty) return '';
    final decl = dartClass.typeParameters.map((tp) {
      final bound = tp.bound;
      if (bound == null || bound.isDartCoreObject) return '${tp.name} extends NativeObj';
      return '${tp.name} extends ${types.type4J(bound)}';
    }).join(', ');
    return '<$decl>';
  }

  /// Naked type parameters (no bound), used when emitting the `<T>` prefix on
  /// static factory methods that must propagate the containing class's generics.
  String get _typeParamPrefix =>
      dartClass.typeParameters.isEmpty ? '' : '<${dartClass.typeParameters.map((t) => t.name).join(', ')}>';

  // ---------- Subclass extension points (see emit/special/*) ----------
  //
  // Widgets whose emitted shape diverges from the default flow subclass
  // WidgetGen (via Types.getGen) and override one of these hooks instead of
  // being handled with `if (widgetClass == 'X')` branches scattered across
  // emitters. Add a hook rather than inlining a check.

  /// Extra Java class body written before the synthetic `build()` method.
  /// Default: no-op. Overridden by widgets that need extra Java members
  /// (e.g. AnimationController's web-command routing infrastructure).
  void writeExtraJavaClassBody() {}

  /// Emitted at the start of the void-return branch in the Java instance
  /// method wrapper, before the FFM call. Lets a widget short-circuit or
  /// preroute the call in web mode. [restParamNames] is the comma-joined
  /// argument list (receiver excluded), for preludes that must ship an arg.
  /// Default: no-op.
  void writeVoidMethodWebPrelude(String factory, String restParamNames) {}

  /// Hook for the non-void return branch of the Java instance method wrapper.
  /// Return true to indicate the return statement was emitted by the
  /// override; return false to fall back to the standard
  /// `return types.paramValueFFMtoJ(...)`. Default: false.
  bool tryWriteCustomInstanceMethodReturn(String factory, DartType returnType) => false;

  /// Emitted at the start of the non-void-return branch in the Java instance
  /// method wrapper, BEFORE the FFM call. Symmetric with
  /// [writeVoidMethodWebPrelude]: the override emits an
  /// `if (isWebMode()) { return ...; }` guard; the FFM path emits
  /// unconditionally afterwards (unreachable in web mode because of the
  /// early return). Default: no-op.
  ///
  /// [restParamNames] is the comma-joined list of the non-receiver Java arg
  /// names (matching what would be passed to the FFM call), so the override
  /// can forward primitive values verbatim into a JSON payload. Empty when
  /// the method takes only the receiver.
  void writeNonVoidMethodWebPrelude(
      String factory, DartType returnType, String restParamNames) {}

  /// Whether to skip emitting a @Override into javaSerializer for this
  /// factory. Used by widgets whose serializer form is hand-maintained
  /// downstream (e.g. SubAnimatedState.animationController is threaded
  /// through EwtWebCapture). Default: false.
  bool skipJavaSerializer(String factory) => false;

  /// The Dart-side constructor name emitted by writeDFactory for
  /// `new $ctor(...)`. Default: [widgetClass]. Overridden by SubclassGen
  /// (to `node.displayName`) and SubStateful/SubStatelessWidgetGen
  /// (prefix with `_Tracked` — see factories.dart for the tracked variant).
  String dartFactoryCtorClass(FunctionTypedElement node) => widgetClass;

  /// The type arguments a constructor call of [node] spells out: `<Object>`, or each type
  /// parameter's bound, when [node] takes a value typed by one of its class's type parameters
  /// (`Radio<T>.value`, `DropdownMenuItem<T>.value`). Java passes any object there, so an
  /// inferred T would be whatever the decoded argument's static type is; and the widgets of
  /// one group have to agree on T (a `RadioGroup<T>` finds its radios by their exact type).
  /// Empty for every other call, and when a bound refers to a type parameter.
  String valueTypeArguments(FunctionTypedElement node) {
    if (node is! ConstructorElement || dartFactoryCtorClass(node) != widgetClass) return '';
    final typeParams = dartClass.typeParameters;
    final takesValue = node.formalParameters.any((p) {
      final t = p.type;
      return t is TypeParameterType && typeParams.any((tp) => tp.name == t.element.name);
    });
    if (!takesValue) return '';
    final args = <String>[];
    for (final tp in typeParams) {
      final bound = tp.bound;
      if (bound == null || bound.isDartCoreObject) {
        args.add('Object');
      } else if (bound is InterfaceType && bound.typeArguments.isEmpty) {
        args.add(bound.element.name!);
      } else {
        return '';
      }
    }
    return '<${args.join(', ')}>';
  }

  /// Custom writer for the whole `@Override ... $factoryName(...)` body in
  /// [EmitContext.javaSerializer]. Return true to short-circuit the default
  /// emission. Default: false. Used by widgets whose serializer body is not
  /// a plain node record (e.g. ListView.builder eager-expands children).
  bool tryEmitCustomJavaSerializer(
    FunctionTypedElement node,
    String factoryName,
    String factory,
    Params jParamsFFM,
    String jtp,
    String? objStClass,
  ) => false;

  /// Extra fields written into the just-allocated *ObjSt struct inside the
  /// Java serializer. Called after `$objStClass.id(st, id)` and before
  /// `return st`. Default: no-op. MaterialColorGen uses this to populate
  /// the shadeXXX color-id fields from the swatch.
  void emitExtraJavaSerializerFields(String factoryName, String objStClass) {}

  /// Custom writer for the web decoder entry in
  /// [EmitContext.dartWebDecoders]. Return true to short-circuit the default
  /// emission (either because a bespoke entry was written or because the
  /// factory has no useful web decoder). Default: false.
  bool tryEmitCustomWebDecoder(String factory, String factoryName, FunctionTypedElement node) => false;

  /// Whether to emit a `factories_web_gen.dart` decoder entry for a companion
  /// instance method. Return false for methods that don't participate in the
  /// decoder table because they route via a dedicated side-channel in web
  /// mode — [ImperativeControllerGen.futureAsyncMethods] is the canonical
  /// case (async futures ship through [SubAnimatedState.sendAsyncAnimCommand] and
  /// never look up the decoder). Emitting a dead entry would still have to
  /// compile against Flutter's real signature, which uses named args for
  /// most non-primitive params (velocity, duration, curve) and would fail.
  /// Default: true.
  bool shouldEmitWebInstanceDecoder(String factory) => true;

  /// Whether to skip the "web mode" branch in [ObjStGen.writeJavaFieldAccessor].
  /// True for widgets whose field accessors are pre-resolved at serialize
  /// time (MaterialColor's shade fields). Default: false.
  bool get skipWebFieldAccessor => false;

  /// Whether this abstract class should emit factory constructors as static
  /// Java factories (see [_hasAbstractFactoryCtors]). Default: false.
  /// ImageFilterGen / ColorFilterGen override to true.
  bool get isAbstractFactoryHost => false;

  /// Skips static-factory emit for return types the FFM bridge can't hand
  /// back to Java today. Bare `List<Widget>` was already excluded via
  /// `isDartCoreList` because the invoke-path returns an ArrayC struct that
  /// needs an arena arg (which the static-method emitter doesn't wire). The
  /// same is true for `Iterable<Widget>` now that IterableHandler makes it a
  /// supported type — without this filter, `ListTile.divideTiles` would
  /// emit an `int` Java return that mismatches the C-side ArrayC.
  bool _isCollectionReturn(DartType t) {
    if (t.isDartCoreList) return true;
    if (t is InterfaceType && t.element.name == 'Iterable') return true;
    return false;
  }

  @override
  void gen() {
    var constructors = dartClass.constructors.where((f) => f.isPublic);
    var staticMethods = dartClass.methods.where((m) => m.isStatic && m.isPublic && !_isCollectionReturn(m.returnType));
    var consts = dartClass.fields.where((f) => f.isStatic && f.isConst);
    var companionMethods = methodsCompanion?.methods.where((m) => m.isStatic && m.isPublic && _isCompanionInstanceMethod(m)) ?? const <MethodElement>[];
    // Abstract classes can still expose Dart `factory` constructors (e.g.
    // `ImageFilter.blur(...)` is a factory on the abstract `ImageFilter`);
    // treat those as generatable so callers get concrete instances.
    var abstractFactoryConstructors = _hasAbstractFactoryCtors
        ? constructors.where((c) => c.isFactory)
        : const <ConstructorElement>[];
    var hasSupportedFactory = (!dartClass.isAbstract && (constructors.any(_isSupportedFactory) || staticMethods.any(_isSupportedFactory)))
        || abstractFactoryConstructors.any(_isSupportedFactory);
    var hasPrivateConsts = consts.where(isPrivateConst).isNotEmpty;
    var hasCompanionMethods = companionMethods.any(_isSupportedFactory);
    hasMembers = hasSupportedFactory || hasPrivateConsts || hasCompanionMethods;
    writeHeaders(hasMembers);
    if (hasMembers) {
      ctx.dartAssigns.writeln('void _setup$widgetClass(WidgetFactories f) {');
    }
    writeJavaConstructors();
    if (!dartClass.isAbstract) {
      for (var constr in constructors) {
        writeFactory(constr);
      }
      for (var constr in dartClass.methods.where((m) => m.isStatic && m.isPublic && !_isCollectionReturn(m.returnType) /*&& m.returnType == dartClass.thisType*/)) {
        writeFactory(constr);
      }
    } else {
      for (var constr in abstractFactoryConstructors) {
        writeFactory(constr);
      }
    }
    // Companion methods are emitted regardless of abstract-ness: subclasses
    // (e.g. PointerHoverEvent extends PointerEvent) inherit them via Java's
    // normal method inheritance, so a companion on PointerEvent surfaces on
    // every concrete Pointer*Event class.
    for (var method in companionMethods) {
      writeInstanceMethod(method, methodsCompanion!.name!);
    }
    // .of(context) affordance: for widgets listed in contextBoundWidgets,
    // walk the state class returned by `Widget.of(BuildContext)` and emit
    // a `public static` on the target Java class for each eligible method.
    if (contextBoundWidgets.contains(widgetClass)) {
      writeContextBoundStateMethods();
    }
    writeMembers();
    if (consts.isNotEmpty) {
      var c=1;
      for (var constr in consts) {
        writeConst(constr, c++);
      }
    }
    if (hasMembers) {
      ctx.dartAssigns.writeln('}');
    }
    writeFooter(hasMembers);
    if (dartClass.supertype != null) {
      types.addRequiredType(dartClass.supertype as DartType);
    }
  }

  void writeJavaConstructors() {
    if (!_isInterface) {
      ctx.javaFile
          .writeln('  protected $widgetClass() {}');
      ctx.javaFile..writeln('  $widgetClass(int id) {')..writeln(
          '    this.id = id;')..writeln('  }');
      if (!dartClass.isAbstract) {
        ctx.javaFile.writeln('  public static $widgetClass byId(int id) { return new $widgetClass(id); }');
        // Register this class with the NativeObj type registry so callback-
        // arg marshallers that receive an `Object?` id + Dart runtimeType
        // name can reconstruct a properly-typed wrapper (see
        // `NativeObj.byIdAndType`). Keyed on the Dart class name — matches
        // what `value.runtimeType.toString()` returns for a plain instance.
        ctx.javaFile.writeln(
            '  static { NativeObj.register("$widgetClass", $widgetClass::byId); }');
      }
    }
  }

  String genJavaClass() {
    return ctx.javaFile.toString();
  }

  String genDartFactories() {
    return '${ctx.dartAssigns}${ctx.dartFns}';
  }

  void write() {
    _writeJ(widgetClass, ctx.javaFile.toString());
    _writeJ('${widgetClass}I', ctx.builderFile.toString());
  }


  /// The nearest supertype with a public name; private intermediates are
  /// never emitted (see the walk's rationale in [writeHeaders]).
  InterfaceType? get _effectiveSupertype {
    InterfaceType? s = dartClass.supertype;
    while (s != null && s.element.name!.startsWith('_')) {
      s = s.element.supertype;
    }
    return s;
  }

  /// The supertype the emitted Java class `extends`, or null when it extends
  /// `NativeObj.Base` or is emitted as an interface. Mirrors the `extends`
  /// decision in [writeHeaders].
  InterfaceType? get javaSuperclass {
    final s = _effectiveSupertype;
    if (s == null || s.isDartCoreObject) return null;
    if (isInterface(dartClass) && !_hasAbstractFactoryCtors) return null;
    return isInterface(s.element) ? null : s;
  }

  void writeHeaders(bool hasMembers) {
    ctx.javaFile
        .writeln('package dev.equo.ewt;');
    _isInterface = isInterface(dartClass);
    // Abstract classes with factory ctors we plan to emit must NOT be Java
    // interfaces (interfaces can't hold @Builder.Factory static methods that
    // reference `factories`). See _hasAbstractFactoryCtors.
    if (_isInterface && _hasAbstractFactoryCtors) _isInterface = false;
    // var extend = dartClass.typeParameters.isNotEmpty ? '<${dartClass.typeParameters.join(', ')}>' : '';
    var extend = dartClass.typeParameters.isNotEmpty ? '<${dartClass.typeParameters.map(_sanitizeTypeParam).join(', ')}>' : '';
    List<String> builderExtend = [];
    List<InterfaceType> trulyInterfaces = [];
    // Walk past private-named intermediate supertypes. Referencing a Flutter
    // `_PrivateClass` from our emitted Java leaks an implementation-private
    // identifier into our surface, and — more critically — pulling a private
    // *concrete* Flutter class into `factories_gen.dart` fails Dart's
    // library-private identifier rules (see the `_DropdownMenuItemContainer`
    // landmine that blocked `DropdownMenuItem`). Symmetric with the skip in
    // `Types.addRequiredType`, so the private class is never queued at all.
    final effectiveSupertype = _effectiveSupertype;
    if (effectiveSupertype != null && !effectiveSupertype.isDartCoreObject) {
      if (!_isInterface && isInterface(effectiveSupertype.element)) {
        extend += ' extends NativeObj.Base';
        trulyInterfaces = [effectiveSupertype];
      } else {
        extend += ' extends ${toJavaClass(effectiveSupertype)}';
        builderExtend = ['${toJavaClassUngeneric(effectiveSupertype)}I'];
      }
    }
    else {
      extend += ' extends ${!_isInterface ? 'NativeObj.Base' : 'NativeObj, ${widgetClass}I'}';
      builderExtend = ['NativeObj.I'];
    }
    trulyInterfaces += dartClass.interfaces.where((i) =>
        i.interfaces.any((i) => i.element is ClassElement)).toList();
    if (_isInterface) {
      // A Java interface lists every supertype after a single `extends` — it
      // never uses `implements`. Fold the interface list into the extends
      // clause, keeping NativeObj and the `I` marker present exactly once.
      final iName = '${widgetClass}I';
      final supers = <String>[];
      if (!extend.contains(' extends ')) supers.add('NativeObj');
      supers.addAll(trulyInterfaces.map((i) => toJavaClass(i)));
      if (extend.contains(' extends ')) {
        if (supers.isNotEmpty) extend += ', ${supers.join(', ')}';
        if (!RegExp('\\b$iName\\b').hasMatch(extend)) extend += ', $iName';
      } else {
        supers.add(iName);
        extend += ' extends ${supers.join(', ')}';
      }
      builderExtend += trulyInterfaces.map((i) => '${toJavaClassUngeneric(i)}I').toList();
    } else if (trulyInterfaces.isNotEmpty) {
      extend += ' implements ${trulyInterfaces.map((i) => toJavaClass(i)).join(', ')}, ${widgetClass}I';
      builderExtend += trulyInterfaces.map((i) => '${toJavaClassUngeneric(i)}I').toList();
    } else {
      extend += ' implements ${widgetClass}I';
    } if (!dartClass.isAbstract || _hasAbstractFactoryCtors) {
      // Abstract classes that expose Dart `factory` constructors emit Immutables
      // @Builder.Factory methods too, so they need the same imports.
      ctx.javaFile
        ..writeln('import java.util.*;')
        ..writeln('import java.util.function.*;')
        ..writeln('import dev.equo.ewt.util.*;')
        ..writeln('import org.immutables.builder.Builder;');
    } else {
      ctx.javaFile
        .writeln('import java.util.*;');
    }
    // Companion methods emit into the target class's file. If the target isn't
    // itself ObjSt-backed, ObjStGen.writeJavaDecl doesn't run, so add the
    // imports its emitted return-conversion code needs:
    //   - MemorySegment when a companion returns an ObjSt-backed type
    //   - WidgetConstructorsBase.* for helpers like intToBool used by
    //     primitive returns (`boolean`, etc.)
    if (methodsCompanion != null) {
      // Companion methods often take `Consumer` / `Function` / `Supplier`
      // callback params (Future.then, etc.), which live in java.util.function.
      // The abstract-class-no-factory branch above only imports java.util
      // (no `.function.*`), so add it here when a companion is present to
      // avoid unresolved-symbol errors in the emitted body.
      if (dartClass.isAbstract && !_hasAbstractFactoryCtors) {
        ctx.javaFile.writeln('import java.util.function.*;');
      }
      // Foreign-free: companion classes with primitive (boolean) returns need intToBool, which lives
      // on NativeObj.Base. No MemorySegment / FFM import — returns marshal as int ids.
      ctx.javaFile.writeln('import static dev.equo.ewt.NativeObj.Base.intToBool;');
    }
    writeJavaDecl(extend, _isInterface);
    if (hasMembers) {
      ctx.pendingStructHeader = '  struct ${widgetClass}St {';
    }

    ctx.builderFile
      ..writeln('package dev.equo.ewt;')
      ..writeln('public interface ${widgetClass}I extends ${builderExtend.join(', ')} {\n'
          '  @Override\n'
          '  $widgetClass build();\n'
          '}');
  }

  void writeJavaDecl(String extend, bool isInterface) {
    if (!dartClass.isAbstract) {
      ctx.javaFile
          .writeln('public class $widgetClass$extend {');
      // ..writeln('  static final WidgetConstructors factories = WidgetConstructors.instance;');
    } else {
      ctx.javaFile
          .writeln('public ${isInterface ? 'interface' : 'abstract class'} $widgetClass$extend {');
    }
  }

  void writeFooter(bool hasMembers) {
    writeExtraJavaClassBody();
    // Note: return type is intentionally raw for generic widgets. Parametrizing
    // it (e.g. `State<T> build()`) breaks `SubclassGen`'s hand-emitted
    // `createState(...).build()` chain in `SubStatefulWidget.createStateFn`
    // (S from the enclosing method vs T inferred from State — Java refuses to
    // unify). The raw-type warning on Draggable.build()/DragTarget.build() is
    // the tolerable cost.
    ctx.javaFile.writeln('  @Override\n'
        '  ${_isInterface ? 'default' : 'public'} $widgetClass build() {\n'
        '    return this;\n'
        '  }');
    ctx.javaFile.writeln('}');
    if (hasMembers && ctx.pendingStructHeader == null) {
      ctx.headerFile.writeln('  } $widgetField;');
    }
    ctx.pendingStructHeader = null;
  }

  void writeFactory(FunctionTypedElement node) {
    final blocked = node.formalParameters.any((p) => p.isRequired && !types.supportedType(p.type)) || !types.supportedType(node.returnType);
    GenTrace.current?.factory(dartClass, node, emitted: !blocked);
    if (blocked) {
      return;
    }
    final elementName = factoryElementName(node);
    String factory = elementName.isEmpty ? widgetField : elementName;
    String factoryName = '$widgetField${factory.firstUpper()}';
    // Immutables derives the builder name from the @Builder.Factory method, so
    // it has to be built from factoryName rather than from widgetClass. The two
    // only agree while widgetField.firstUpper() == widgetClass, which stops
    // holding once widgetField is escaped (Switch -> switch_).
    String builderClass = '${factoryName.firstUpper()}Builder';
    if (node is ConstructorElement) {
      writeJavaFactory(node, factoryName, builderClass, factory);
    } else {
      writeJavaFactoryForStatic(node, factoryName, factory);
    }
    writeJavaSerializer(node, factoryName, factory);
    writeWebDecoder(factory, factoryName, node);
    // ctx.headerFile
    // .writeln("    int (*$factory)(${cParams.decl});");
    // CLang(generation).writeField(ctx.headerFile, factory, 'int', params: node.parameters);
    writeCFactory(factory, node, 'int');
    // var gen = generation.getGen(node.returnType.element!);
    // if (gen is WidgetGen) {
    //   gen.writeDFactory(factory, factoryName, node);
    //   ctx.dartAssigns.write(gen.ctx.dartAssigns);
    //   ctx.dartFns.write(gen.ctx.dartFns);
    // } else {
    writeDFactory(factory, factoryName, node);
    // }
  }

  /// A companion method qualifies for emission when its first parameter is
  /// either the target class (instance-style: emitted as an instance method
  /// with `this` as receiver) or `BuildContext` (context-style: emitted as a
  /// public static on the target's Java class — the companion body typically
  /// looks up state via `Target.of(context)`).
  bool _isCompanionInstanceMethod(MethodElement m) =>
      m.formalParameters.isNotEmpty &&
      (m.formalParameters.first.type.element == dartClass.thisType.element
          || _isContextReceiver(m));

  /// True when the first companion parameter is BuildContext — the method is
  /// meant to be invoked as `Target.methodName(ctx, ...)` in Java, letting the
  /// companion body dispatch through the ambient `Target.of(context)`.
  static bool _isContextReceiver(MethodElement m) =>
      m.formalParameters.isNotEmpty &&
      m.formalParameters.first.type.element?.name == 'BuildContext';

  /// Emits a companion method. Instance-style (self-receiver) becomes an
  /// instance method; context-style (BuildContext-receiver) becomes a public
  /// static. Both share the same underlying FFM factory + Dart bridge; only
  /// the Java surface + serializer coverage differ.
  void writeInstanceMethod(FunctionTypedElement node, String companionClassName) {
    if (!_isCompanionInstanceMethod(node as MethodElement)) return;
    if (node.formalParameters.any((p) => p.isRequired && !types.supportedType(p.type)) || !types.supportedType(node.returnType)) {
      return;
    }
    String factory = node.name!;
    String factoryName = '$widgetField${factory.firstUpper()}';
    if (_isContextReceiver(node)) {
      writeJavaStaticContextMethod(node, factoryName, factory);
      // Context methods are imperative (invoked at runtime); they don't
      // participate in static-tree web serialization or decoding — the web
      // path is for building trees, not for calling `.of(context).X()`.
    } else {
      writeJavaInstanceMethod(node, factoryName, factory);
      writeJavaSerializer(node, factoryName, factory);
      writeWebInstanceDecoder(factory, factoryName, node);
    }
    writeCFactory(factory, node, 'int');
    writeDInstanceMethod(factory, factoryName, node, companionClassName);
  }

  /// Methods on Flutter State / Data superclasses (and framework machinery)
  /// that are noise if we try to expose them as imperative Java statics.
  static const _contextBoundSkip = <String>{
    'build', 'initState', 'dispose', 'setState', 'didUpdateWidget',
    'didChangeDependencies', 'reassemble', 'activate', 'deactivate',
    'debugFillProperties', 'toString', 'toStringShort', 'noSuchMethod',
    'debugDescribeChildren', 'debugDescribeInternal', 'createElement',
    'updateShouldNotify', 'updateShouldNotifyDependent', 'inheritFromElement',
  };

  /// Implements the `.of(context)` affordance driven by `contextBoundWidgets`.
  /// For this widget's `.of(BuildContext) → StateClass` static, iterates the
  /// state class's *class-declared* public instance methods and emits each as
  /// a `public static <ret> methodName(BuildContext ctx, <args>)` on the
  /// widget's Java class, dispatched at runtime through
  /// `Widget.of(context).method(args)`. Framework noise (build/setState/…) is
  /// skipped by name; unsupported signatures are skipped by the type system.
  void writeContextBoundStateMethods() {
    final ofMethod = dartClass.methods.where((m) =>
        m.isStatic && m.isPublic && m.name == 'of' &&
        m.formalParameters.length == 1 &&
        m.formalParameters.first.type.element?.name == 'BuildContext').firstOrNull;
    if (ofMethod == null) {
      warn('$widgetClass: listed in contextBoundWidgets but has no static .of(BuildContext)');
      return;
    }
    final stateElement = ofMethod.returnType.element;
    if (stateElement is! ClassElement) {
      warn('$widgetClass: .of(context) does not return a class');
      return;
    }
    final buildContextClass = types.widgets.firstWhere(
        (c) => c.name == 'BuildContext',
        orElse: () => throw StateError('BuildContext must be in generation_index.dart to use contextBoundWidgets'));
    for (final method in stateElement.methods) {
      if (!method.isPublic || method.isStatic) continue;
      if (_contextBoundSkip.contains(method.name)) continue;
      // Coerce unsupported returns to void — most State methods return controllers
      // (e.g. `ScaffoldFeatureController` from `showSnackBar`) that Java callers
      // don't need. Skipping them entirely would drop the useful surface.
      final coerceVoid = !types.supportedType(method.returnType);
      if (method.formalParameters.any((p) => p.isRequired && !types.supportedType(p.type))) continue;
      _emitContextBoundStateMethod(method, buildContextClass, coerceVoid: coerceVoid);
    }
  }

  /// Emits all four sides (Java on widget, Java FFM factory, C header field,
  /// Dart FFI adapter) for a single state-class method reached through
  /// `<Widget>.of(context)`.
  void _emitContextBoundStateMethod(MethodElement stateMethod, ClassElement buildContextClass, {bool coerceVoid = false}) {
    final factory = stateMethod.name!;
    final factoryName = '$widgetField${factory.firstUpper()}';
    final ctxParam = paramElement('context', buildContextClass.thisType, ParameterKind.REQUIRED);
    final combinedParams = [ctxParam, ...stateMethod.formalParameters];
    final requiredParams = combinedParams.where((p) => !p.isOptionalOnSurface).toList();
    final jParamsDecl = Params(types, requiredParams, Params.paramDef4JBuilder, paramValue: Params.paramValue4JBuilder, escape: Params.escape4J);
    final jParamsCall = Params(types, combinedParams, Params.paramDef4JBuilder, paramValue: Params.paramValue4JOptional, escape: Params.escape4J);
    final jParams = Params(types, combinedParams, Params.paramDef4J, paramValue: Params.escape4J, escape: Params.escape4J);
    final jParamsFFM = Params(types, combinedParams, Params.paramDef4J, paramValue: types.paramValue4FFM, escape: Params.escape4J);
    final dartParams = Params(types, combinedParams, Params.paramDef4D, paramValue: Params.paramValue4D);
    // When the state method returns something the generator can't marshal, we
    // still expose it — the Java signature becomes void and the Dart adapter
    // ignores the return.
    final ret = coerceVoid ? types.widgetElement!.library.typeProvider.voidType : stateMethod.returnType;

    // 1) Java: public static on widget class.
    ctx.javaFile
        .writeln('  public static ${types.type4J(ret)} $factory(${jParamsDecl.decl}) {');
    if (ret is VoidType) {
      ctx.javaFile.writeln('    factories().$factoryName(${jParamsCall.names});');
    } else {
      final retFFM = types.type4FFMRet(ret);
      ctx.javaFile.writeln('    var id = factories().$factoryName(${jParamsCall.names});'); // java-11 split: int handle (or String for niche String-returns)
      if (retFFM == 'int') {
        writeJavaReturnCheck(ret, 'Failed to call $factory');
      }
      // java-11 split: String-returning factories already yield a Java String (id); skip getString.
      ctx.javaFile.writeln('    return ${retFFM == 'MemorySegment' ? 'id' : types.paramValueFFMtoJ(types, paramElement('id', ret))};');
    }
    ctx.javaFile.writeln('  }');

    // 2) Java FFM factory (FfmWidgetConstructors) + foreign-free interface default (java-11 split).
    final type4ffmRet = types.type4FFMRet(ret);
    final retGen = ret is VoidType ? null : types.getGen(ret.element!);
    final useArena = ret is! VoidType && retGen!.objType().endsWith('ObjSt');
    final isStringRet = type4ffmRet == 'MemorySegment';
    final retIface = isStringRet ? types.type4J(ret) : type4ffmRet;
    final objSt = useArena ? retGen!.objType() : null;
    final invoke = 'WidgetFactories.${widgetClass}St.$factory.invoke(${['fn${useArena ? ', arena' : ''}', jParamsFFM.names.nullIfEmpty].nonNulls.join(', ')})';
    ctx.javaFactories..writeln('  public $retIface $factoryName(${jParams.decl}) {');
    if (isStringRet) {
      ctx.javaFactories
        ..writeln('    var st = WidgetFactories.$widgetField(factories);')
        ..writeln('    var fn = WidgetFactories.${widgetClass}St.$factory(st);')
        ..writeln('    return memToStr($invoke);');
    } else {
      ctx.javaFactories
        ..writeln('    var st = WidgetFactories.$widgetField(factories);')
        ..writeln('    var fn = WidgetFactories.${widgetClass}St.$factory(st);')
        // java-11 split: retain(...) stashes the built struct for read-back, returns the foreign-free id.
        ..writeln('    ${ret is VoidType ? '$invoke' : 'return ${useArena ? 'retain($invoke, $objSt::id)' : invoke}'};');
    }
    ctx.javaFactories.writeln('  }');
    ctx.javaInterface
      ..writeln('  default $retIface $factoryName(${jParams.decl}) {')
      ..writeln('    throw new UnsupportedOperationException("$factoryName has no default (FFM/comm impl required)");')
      ..writeln('  }');

    // 3) C header field.
    ctx.headerFile.writeln('    ${CLang(types).field(factory, types.type4C(ret), params: combinedParams)}');

    // 4) Dart FFI adapter — dispatches through `<Widget>.of(context).method(args)`.
    ctx.dartAssigns
        .writeln('  f.$widgetField.$factory = ffi.Pointer.fromFunction($factoryName${retGen == null || ret.isDartCoreString || retGen.objType().endsWith('ObjSt') ? '' : ', ${exception(ret)}'});');
    final stateArgs = Params(types, stateMethod.formalParameters, Params.paramDef4D, paramValue: Params.paramValue4D).names;
    ctx.dartFns
      ..writeln('${types.type4DRet(ret)} $factoryName(${dartParams.decl}) {')
      ..writeln('  ${retGen == null ? '' : 'final w = '}$widgetClass.of(${Params.paramValue4D(types, ctxParam)}).$factory($stateArgs);');
    if (retGen == null) {
      // void — nothing to return
    } else if (retGen.objType().endsWith('ObjSt')) {
      ctx.dartFns.writeln('  return _create${retGen.objType()}(w);');
    } else {
      ctx.dartFns.writeln('  return ${dartReturnValue(ret)};');
    }
    ctx.dartFns.writeln('}');
  }


  void writeDFactory(String factory, String factoryName, FunctionTypedElement node) {
    var gen = node.returnType is! VoidType ? types.getGen(node.returnType.element!) : null;
    final dartParams = Params(types, node.formalParameters, Params.paramDef4D, paramValue: Params.paramValue4D);
    ctx.dartAssigns
        .writeln('  f.$widgetField.$factory = ffi.Pointer.fromFunction($factoryName${gen == null || node.returnType.isDartCoreString || gen.objType().endsWith('ObjSt') ? '' : ', ${exception(node.returnType)}'});');
    // Native callbacks wired through ffi.Pointer.fromFunction must return a
    // NON-nullable type. A nullable factory result (e.g. a static lerp() that
    // returns T?) is absorbed here rather than surfacing as a nullable return:
    // _create*ObjSt(null) yields an empty struct (id 0) and paramValueDtoC
    // falls back to 0 / nullptr for a null value.
    final ctorClass = dartFactoryCtorClass(node);
    final ctorName = '$ctorClass${valueTypeArguments(node)}${factoryElementName(node).isEmpty ? '' : '.$factory'}';
    ctx.dartFns
      ..writeln('${types.type4DRet(node.returnType)} $factoryName(${dartParams.decl}) {')
      ..writeln('  ${gen == null ? '' : 'final w = '}${_dartCtorCall(ctorName, node)};');
    if (gen == null) {
    }
    else if (gen.objType().endsWith('ObjSt')) {
      ctx.dartFns.writeln('  return _create${gen.objType()}(w);');
    }
    else {
      ctx.dartFns.writeln('  return ${dartReturnValue(node.returnType)};');
    }
    ctx.dartFns .writeln('}');
  }

  /// The Dart expression that invokes [ctorName] with [node]'s params.
  ///
  /// A param that can only be left out ([Params.hasNoDefaultToPass]) cannot
  /// be part of a single argument list, so the call is emitted once with it
  /// and once without, selected on whether the caller set it.
  ///
  /// [paramValue] writes each argument and [unset] the test for "the caller
  /// did not set this param": the FFI pointers by default, the JSON map for
  /// the web decoder.
  String _dartCtorCall(String ctorName, FunctionTypedElement node,
      {String Function(Types, FormalParameterElement) paramValue = Params.paramValue4D,
      String Function(FormalParameterElement) unset = _unsetPointer}) {
    final omittable = omittableParams(types, node, paramValue: paramValue);
    if (Params.omittableCount(types, node, paramValue) > maxOmittable) {
      warn('$ctorName: more than $maxOmittable params that can only be left out; '
          'the factory passes null for them unless the caller sets them all');
    }

    String call(Set<FormalParameterElement> omitted) {
      final params = Params(
          types,
          node.formalParameters.where((p) => !omitted.contains(p)).toList(),
          Params.paramDef4D,
          paramValue: paramValue);
      return '$ctorName(${params.names})';
    }

    String select(int i, Set<FormalParameterElement> omitted) {
      if (i == omittable.length) return call(omitted);
      final p = omittable[i];
      return '${unset(p)}\n'
          '      ? ${select(i + 1, {...omitted, p})}\n'
          '      : ${select(i + 1, omitted)}';
    }

    return select(0, const {});
  }

  static String _unsetPointer(FormalParameterElement p) => '${p.callName} == ffi.nullptr';

  void writeJavaFactory(FunctionTypedElement node, String factoryName, String builderClass, String factory) {
    String builderFactory = factoryName;
    final jParams = Params(types, node.formalParameters, Params.paramDef4J, paramValue: Params.escape4J, escape: Params.escape4J);
    final jParamsDecl = Params(types, node.formalParameters, Params.paramDef4JBuilder, paramValue: Params.paramValue4JBuilder, escape: Params.escape4J);
    final jParamsFFM = Params(types, node.formalParameters, Params.paramDef4J, paramValue: types.paramValue4FFM, escape: Params.escape4J);
    final tpp = _factoryTypeParamPrefix.isEmpty ? '' : '${_factoryTypeParamPrefix} ';
    final retTpp = _typeParamPrefix; // <T> for return-type parameterization (raw class name would be a raw type).
    if (node is ConstructorElement) {
      ctx.javaFile
        ..writeln('  @Builder.Factory')
        ..writeln('  static $tpp$widgetClass$retTpp $factoryName(${jParamsDecl.builderDecl}) {');
    }
    var gen = types.getGen(node.returnType.element!);
    if (gen is WidgetGen) {
      gen.writeJavaInstanceBody(factoryName, jParamsDecl, node);
      ctx.javaFile.write(gen.ctx.javaFile);
    } else {
      writeJavaInstanceBody(factoryName, jParamsDecl, node);
    }
    ctx.javaFile
        .writeln('  }');
    if (node is ConstructorElement) {
      ctx.javaFile
        ..writeln('  public static $tpp$builderClass$retTpp '
            '${inClassFactoryName(javaGetterNames(), factory, takesArguments: jParamsDecl.required.isNotEmpty)}'
            '(${jParamsDecl.required}) {')
        ..writeln('    return $builderClass.$builderFactory(${jParams.requiredNames});')
        ..writeln('  }');
    }
    writeJavaFactoryMethod(factoryName, jParams, factory, jParamsFFM, node);
    if (node is ConstructorElement) {
      ctx.javaStatics
        ..writeln('  public static $tpp$builderClass$retTpp $widgetClass${factoryElementName(node).isEmpty ? '' : '_$factory'}(${jParamsDecl.required}) {')
        ..writeln('    return $builderClass.$builderFactory(${jParams.requiredNames});')
        ..writeln('  }');
    }
  }



  /// Emits the check on `id`, the int a factory, static or instance accessor
  /// returned for a result of type [rt], before it is converted. Only a
  /// non-nullable handle may reject 0:
  ///
  ///  * int: every value is an answer, nothing is left to signal a failure;
  ///  * bool, enum: 0 is an answer (false, the first constant). A failed call
  ///    returns `exception` (-1); a null enum returns `nullValue` (-2), sent
  ///    by [dartReturnValue];
  ///  * nullable handle: 0 is Dart's null.
  void writeJavaReturnCheck(DartType rt, String message) {
    final nullable = rt.nullabilitySuffix == NullabilitySuffix.question;
    final failed = 'throw new RuntimeException("$message");';
    if (rt.isDartCoreInt) return;
    if (rt.isDartCoreBool || rt.element is EnumElement) {
      if (nullable && rt.element is EnumElement) {
        ctx.javaFile.writeln('    if (id == -2) return null;');
      }
      ctx.javaFile.writeln('    if (id < 0) $failed');
    } else if (nullable) {
      ctx.javaFile
        ..writeln('    if (id == 0) return null;')
        ..writeln('    if (id < 0) $failed');
    } else {
      ctx.javaFile.writeln('    if (id <= 0) $failed');
    }
  }

  /// The Dart expression that sends `w`, the result of a static or instance
  /// method, to C. A nullable enum sends `nullValue` for null: index 0 is its
  /// first constant, so [writeJavaInstanceBody] could not tell them apart.
  String dartReturnValue(DartType ret) {
    if (ret.element is EnumElement && ret.nullabilitySuffix == NullabilitySuffix.question) {
      return '(w != null) ? w.index : nullValue';
    }
    return Params.paramValueDtoC(types, paramElement('w', ret));
  }

  void writeJavaInstanceBody(String factoryName, Params jParams, FunctionTypedElement node) {
    final retType = types.type4FFMRet(node.returnType);
    if (node.returnType is VoidType) {
      ctx.javaFile.writeln('    factories().$factoryName(${jParams.names});');
    } else {
      ctx.javaFile.writeln('    var id = factories().$factoryName(${jParams.names});'); // java-11 split: int handle
    }
    if (retType == 'int') {
      writeJavaReturnCheck(node.returnType, 'Failed to created widget ${node.returnType}');
    }
    if (node.returnType is! VoidType) {
      // java-11 split: String-returning factories already yield a Java String (id); skip getString.
      ctx.javaFile
        ..writeln('    return ${retType == 'MemorySegment' ? 'id' : types.paramValueFFMtoJ(types, paramElement('id', node.returnType))};');
    }
  }



  /// Names of the instance getters the emitted Java class has, its own and
  /// inherited. None here; the shapes that write field accessors
  /// (ImmutableGen, SubclassGen) answer with the fields they write them for.
  Set<String> javaGetterNames() => const {};

  bool isPrivateConst(FieldElement fld) {
    var initializer = fld.constantInitializer;
    if (initializer is InstanceCreationExpression) {
      var creationExpression = initializer as InstanceCreationExpression;
      return (creationExpression.constructorName.element!.isPrivate ||
          creationExpression.staticType!.element!.isPrivate);
    }
    return false;
  }

  /// The type a const's Java helper returns: the declared one, unless the
  /// initializer builds a class that only `implements` it. Java has no such
  /// relation between the two emitted classes, so the helper returns what its
  /// body builds: `static const Color _kDefaultTextColor =
  /// CupertinoDynamicColor.withBrightness(...)` (CupertinoMenuItem) returns a
  /// CupertinoDynamicColor, which is not a Color in Java.
  DartType constJavaType(FieldElement fld) {
    final declared = fld.type;
    final built = fld.constantInitializer?.staticType;
    if (declared is! InterfaceType || built is! InterfaceType) return declared;
    for (InterfaceType? s = built; s != null; s = s.element.supertype) {
      if (s.element == declared.element) return declared;
    }
    // Only a class that implements the declared one stands in for it: a const
    // initialised with `null` (type Null) keeps its declared type.
    final implementsDeclared = built.element.allSupertypes.any((s) => s.element == declared.element);
    return implementsDeclared ? built : declared;
  }

  void writeConst(FieldElement fld, int constId) {
    final javaType = constJavaType(fld);
    // A constant of a type Java has no class for (WidgetsApp._defaultShortcuts, a
    // Map<ShortcutActivator, Intent>) would name classes that do not exist.
    if (!types.supportsQuietly(javaType)) return;
    String factory = _escape4D(fld.name!);
    var initializer = fld.constantInitializer;
    // Dart `int` is unbounded but Java `int` is 32-bit; large numeric consts
    // (e.g. DateTime._maxMillisecondsSinceEpoch = 8640000000000000) overflow
    // as decimal literals. Java hex literals up to 0xFFFFFFFF do fit in int
    // (with sign wrap), so only skip when the Dart source form is decimal
    // (not hex) AND the value can't fit even with unsigned wrap. Skips only
    // private consts so no public API is dropped.
    if (!fld.isPublic && fld.type.isDartCoreInt) {
      final v = fld.computeConstantValue()?.toIntValue();
      final src = fld.constantInitializer?.toString() ?? '';
      final isHex = src.trimLeft().startsWith('0x') || src.trimLeft().startsWith('0X');
      if (v != null && !isHex && (v > 2147483647 || v < -2147483648)) {
        return;
      }
    }
    // Pre-check: SimpleIdentifier → private class-level field that can't be
    // inlined as a primitive. Skip rather than calling a non-existent Java method.
    if (initializer is SimpleIdentifier) {
      final si = initializer as SimpleIdentifier;
      var el = si.element;
      VariableElement? fieldEl;
      if (el is FieldElement) { fieldEl = el; }
      else if (el is GetterElement && el.variable is FieldElement) {
        fieldEl = el.variable as FieldElement;
      }
      if (fieldEl != null && fieldEl.isConst && fieldEl.isPrivate) {
        var val = fieldEl.computeConstantValue();
        bool canInline = val?.toIntValue() != null || val?.toDoubleValue() != null ||
            val?.toStringValue() != null || val?.getField('value')?.toIntValue() != null;
        if (!canInline) return;
      }
    }

    // For non-private InstanceCreationExpression and scalar else-branch: pre-evaluate
    // body before writing the method header to avoid empty methods on unresolvable values.
    if (initializer is InstanceCreationExpression && !isPrivateConst(fld)) {
      var body = dartExptrToJava(initializer as Expression);
      if (body.contains(_unresolvable)) return;
      ctx.javaFile.writeln('  ${fld.isPublic ? 'public' : 'private'} static $javaType $factory() {');
      ctx.javaFile.writeln('    return $body;');
      ctx.javaFile.writeln('  }');
      return;
    }
    if (initializer != null && initializer is! InstanceCreationExpression && initializer is! ListLiteral) {
      var body = dartExptrToJava(initializer);
      if (body.contains(_unresolvable)) return;
      ctx.javaFile.writeln('  ${fld.isPublic ? 'public' : 'private'} static $javaType $factory() {');
      ctx.javaFile.writeln('    return $body;');
      ctx.javaFile.writeln('  }');
      return;
    }

    ctx.javaFile
        .writeln('  ${fld.isPublic ? 'public' : 'private'} static $javaType $factory() {');
    if (initializer is InstanceCreationExpression) {
      // isPrivateConst must be true here (non-private was handled above)
      String factoryName = '$widgetField${fld.name!.firstUpper()}';
      _ensureStructOpened();
      ctx.headerFile.writeln('    ${CLang(types).field(factory, types.getGen(fld.type.element!).objType())}');
      ctx.dartAssigns
          .writeln('  f.$widgetField.$factory = _addWidget($widgetClass.${fld.name});');
      ctx.javaFile
        ..writeln('    int id = factories().$factoryName();')
        ..writeln('    if (id <= 0) throw new RuntimeException("Failed to create const $factory");')
        ..writeln('    return ${types.paramValueFFMtoJ(types, paramElement('id', fld.type))};');
      writeJavaConstMethod(factoryName, factory, fld);
      writeConstSerializerAndDecoder(fld, factoryName);
    }
    else if (initializer is ListLiteral) {
      ctx.javaFile
        .writeln('    return List.of(${(initializer as ListLiteral).elements.map((e) => '$e()').join(', ')});');
    }
    ctx.javaFile
      .writeln('  }');
  }

  /// Strategy for the per-widget "members" block (fields, struct headers,
  /// override scaffolding). Default: emit nothing. Overridden by
  /// [ImmutableGen] (→ [ImmutableMemberEmitter]) and [SubclassGen]
  /// (→ [SubclassMemberEmitter]). See emit/member_emitter.dart.
  MemberEmitter get memberEmitter => const NoneMemberEmitter();

  void writeMembers() => memberEmitter.emit(this);

  static const String _unresolvable = '\x00UNRESOLVABLE\x00';

  String dartExptrToJava(Expression e) {
    if (e is InstanceCreationExpression) {
      var nodeList = e.argumentList.arguments;
      // The emitted static factory takes positionally only the leading run of
      // required params, in declaration order (Params.positionalNames). A
      // required param declared after an optional one is a builder setter,
      // like every other named arg.
      final ctor = e.constructorName.element;
      final positional =
          ctor == null ? const <String>[] : Params.positionalNames(types, ctor.formalParameters);
      int slot(dynamic a) => positional.indexOf(a.correspondingParameter?.name ?? '');
      // A positional argument the factory has no slot for (its param is
      // unsupported or has a private default) cannot be written as a setter
      // either: leaving it out would build a different value from the Dart
      // constant, so the constant is not emitted.
      if (nodeList.any((a) => a is! NamedArgument && slot(a) < 0)) return _unresolvable;
      final leading = nodeList.where((a) => slot(a) >= 0).toList()
        ..sort((a, b) => slot(a).compareTo(slot(b)));
      var requiredArgs = leading
          .map((a) => dartExptrToJava(a.argumentExpression.unParenthesized))
          .join(', ');
      var otherArgs = nodeList
          .whereType<NamedArgument>()
          .where((a) => slot(a) < 0)
          .map((a) => '.${a.name.lexeme}(${dartExptrToJava(a.argumentExpression)})')
          .join('');

      // var clazz = dartClass != e.constructorName.type.element ? '.${e.constructorName.toString().firstLower()}' : '';
      // var clazz = '.${e.constructorName.toString().firstLower()}';
      var constructorName = e.constructorName.toString();
      if (e.constructorName.name == null) {
        constructorName += '.${e.constructorName.toString().firstLower()}';
      }
      return '$constructorName($requiredArgs)$otherArgs.build()';
    }
    else if (e is SetOrMapLiteral) {
      return 'Map.ofEntries(${e.elements.whereType<MapLiteralEntry>().map((e) => 'Map.entry(${e.key}, ${dartExptrToJava(e.value)})').join(', ')})';
    }
    else if (e is SimpleIdentifier) {
      var el = e.element;
      TopLevelVariableElement? varEl;
      if (el is TopLevelVariableElement) {
        varEl = el;
      } else if (el is GetterElement && el.variable is TopLevelVariableElement) {
        varEl = el.variable as TopLevelVariableElement;
      }
      if (varEl != null && varEl.isConst && varEl.isPrivate) {
        var val = varEl.computeConstantValue();
        if (val?.toIntValue() != null) return val!.toIntValue().toString();
        if (val?.toDoubleValue() != null) return val!.toDoubleValue().toString();
        if (val?.toStringValue() != null) return '"${val!.toStringValue()}"';
        // Non-primitive private top-level var (e.g. Color in new Flutter API) — skip.
        return _unresolvable;
      }
      // Class-level private const fields (FieldElement): only inline Color via ARGB int.
      // Primitives (int/double/String) are already emitted as private Java methods by
      // writeConst and are correctly called via _fieldName().
      VariableElement? fieldEl;
      if (el is FieldElement) { fieldEl = el; }
      else if (el is GetterElement && el.variable is FieldElement) {
        fieldEl = el.variable as FieldElement;
      }
      if (fieldEl != null && fieldEl.isConst && fieldEl.isPrivate) {
        var val = fieldEl.computeConstantValue();
        var colorArgb = val?.getField('value')?.toIntValue();
        if (colorArgb != null) {
          return 'Color.color(0x${colorArgb.toRadixString(16).toUpperCase().padLeft(8, '0')}).build()';
        }
        // Complex non-Color type (List, BoxShadow, etc.) — unresolvable.
        if (val?.toIntValue() == null && val?.toDoubleValue() == null && val?.toStringValue() == null) {
          return _unresolvable;
        }
      }
      return '$e()';
    }
    else if (e is PrefixedIdentifier) {
      // For statics on classes not in the generated set, try to inline the const value.
      // Handles CupertinoColors.systemRed and similar cross-class references.
      var prefixEl = e.prefix.element;
      if (prefixEl is ClassElement && types.widgets.every((w) => w.name != prefixEl.name)) {
        var accessorEl = e.identifier.element;
        VariableElement? varEl;
        if (accessorEl is GetterElement) {
          varEl = accessorEl.variable;
        } else if (accessorEl is FieldElement) {
          varEl = accessorEl as VariableElement;
        }
        if (varEl != null && varEl.isConst) {
          var val = varEl.computeConstantValue();
          if (val?.toIntValue() != null) return val!.toIntValue().toString();
          if (val?.toDoubleValue() != null) {
            var d = val!.toDoubleValue()!;
            if (d.isInfinite) return d.isNegative ? 'Double.NEGATIVE_INFINITY' : 'Double.POSITIVE_INFINITY';
            if (d.isNaN) return 'Double.NaN';
            return d.toString();
          }
          if (val?.toStringValue() != null) return '"${val!.toStringValue()}"';
          var colorArgb = val?.getField('value')?.toIntValue();
          if (colorArgb != null) {
            return 'Color.color(0x${colorArgb.toRadixString(16).toUpperCase().padLeft(8, '0')}).build()';
          }
          // Value not resolvable (e.g. new-API Color uses r/g/b/a doubles).
          return _unresolvable;
        }
      }
      if (e.staticType != null && !isPrimitive(e.staticType!) && e.staticType!.element is! EnumElement) {
        return '${e.toString()}()';
      }
      return replace(e.toString());
    }
    else if (e is BinaryExpression) {
      return  '${dartExptrToJava(e.leftOperand)} ${e.operator} ${dartExptrToJava(e.rightOperand)}';
    }
    else if (e is DoubleLiteral || e is IntegerLiteral || e is PrefixExpression) {
      return e.toString();
    } else if (e is StringLiteral) {
      return '"${e.stringValue}"';
    }
    return e.toString();
  }

  String toJavaClassUngeneric(InterfaceType interfaceType) => interfaceType.element.name!;
  String toJavaClass(DartType dartType) {
    if (dartType.isDartCoreInt) {
      return 'Integer';
    } else if (dartType.isDartCoreDouble) {
      return 'Double';
    } else if (dartType.isDartCoreBool) {
      return 'Boolean';
    }
    else if (dartType is NeverType) {
      // Dart `Never` (bottom type, used e.g. in PopupMenuDivider extends PopupMenuEntry<Never>)
      // has no Java equivalent — use Object as a safe stand-in.
      return 'Object';
    }
    else if (dartType is TypeParameterType) {
      // Unbound type parameter (e.g. T) — use its name directly so generic class
      // declarations like `class Radio<T> extends StatefulWidget` render correctly.
      return dartType.element.name!;
    }
    else if (dartType is InterfaceType) {
      var s = dartType.element.name!;
      if (dartType.typeArguments.isNotEmpty) {
        s += '<${dartType.typeArguments.map((t) => toJavaClass(t)).join(', ')}>';
      }
      return s;
    }
    var s = dartType.element!.name;
    return s!;
  }

  String replace(String expr) => switch (expr) {
    'double.infinity' => 'Double.POSITIVE_INFINITY',
    _ => expr
  };
}

String exception(DartType returnType) {
  if (returnType.isDartCoreDouble) {
    return 'exceptionDouble';
  }
  return 'exception';
}
