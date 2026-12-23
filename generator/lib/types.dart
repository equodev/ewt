import 'package:analyzer/dart/element/element.dart';
import 'package:analyzer/dart/element/type.dart';
import 'package:_fe_analyzer_shared/src/type_inference/nullability_suffix.dart';
import 'package:analyzer/src/dart/element/element.dart';
import 'package:analyzer/src/dart/element/type.dart';
import 'package:analyzer/src/generated/utilities_dart.dart';
import 'package:analyzer/src/utilities/extensions/string.dart';
import 'package:collection/collection.dart';

import 'gen.dart';
import 'type_mapping.dart';

class Types {
  Set<DartType> unsupportedTypes = {};
  Set<DartType> requiredTypes = {};
  Set<CallbackTypeDef> typeDefs = {};
  /// PointerEvent subtypes a web-wired callback receives; each gets an EwtWebPointerEvents factory.
  Set<String> webPointerEvents = {};
  Iterable<ClassElement> widgets;
  ClassElement? widgetElement;
  late List<TypeHandler> handlers;

  Types(Iterable<ClassElement> widgets) :
        widgetElement = widgets.first,
        widgets = widgets.skip(1),
        handlers = [MapHandler(), FutureHandler(), FutureOrHandler(), IterableHandler(), WidgetStatePropertyHandler(), FunctionHandler()];

  /// Maps a Dart element to its generator. Single dispatch site: no
  /// downstream code branches on class name; every emitter uses
  /// polymorphism through the returned generator.
  ///
  /// Grouped by *behavior*, not by widget identity — the class hierarchy
  /// in `emit/shape/*` captures divergent emission shapes (abstract
  /// factory host, indexed builder expansion, imperative controller,
  /// color swatch, tracked sub-widget, user-subclassable state). Adding a
  /// new Flutter widget that fits an existing shape is just one line
  /// here; a new shape is a new class + one line here.
  AGen getGen(Element dartClass) {
    if (dartClass is ClassElement) {
      switch (dartClass.name) {
        // User-subclassable EWT bases.
        case 'SubState': return SubStateGen(this, dartClass);
        case 'SubAnimatedState': return SubAnimatedStateGen(this, dartClass);
        case 'SubStatefulWidget':
        case 'SubStatelessWidget':
          return TrackedSubWidgetGen(this, dartClass);
        // Imperative controller — the config lives on the class.
        case 'AnimationController':
          return ImperativeControllerGen.forAnimationController(this, dartClass);
        // Color swatch (shade-field pre-resolution + custom web decoder).
        case 'MaterialColor':
          return ColorSwatchGen(this, dartClass);
        // Indexed builder expansion (.builder with itemBuilder+itemCount).
        case 'ListView':
          return BuilderExpansionGen(this, dartClass);
        // DragTarget: eager-expands builder with empty lists for static child.
        case 'DragTarget':
          return DragTargetGen(this, dartClass);
        // Abstract classes exposing factory ctors as static Java factories.
        case 'ImageFilter':
        case 'ColorFilter':
          return AbstractFactoryHostGen(this, dartClass);
      }
      if ((dartClass.metadata.hasImmutable || dartClass.allSupertypes.any((s) => s.element.metadata.hasImmutable)) && !dartClass.isAbstract) {
        return ImmutableGen(this, dartClass);
      }
      return WidgetGen(this, dartClass);
    }
    else if (dartClass is EnumElement) {
      return EnumGen(this, dartClass);
    }
    else if (dartClass is TypeParameterElement) {
      return getGen(dartClass.bound!.element!);
    }
    throw UnsupportedError('No AGen for $dartClass');
  }

  void addTypeDef(CallbackTypeDef t) {
    equals(CallbackTypeDef d) =>
        d == t ||
            (d.name == t.name && ListEquality().equals(d.typeArguments, t.typeArguments)) ||
            // Two entries with the same element name and same type-argument *names* (e.g. both T→T) are
            // structurally identical even if the TypeParameterElement instances differ across generic widgets.
            (d.name == t.name &&
                d.typeArguments.length == t.typeArguments.length &&
                _listsEqualByName(d.typeArguments, t.typeArguments));
    if (!typeDefs.any(equals)) {
      typeDefs.add(t);
    }
  }

  static bool _listsEqualByName(List<DartType> a, List<DartType> b) {
    for (var i = 0; i < a.length; i++) {
      if (a[i].getDisplayString(withNullability: true) != b[i].getDisplayString(withNullability: true)) return false;
    }
    return true;
  }

  void addRequiredType(DartType requiredType) {
    if (requiredType.isDartCoreObject || requiredType.isDartCoreList || requiredType.isDartCoreMap || isPrimitive(requiredType)) {
      return;
    }
    // Types owned by a value handler (Iterable<T>, FutureOr<T>,
    // WidgetStateProperty<T>) are aliases onto their inner type — they never
    // need their own emitted Java class. Emitting one is worse than useless:
    // e.g. `dev.equo.ewt.Iterable` would shadow `java.lang.Iterable` for every
    // file in the package and break every Immutables-generated builder that
    // takes an `Iterable<? extends T>`.
    if (getHandler(requiredType) != null) {
      return;
    }
    // Private Flutter types (name starts with `_`) can't be referenced from
    // our emitted Dart in `factories_gen.dart` — Dart's library-private
    // identifier rule kicks in and every reference fails to resolve. Concrete
    // ones (e.g. `_DropdownMenuItemContainer`) blocked `DropdownMenuItem`
    // until this skip landed; abstract ones (`_ActionButton`) used to slip
    // through because they had no factory to emit, but this makes the policy
    // uniform. `WidgetGen.writeHeaders` walks past the private link so the
    // Java `extends` clause targets the first public ancestor.
    final elementName = requiredType.element?.name;
    if (elementName != null && elementName.startsWith('_')) {
      return;
    }
    // if (processed.contains(requiredType.element)) {
    //   return;
    // }
    // if (requiredType.element is EnumElement) {
    //   requiredTypes.add(requiredType);
    // }
    // else if (requiredType.element is ClassElement) {
    requiredTypes.add(requiredType);
    // }
  }

  /// [supportedType] for a reader that asks after the generation run (the
  /// variants emitter): the same answer, but nothing it visits is recorded,
  /// so asking adds no `warn:` line and queues no type.
  bool supportsQuietly(DartType t) {
    final unsupported = unsupportedTypes;
    final required = requiredTypes;
    unsupportedTypes = {};
    requiredTypes = {};
    try {
      return supportedType(t);
    } finally {
      unsupportedTypes = unsupported;
      requiredTypes = required;
    }
  }

  bool supportedType(DartType t) {
    if (t.isDartCoreEnum || t is VoidType || isPrimitive(t)) {
      return true;
    }
    if (t.element is EnumElement) {
      return true;
    }
    // Treat `dynamic` as `Object` (→ NativeObj) so callback params typed
    // `List<dynamic>` (e.g. DragTarget.builder's rejectedData) are marshalable.
    if (t is DynamicType || t.isDartCoreObject) {
      return true;
    }
    if (t.isDartCoreList && supportedType((t as InterfaceType).typeArguments[0])) {
      // Numeric primitive lists (List<double>, List<int>) have no length prefix
      // on the Dart side to unmarshal them back into a Dart List — so the
      // enclosing factory won't compile. Mark unsupported to skip such factories
      // (e.g. `ColorFilter.matrix(Float64List)`) while keeping the sibling
      // factories (`.mode`, `.linearToSrgbGamma`, …) generatable.
      final at = (t).typeArguments[0];
      if (at.isDartCoreDouble || at.isDartCoreInt) {
        unsupportedTypes.add(t);
        return false;
      }
      return true;
    }
    // if (t is FunctionType) {
    //   return (t.parameters.isEmpty || t.parameters.every((p) => supportedType(p.type))) && (t.returnType is VoidType || supportedType(t.returnType));
    // }
    if (/*['InlineSpan', 'ThemeData', 'Color', 'ColorScheme'].contains(t.getDisplayString(withNullability: false))
        ||*/ isWidget(t.element) || widgets.contains(t.element) || widgets.any((w) => isSubtype(w, t.element))) {
      return true;
    }
    if (t is TypeParameterType) {
      return supportedType(t.bound);
    }
    if (getHandler(t) != null) {
      return true;
    }
    if (t.isDartAsyncFuture) {
      return true;
    }
    unsupportedTypes.add(t);
    return false;
  }

  bool isWidget(Element? element) {
    if (element == widgetElement) {
      return true;
    }
    if (element is InterfaceElement) {
      return element.allSupertypes.contains(widgetElement?.thisType);
    }
    return false;
  }

  bool isSubtype(ClassElement subType, Element? superType) {
    if (subType == superType) {
      return true;
    }
    if (superType is InterfaceElement) {
      return subType.allSupertypes.map((s) => s.element).contains(superType);
    }
    return false;
  }

  TypeHandler? getHandler(DartType t) {
    for (var handler in handlers) {
      handler.types = this;
      if (handler.matches(t)) {
        return handler;
      }
    }
    return null;
    // throw 'Wrong type $t not supported by any handler';
  }

  String type4FFMRet(DartType namedType) {
    if (namedType is VoidType) {
      return 'void';
    }
    if (namedType.isDartCoreBool) {
      return 'int';
    }
    if (namedType.isDartCoreString) {
      return 'MemorySegment';
    }
    if (isPrimitive(namedType)) {
      return type4J(namedType);
    }
    getGen(namedType.element!);
    // java-11 split: the widget/value-object handle is a foreign-free `int id` in BOTH modes.
    // ObjSt structs stay inside the FFM impl (WidgetConstructors), never on the core surface.
    return 'int';
  }

  /// Java surface of a Dart type. Thin shim over [TypeMapping.resolve]; kept
  /// as a member for call-site continuity — every emitter still writes
  /// `types.type4J(t)`.
  String type4J(DartType namedType) => TypeMapping(this).resolve(namedType).java;

  /// C surface of a Dart type. Shim over [TypeMapping.resolve].
  String type4C(DartType namedType) => TypeMapping(this).resolve(namedType).c;

  String type4DRet(DartType namedType) {
    if (namedType is VoidType) {
      return 'void';
    }
    if (isPrimitive(namedType)) {
      var type4d = type4D(namedType);
      return namedType.isDartCoreString ? type4d : type4d.substring(4).toLowerCase();
    }
    var gen = getGen(namedType.element!);
    return gen.objType() == 'DartObj' ? 'int' : gen.objType();
  }

  /// FFI-Dart surface of a Dart type. Shim over [TypeMapping.resolve].
  String type4D(DartType namedType) => TypeMapping(this).resolve(namedType).dart;

  String paramValue4FFM(Types types, FormalParameterElement param) {
    final value = _paramValue4FFM(types, param);
    // null (unset) and an empty Optional (explicit null) each get their own
    // pointer; only a present value is marshaled.
    return Params.defaultWhenUnset(param)
        ? 'orUnset(${Params.escape4J(types, param)}, () -> $value)'
        : value;
  }

  String _paramValue4FFM(Types types, FormalParameterElement param) {
    final t = param.type;
    var value = Params.escape4J(types, param);
    final h = getHandler(t);
    if (h != null) {
      return h.value4FFM(param);
    }
    if (t is InterfaceType) {
      // else {
      //   value = '_widgetsMap[$value]! as $t';
      // }
    }
    // C has no bool, so the bridge marshals one as int. Optionals reach the
    // ptrBool branch below, but a required bool is passed by value and has to
    // be widened here (Checkbox.value, Switch.value).
    if (!param.isOptional && t.isDartCoreBool) {
      return '($value ? 1 : 0)';
    }
    if (param.isOptional) {
      if (t.isDartCoreString) {
        value = 'ptrStr($value)';
      }
      else if (t.isDartCoreBool) {
        value = 'ptrBool($value)';
      }
      // else if (t.isDartCoreInt) {
      //   value = 'ptr($value)';
      // }
      // else if (t.isDartCoreDouble) {
      //   value = 'ptr($value)';
      // }
      else if (t.isDartCoreList) {
        final arrayType = (t as InterfaceType).typeArguments[0];
        if (arrayType.isDartCoreString) {
          value = 'ptrStrList($value)';
        } else {
          // Primitive-double / primitive-int lists are filtered out upstream
          // (see supportedType), so `ptrList` here always sees NativeObj Ts.
          value = 'ptrList($value)';
        }
      }
      else if (t.element is EnumElement) {
        value = 'ptrEnum($value)';
      }
      // else if (t is FunctionType) {
      //   // final cbRet = (namedType.returnType is VoidType) ? 'Void' : type4C(namedType.returnType);
      //   if (t.alias != null) {
      //     String functional;
      //     if (t.returnType is VoidType) {
      //       // if (t.parameters.isEmpty) {
      //       //   return '${t.alias!.element.name}.allocate(ptrRun($value)';
      //       // }
      //       functional = t.parameters.isEmpty ? 'run' : 'accept';
      //       // return 'ptrConsumer($value)';
      //     } else {
      //       functional = t.parameters.isEmpty ? 'get' : 'apply';
      //       // return 'ptrSupplier($value)';
      //     }
      //     final parameters = t.parameters;
      //     final names = parameters.map((p) => Params.escape4J(types, p)).join(', ');
      //     final values = parameters.map((p) => paramValueFFMtoJ(types, p)).join(', ');
      //     // final decl = filtered.map((p) => '${paramDef(generation, p, wrap: p.isOptional)} ${escape(p)}').join(', ');
      //     var lambda = '$value.get().$functional($values)';
      //     if (t.returnType is! VoidType) {
      //       lambda = paramValue4FFM(types, paramElement(lambda, t.returnType));
      //     }
      //     final allocateCB = '${t.alias!.element.name}FFI.allocate(($names) -> $lambda, arena)';
      //     value = '$value.isPresent() ? $allocateCB : MemorySegment.NULL';
      //     return value;
      //     // return '$value.isPresent() ? ${t.alias!.element.name}.allocate(() -> $value.get()) : MemorySegment.NULL';
      //   }
      //   return 'ptrFn($value)';
      // }
      else if (!isPrimitive(t)) {
        value = 'ptrObj($value)';
      }
      else {
        value = 'ptr($value)';
      }
    } else {
      if (t.isDartCoreString) {
        // A callback's String? return (FormFieldValidator answers "valid" with
        // null): allocateFrom(null) throws inside the upcall, which ends the JVM.
        value = t.nullabilitySuffix == NullabilitySuffix.question
            ? '$value == null ? MemorySegment.NULL : arena.allocateFrom($value)'
            : 'arena.allocateFrom($value)';
      }
      else if (t.isDartCoreList) {
        final arrayType = (t as InterfaceType).typeArguments[0];
        if (arrayType.isDartCoreString) {
          value = 'ptrStrList($value)';
        } else {
          // Primitive-double / primitive-int lists are filtered out upstream
          // (see supportedType), so `ptrList` here always sees NativeObj Ts.
          value = 'ptrList($value)';
        }
      }
      else if (t.element is EnumElement) {
        value = '$value.ordinal()';
      }
      // else if (t.isDartCoreMap) {
      //   value = 'ptrMap($value)';
      // }
      // else if (t is FunctionType) {
      //   // final cbRet = (namedType.returnType is VoidType) ? 'Void' : type4C(namedType.returnType);
      //   return 'ptrFn($value)';
      // }
      else if (!isPrimitive(t)) {
        if (t.nullabilitySuffix == NullabilitySuffix.question) {
          // Id 0 is null on the Dart side; `: null` unboxed into the upcall's int and threw,
          // which ends the JVM (ListView.builder's itemBuilder returning null at the end).
          value = '$value != null ? $value.build().getId() : 0';
        } else {
          value = '$value.build().getId()';
        }
      }
    }
    return value;
  }

  /// Converts an incoming FFM value to its Java form.
  ///
  /// [fromCallback] marks the upcall path, where a nullable bool is declared as
  /// `int*` in the typedef and so arrives as a pointer. Struct field getters
  /// read the same bool back as a plain int, hence the distinction.
  String paramValueFFMtoJ(Types types, FormalParameterElement param, {bool fromCallback = false}) {
    // Value handlers that mirror an inner type on the Java surface
    // (WidgetStatePropertyHandler) need this Java-side coercion to see the
    // inner type — otherwise the field-accessor emitter constructs the outer
    // wrapper class (`new WidgetStateProperty(...) {}`) and tries to return
    // it as the unwrapped Java type, which won't type-check.
    final h = getHandler(param.type);
    if (h != null) {
      final unwrapped = h.unwrapParam(param);
      if (unwrapped != null) return paramValueFFMtoJ(types, unwrapped, fromCallback: fromCallback);
    }
    var t = param.type;
    // Field getters typed as a type parameter `T` come back as an int id from
    // the struct. We can't marshall arbitrary values so — with `_sanitizeTypeParam`
    // constraining `T extends NativeObj` — the only viable value is a NativeObj
    // wrapper cast to T so Java's return-type check is satisfied.
    // Same path applies to `Object` / `Object?` (opaque widened to NativeObj by
    // TypeMapping.resolve).
    String? tpCast;
    if (t is TypeParameterType) {
      tpCast = '(NativeObj) ';
      t = t.bound;
    } else if (t.isDartCoreObject) {
      tpCast = '(NativeObj) ';
    }
    var value = Params.escape4J(types, param);
    if (tpCast != null) {
      // On the callback upcall path, TypeParameterType / Object params may
      // arrive as either:
      //   - DartObj (int) when non-nullable: wrap=false in paramDef4C → Java int param
      //   - DartObj* (MemorySegment) when nullable/optional: wrap=true → Java MemorySegment param
      // `_dartTypeStr` always widens TypeParameterType to nullable T?, so in practice
      // callback TypeParameterType params are DartObj* (MemorySegment). We detect this
      // by checking param.isOptional (nullable T / Object? → optional positional → isOptional=true).
      //
      // Type preservation: the raw id alone can't reconstruct the concrete
      // Java wrapper the caller expects (`(DateTime) v` fails on a bare
      // `NativeObj.Base`). Query `widgetTypeOf(id)` — resolved on the Dart
      // side from `_widgetsMap[id]?.runtimeType.toString()` — and dispatch
      // through the class registry populated by each generator-emitted
      // NativeObj class's static block. See `NativeObj.byIdAndType`.
      if (fromCallback && (param.isOptional ||
          t.nullabilitySuffix == NullabilitySuffix.question)) {
        // `value` is MemorySegment (DartObj* pointer); dereference as C_INT to get the id.
        // Guard against null pointer: Dart passes MemorySegment.NULL (address 0) when
        // the underlying value is `null` on the Dart side. This happens in two real
        // paths today:
        //   * TickerFuture completes — its value is `void`, marshaled as null.
        //     Every AnimationController.forward/reverse/animateTo/… `.then(consumer)`
        //     lands here after issue #60 flipped these to return Future<Object?>.
        //   * Future<T?> resolves to null (e.g. showDatePicker when the user
        //     cancels). Was latently broken before but reachable only from user
        //     code that observed the cancel path.
        // Reading through a null MemorySegment crashes the JVM with SIGSEGV in
        // `Unsafe.getIntUnaligned` — see hs_err_pid trace in issue #61.
        return '$value.address() == 0 ? null : NativeObj.byIdAndType('
            '$value.reinterpret(StarterBridge.C_INT.byteSize()).get(StarterBridge.C_INT, 0), '
            'dev.equo.ewt.EWT.widgetTypeOf($value.reinterpret(StarterBridge.C_INT.byteSize()).get(StarterBridge.C_INT, 0)))';
      }
      // Non-callback (or non-nullable) path: raw int id in hand. Look up
      // the concrete class via the registry the same way.
      return 'NativeObj.byIdAndType($value, dev.equo.ewt.EWT.widgetTypeOf($value))';
    }
    if (t.isDartCoreBool) {
      return fromCallback && t.nullabilitySuffix == NullabilitySuffix.question
          ? 'memToBool($value)'
          : 'intToBool($value)';
    }
    else if (t.isDartCoreString) {
      // A null `String?` crosses as a NULL `char*`; reading through it would
      // take the JVM down, so the helper maps NULL to null.
      return 'memToStr($value)';
    }
    else if (t.element is EnumElement) {
      // Nullable enum callback args cross as `int*` (see `int*` for `bool?` above).
      // The FFI stub hands us a `MemorySegment` — dereference through `memToEnum`
      // instead of indexing `values()[MemorySegment]`, which won't type-check.
      if (fromCallback && t.nullabilitySuffix == NullabilitySuffix.question) {
        return 'memToEnum($value, ${t.element!.name}.values())';
      }
      value = '${t.element!.name}.values()[$value]';
    }
    else if (fromCallback && t is FunctionType) {
      // A callback arg that is itself a callback (StateSetter = void
      // Function(VoidCallback) in StatefulBuilder.builder). The FFI stub
      // hands us the inner callback as a MemorySegment (native fn pointer);
      // wrap it as a Java lambda that downcalls the C address.
      if (t.returnType is VoidType && t.formalParameters.isEmpty) {
        // void () — simplest Runnable shape.
        return 'memToVoidCallback($value)';
      }
      final ps = t.formalParameters;
      if (t.returnType is VoidType &&
          ps.length == 1 &&
          ps[0].type is FunctionType) {
        final inner = ps[0].type as FunctionType;
        if (inner.returnType is VoidType && inner.formalParameters.isEmpty) {
          // void (VoidCallback) — StateSetter shape.
          return 'memToStateSetter($value)';
        }
      }
      // Fall through to the default `value` — will fail to compile and
      // surface any other nested-callback shape not yet handled.
    }
    else if (t.isDartCoreList) {
      final arrayType = (t as InterfaceType).typeArguments[0];
      if (arrayType.isDartCoreString) {
        return 'memToStrList($value)';
      } else if (types.isWidget(arrayType.element)) {
        // On the callback upcall path, Flutter hands back an ArrayC struct
        // (see WidgetConstructorsBase.memToWidgetList) holding the ids of the
        // widgets. Unmarshal each id back into a Widget wrapper.
        return 'memToWidgetList($value)';
      } else if (arrayType is TypeParameterType || arrayType is DynamicType ||
          arrayType.isDartCoreObject) {
        // `List<T>`, `List<dynamic>`, `List<Object>` — treat as an ArrayC of
        // ids and coerce to the target type (unchecked). Used by e.g.
        // DragTarget.builder's candidateData / rejectedData.
        final targetJava = types.type4J(t);
        return '(($targetJava) (List) memToWidgetList($value))';
      } else {
        // value = 'ptrList($value)';
      }
    }
    else if (!isPrimitive(t) && t.element is! EnumElement && t is! FunctionType && !t.isDartCoreList) {
      if (hasSubClassInJava(t)) {
        return 'SubclassedInJava.getSubNatObj($value)';
      } else {
        if (isInterface(t.element)) {
          return 'new ${t.element!.name}() { public int getId() { return $value; } }';
        } else {
          var isAbstract = t.element is ClassElement &&
              (t.element as ClassElement).isAbstract;
          return 'new ${t.element!.name}($value)${isAbstract ? ' {}' : ''}';
        }
      }
    }
    return value;
  }

  bool hasSubClassInJava(DartType t) {
    return widgets.any((w) => w.name == "Sub${t.element?.name}");
  }

}

bool isPrimitive(DartType t) => t.isDartCoreString || t.isDartCoreBool || t.isDartCoreDouble || t.isDartCoreInt;

bool isInterface(Element? dartClass) {
  if (dartClass == null || dartClass is MixinElement) {
    return true;
  }
  if (dartClass is EnumElement)
    return false;
  if (dartClass is TypeParameterElement)
    return isInterface(dartClass.bound?.element);
  if (dartClass is ClassElement) {
    if (isPrimitive(dartClass.thisType))
      return false;
    if (dartClass.thisType.isDartCoreObject)
      return true;
    return (dartClass.isInterface || dartClass.isMixinClass ||
            (dartClass.isAbstract &&
                (dartClass.interfaces.any((i) => i.element is ClassElement) ||
                    (dartClass.methods.every((m) => m.isAbstract) &&
                        dartClass.fields.where((f) => !_isMutableStatic(f)).every((f) => f.getter!.isAbstract)
                        && dartClass.allSupertypes.every((s) => isInterface(s.element))))
                ));
  }
  return false;
}

/// A static variable that is neither final nor const is a global hook (e.g.
/// `Listenable.onError` in package:listen), not part of the type's surface, so
/// it doesn't stop an otherwise abstract class from being a Java interface.
bool _isMutableStatic(FieldElement f) => f.isStatic && !f.isFinal && !f.isConst;

/// A callback typedef the generator emits: a Flutter typedef instantiated with
/// its type arguments, or one synthesized for an inline function type and
/// named after its signature.
class CallbackTypeDef {
  final String name;
  final DartType aliasedType;
  final List<DartType> typeArguments;
  final List<TypeParameterElement> typeParameters;
  final bool isFlutterAlias;

  CallbackTypeDef.ofAlias(InstantiatedTypeAliasElement alias)
      : name = alias.element.name!,
        aliasedType = alias.element.aliasedType,
        typeArguments = alias.typeArguments,
        typeParameters = alias.element.typeParameters,
        // A typedef that renames another one (`typedef A = VoidCallback;`) is
        // emitted as the function type it stands for, not under its own name.
        isFlutterAlias = alias.element.aliasedType is FunctionType &&
            alias.element.aliasedType.alias == null;

  CallbackTypeDef.synthetic(this.name, FunctionType this.aliasedType)
      : typeArguments = const [],
        typeParameters = const [],
        isFlutterAlias = false;
}

mixin TypeHandler {
  late Types types;
  bool matches(DartType t);
  String type4C(DartType t);
  String type4D(DartType t);
  String type4J(DartType t);
  String value4D(FormalParameterElement param);
  String value4FFM(FormalParameterElement param);

  /// Web-decoder (`JsonToDart`) expression, or null to fall back to the
  /// strategy's callback-shape defaults. Value-carrying handlers
  /// (`WidgetStatePropertyHandler`) override this to decode the inner value
  /// and wrap it; callback handlers (`FunctionHandler`) leave it null so the
  /// strategy's `_isZeroArgCallback` / `_valueCallbackJavaType` dispatch keeps
  /// producing the inert / wired closure shapes it always has.
  String? value4Json(FormalParameterElement param) => null;

  /// For handlers that mirror an inner type on the Java surface (aliases
  /// like `WidgetStateProperty<T>` → `T`), return a synthetic parameter of
  /// the inner type so upstream helpers that walk the Dart type — most
  /// notably `Params.paramDef4JBuilder`, which extracts `type.element.name`
  /// to build the `<Name>I` builder-interface — see the underlying type
  /// rather than the wrapper. Callback handlers leave it null.
  FormalParameterElement? unwrapParam(FormalParameterElement param) => null;
}

class MapHandler with TypeHandler {
  /// The value type is checked last, so a map whose key already disqualifies
  /// it records nothing new in `unsupportedTypes`. Without the value check a
  /// `Map<int, X>` with an unsupported `X` passed as supported and the build
  /// failed later on the missing `X.java` (Table.columnWidths).
  @override
  bool matches(DartType t) => t.isDartCoreMap && (t as ParameterizedType).typeArguments[0].isDartCoreInt
      && types.supportedType(t.typeArguments[1]);
  @override
  String type4C(DartType t) => 'MapC';
  @override
  String type4D(DartType t) => 'MapC';
  @override
  String type4J(DartType t) => 'Map<Integer, ${(t as ParameterizedType).typeArguments[1]}>';
  @override
  String value4D(FormalParameterElement param) => '${param.callName}.toMap()';
  @override
  String value4FFM(FormalParameterElement param) => 'ptrMap(${Params.escape4J(types, param)})';
}

/// `Future<T>` — an in-flight async result. Preserves `T` on the Java surface
/// (`Future<T>` on the Java side, not raw `Future`) so callers can invoke the
/// typed `then(Consumer<T>)` default on `Future.java` without an unchecked
/// cast at the return site.
///
/// The C / FFI-Dart surfaces stay as the opaque `Future` element type (crosses
/// as a `DartObj` widget-id), same as if this handler weren't installed — the
/// only thing this handler adds is the `<T>` type parameter in the Java
/// signature. Actual `.then` wiring is done by the `futureThen` top-level
/// function in `future_helpers.dart` + the hand-written `Future.java` default
/// method.
///
/// Only matches when `T` is supported by the generator; otherwise falls
/// through to the plain `InterfaceType` branch of `TypeMapping` (which emits
/// raw `Future`) so unsupported `Future<X>` types don't break the build.
class FutureHandler with TypeHandler {
  @override
  bool matches(DartType t) {
    if (t is! ParameterizedType) return false;
    if (!t.isDartAsyncFuture) return false;
    if (t.typeArguments.length != 1) return false;
    final inner = t.typeArguments[0];
    if (inner is VoidType) return true;
    if (inner is TypeParameterType) return false;
    return types.supportedType(inner);
  }

  DartType _inner(DartType t) => (t as ParameterizedType).typeArguments[0];

  @override
  String type4J(DartType t) {
    final inner = _inner(t);
    if (inner is VoidType) return 'Future<Void>';
    // Boxed inner for Java generics (List<Double> not List<double>).
    final javaInner = types.type4J(inner);
    return 'Future<${_boxed(javaInner)}>';
  }

  // C / FFI-Dart surfaces treat the Future as an opaque widget-id — same as
  // any NativeObj-backed interface. The generator's `type_mapping.dart`
  // InterfaceType branch would produce identical strings; we spell them here
  // explicitly so the handler is self-contained.
  @override
  String type4C(DartType t) => 'DartObj';
  @override
  String type4D(DartType t) => 'DartObj';

  @override
  String value4D(FormalParameterElement param) {
    // Mirror `FfiToDart.onObject`'s target-type selection so Dart's strict
    // generic-cast check (introduced in Dart 3) accepts the emitted body.
    // For a callback returning `Future<bool>`, an `as Future` raw cast is
    // rejected — must be `as Future<bool>`. Unbound generic arg falls back
    // to raw so `Future<T>` stays as `Future`.
    final t = param.type as InterfaceType;
    final target = t.typeArguments.isNotEmpty &&
            t.typeArguments.any((p) => p is TypeParameterType)
        ? t.element.name
        : t.toString();
    return '_widgetsMap[${param.callName}]! as $target';
  }
  @override
  String value4FFM(FormalParameterElement param) =>
      param.isOptional ? 'ptrObj(${Params.escape4J(types, param)})'
                       : '${Params.escape4J(types, param)}.getId()';

  String _boxed(String s) => switch (s) {
        'boolean' => 'Boolean',
        'int' => 'Integer',
        'double' => 'Double',
        'float' => 'Float',
        'long' => 'Long',
        'short' => 'Short',
        'byte' => 'Byte',
        'char' => 'Character',
        _ => s,
      };
}

/// `FutureOr<T>` is `dart:async`'s "T or Future<T>" union. From the Java side
/// every call is synchronous — the Java caller can't return a Future — so
/// treating `FutureOr<T>` as plain `T` is safe. This unlocks Flutter callback
/// shapes like `optionsBuilder` on `Autocomplete<T>` (returns `FutureOr<Iterable<T>>`)
/// and `onOpen` on menu widgets (returns `FutureOr<void>`) without any runtime
/// bridge work.
class FutureOrHandler with TypeHandler {
  @override
  bool matches(DartType t) {
    if (t is! ParameterizedType) return false;
    if (t.element?.name != 'FutureOr') return false;
    if (t.typeArguments.length != 1) return false;
    final inner = t.typeArguments[0];
    if (inner is VoidType) return true;
    if (inner is TypeParameterType) return false;
    return types.supportedType(inner);
  }

  DartType _inner(DartType t) => (t as ParameterizedType).typeArguments[0];

  FormalParameterElement _synth(FormalParameterElement param) {
    final inner = _inner(param.type);
    final kind = param.isOptional
        ? ParameterKind.POSITIONAL
        : ParameterKind.REQUIRED;
    return paramElement(param.callName, inner, kind);
  }

  @override
  String type4C(DartType t) => types.type4C(_inner(t));
  @override
  String type4D(DartType t) => types.type4D(_inner(t));
  @override
  String type4J(DartType t) => types.type4J(_inner(t));

  @override
  String value4D(FormalParameterElement param) =>
      const FfiToDart().apply(types, _synth(param));

  @override
  String value4FFM(FormalParameterElement param) =>
      types.paramValue4FFM(types, _synth(param));

  @override
  String? value4Json(FormalParameterElement param) =>
      const JsonToDart().apply(types, _synth(param));

  @override
  FormalParameterElement? unwrapParam(FormalParameterElement param) => _synth(param);
}

/// `Iterable<T>` is `List<T>`'s supertype. Every Flutter constructor that
/// declares one accepts a `List<T>` at runtime — the type annotation is
/// documentation, not enforcement. So we hand the Java caller the same
/// `List<T>` surface we'd emit for a `List<T>` param and let it flow through
/// the standard list marshaling path unchanged.
///
/// Only matches when the inner type is supported *and* not numeric-primitive
/// (`List<double>` / `List<int>` are deferred by the same FFI-protocol gap
/// noted in `gen_structure.md` §4).
class IterableHandler with TypeHandler {
  @override
  bool matches(DartType t) {
    if (t is! ParameterizedType) return false;
    if (t.element?.name != 'Iterable') return false;
    if (t.typeArguments.length != 1) return false;
    final inner = t.typeArguments[0];
    if (inner is TypeParameterType) return false;
    if (inner.isDartCoreDouble || inner.isDartCoreInt) return false;
    return types.supportedType(inner);
  }

  DartType _inner(DartType t) => (t as ParameterizedType).typeArguments[0];

  /// Synthesizes a `List<T>` `DartType` from the analyzer's core-lib type
  /// provider so the returned `FormalParameterElement` can pass through code paths
  /// that inspect `t.isDartCoreList` (paramValueSerialize, paramValue4JBuilder,
  /// FfiToDart.dispatchInterface, DartToC.dispatchInterface, …) as if the
  /// original Flutter param had been typed `List<T>` all along.
  FormalParameterElement _synth(FormalParameterElement param) {
    final inner = _inner(param.type);
    final tp = types.widgetElement!.library.typeProvider;
    final listT = tp.listType(inner);
    final kind = param.isOptional
        ? ParameterKind.POSITIONAL
        : ParameterKind.REQUIRED;
    return paramElement(
      param.callName,
      param.type.nullabilitySuffix == NullabilitySuffix.question
          ? (listT as InterfaceTypeImpl).withNullability(NullabilitySuffix.question)
          : listT,
      kind,
    );
  }

  @override
  String type4C(DartType t) => types.type4C(_synth(paramElement('', t)).type);
  @override
  String type4D(DartType t) => types.type4D(_synth(paramElement('', t)).type);
  @override
  String type4J(DartType t) => types.type4J(_synth(paramElement('', t)).type);

  @override
  String value4D(FormalParameterElement param) =>
      const FfiToDart().apply(types, _synth(param));

  @override
  String value4FFM(FormalParameterElement param) =>
      types.paramValue4FFM(types, _synth(param));

  @override
  String? value4Json(FormalParameterElement param) =>
      const JsonToDart().apply(types, _synth(param));

  @override
  FormalParameterElement? unwrapParam(FormalParameterElement param) => _synth(param);
}

/// `WidgetStateProperty<T>` is Flutter's way of letting a value vary by widget
/// state (hovered, pressed, focused, …). From the Java surface we expose the
/// inner `T` directly — same Java type, same FFM marshaling, same C typedef.
/// The only divergence is on the Dart FFI side: the incoming value is wrapped
/// with `WidgetStatePropertyAll<T>(...)` before it's handed to the Flutter
/// constructor.
///
/// This is a lossy compression of the Flutter API (users can't set different
/// values per state), but covers the overwhelmingly-common case of "one value
/// applied uniformly" — `TextButton.styleFrom(backgroundColor: Colors.blue)`.
/// Per-state support would require crossing `Set<WidgetState>` as a callback
/// argument, which needs new FFI plumbing.
///
/// Only matches when the inner `T` is supported. `WidgetStateProperty<MouseCursor>?`
/// stays unsupported because `MouseCursor` isn't in the widget index, so a
/// Java caller could never populate it anyway.
class WidgetStatePropertyHandler with TypeHandler {
  @override
  bool matches(DartType t) {
    if (t is! ParameterizedType) return false;
    if (t.element?.name != 'WidgetStateProperty') return false;
    if (t.typeArguments.length != 1) return false;
    final inner = t.typeArguments[0];
    if (inner is TypeParameterType) return false;
    return types.supportedType(inner);
  }

  DartType _inner(DartType t) => (t as ParameterizedType).typeArguments[0];

  FormalParameterElement _synth(FormalParameterElement param) {
    final inner = _inner(param.type);
    // Preserve the ORIGINAL param's optionality so the synth flows through
    // FfiToDart / paramValue4FFM as if it were a plain-T param.
    final kind = param.isOptional
        ? ParameterKind.POSITIONAL
        : ParameterKind.REQUIRED;
    return paramElement(param.callName, inner, kind);
  }

  @override
  String type4C(DartType t) => types.type4C(_inner(t));
  @override
  String type4D(DartType t) => types.type4D(_inner(t));
  @override
  String type4J(DartType t) => types.type4J(_inner(t));

  @override
  String value4D(FormalParameterElement param) {
    final innerExpr = const FfiToDart().apply(types, _synth(param));
    // Preserve the outer nullability on the generic argument so
    // `WidgetStateProperty<Color?>?` reads back as `WidgetStatePropertyAll<Color?>`.
    // `matches` already excludes TypeParameterType inners, so the analyzer
    // quirk `_dartTypeStr` guards against doesn't apply here — the plain
    // display string preserves the trailing `?` correctly.
    final innerDisplay = _inner(param.type).getDisplayString(withNullability: true);
    if (param.isOptional) {
      return '_wspNul<$innerDisplay>($innerExpr)';
    }
    return 'WidgetStatePropertyAll<$innerDisplay>($innerExpr)';
  }

  @override
  String value4FFM(FormalParameterElement param) =>
      types.paramValue4FFM(types, _synth(param));

  @override
  FormalParameterElement? unwrapParam(FormalParameterElement param) => _synth(param);

  @override
  String value4Json(FormalParameterElement param) {
    final innerExpr = const JsonToDart().apply(types, _synth(param));
    final innerDisplay =
        _inner(param.type).getDisplayString(withNullability: true);
    if (param.isOptional) {
      return '_wspNul<$innerDisplay>($innerExpr)';
    }
    return 'WidgetStatePropertyAll<$innerDisplay>($innerExpr)';
  }
}

class FunctionHandler with TypeHandler {
  /// A `FutureOr<T>` return type is treated as plain `T` — Java always returns
  /// synchronously across the FFI boundary, so the union collapses to the
  /// non-Future side and shape-picking (Runnable / Supplier<T> / …) works off
  /// the same skeleton as a pure-T return.
  DartType _effectiveReturn(DartType t) {
    if (t is ParameterizedType
        && t.element?.name == 'FutureOr'
        && t.typeArguments.length == 1) {
      return t.typeArguments[0];
    }
    return t;
  }

  /// The Java side has functional interfaces up to five arguments
  /// (`PentaFunction`); [type4J] throws past that.
  static const maxArity = 5;

  /// The arity check goes last so it never short-circuits the
  /// `supportedType` calls before it: their order decides which types get
  /// recorded in `unsupportedTypes`, and so the `warn:` lines.
  @override
  bool matches(DartType t) =>
      t is FunctionType && (t.formalParameters.isEmpty ||
          t.formalParameters.every((p) => types.supportedType(p.type) || p.type is TypeParameterType)) &&
          (t.returnType is VoidType || types.supportedType(t.returnType)) &&
          t.formalParameters.length <= maxArity;
  @override
  String type4C(DartType t) {
    var fn = t as FunctionType;
    var alias = fn.alias;
    types.addTypeDef(alias != null
        ? CallbackTypeDef.ofAlias(alias)
        : CallbackTypeDef.synthetic(getAliasName(fn), fn));
    return getAliasName(fn, withSuffix: true);
  }
  String getAliasName(FunctionType fn, {bool withSuffix = false}) {
    var alias = fn.alias;
    if (alias != null) {
      return getInstantiatedAliasName(CallbackTypeDef.ofAlias(alias), withSuffix: withSuffix);
    }
    final ret = _effectiveReturn(fn.returnType);
    final cbRet = (ret is VoidType) ? 'Void' : _identSafe(types.type4C(ret));
    final aliasName = '${cbRet}Callback${fn.formalParameters.map((p) => _identSafe(types.type4C(p.type))).join('')}';
    return '$aliasName${withSuffix ? 'FFI' : ''}';
  }
  String getInstantiatedAliasName(CallbackTypeDef alias, {bool withSuffix = false}) {
    // Nullability is part of the identity: ValueChanged<bool> (Switch.onChanged)
    // and ValueChanged<bool?> (Checkbox.onChanged, which is tristate) are kept as
    // distinct typedefs, so dropping the `?` here would name both
    // ValueChangedForBool and emit the same helper twice.
    return '${alias.name}${alias.typeArguments.isEmpty ? '' : 'For${alias.typeArguments.map((t) => '${t.element!.name!.firstUpper()}${t.nullabilitySuffix == NullabilitySuffix.question ? 'Opt' : ''}').join()}'}${withSuffix ? 'FFI' : ''}';
  }
  // Sanitize a C type expression into a valid identifier fragment for typedef
  // names (e.g. `char*` -> `charPtr`), so a String-arg inline callback does not
  // emit an invalid C typedef name like `VoidCallbackchar*FFI`.
  String _identSafe(String cType) => cType
      .replaceAll('*', 'Ptr')
      .replaceAll(' ', '')
      .replaceAll('<', '')
      .replaceAll('>', '')
      .replaceAll(',', '');
  @override
  String type4D(DartType t) {
    var fn = t as FunctionType;
    return getAliasName(fn, withSuffix: true);
  }
  @override
  String type4J(DartType t, [List<DartType>? typeArguments]) {
    var fn = t as FunctionType;
    var params = bindTypeParameters(fn.formalParameters, typeArguments ?? []).map((p) => boxedType(types.type4J(p.type).firstUpper())).join(', ');
    // Bind the return type against the alias's type arguments too: for
    // `ValueGetter<T>` instantiated with `T = Future<bool>`, the wrapper's
    // Java signature should read `Supplier<Future>` — matching the widget
    // factory's substituted call site — not `Supplier<NativeObj>` from the
    // unresolved `T`. Without this, the alias-typedef path (line 222 in
    // generation.dart) fails to compile against the caller.
    // `bindTypeParameters` implicitly assumes single-T aliases (`tpi=0`),
    // so mirror the same convention here: for a single-type-arg alias,
    // any `TypeParameterType` return substitutes with `typeArguments[0]`.
    var boundReturn = fn.returnType;
    if (boundReturn is TypeParameterType &&
        typeArguments != null &&
        typeArguments.length == 1) {
      boundReturn = typeArguments[0];
    }
    final ret = _effectiveReturn(boundReturn);
    if (ret is VoidType) {
      if (fn.formalParameters.isEmpty) {
        return 'Runnable';
      }
      // Consumer only takes one type argument, so the arity has to pick the
      // matching interface the same way the value-returning branch does.
      final arity = switch(fn.formalParameters.length) {
        1 => '',
        2 => 'Bi',
        3 => 'Tri',
        4 => 'Quad',
        5 => 'Penta',
        var i => throw 'Unsupported $i args function',
      };
      return '${arity}Consumer<$params>';
    } else {
      // Return type also has to be boxed when it sits inside Function<>,
      // otherwise a bool return leaks as `boolean` — invalid inside generics.
      var retType4j = boxedType(types.type4J(ret).firstUpper());
      if (fn.formalParameters.isEmpty) {
        return 'Supplier<$retType4j>';
      }
      final arity = switch(fn.formalParameters.length) {
        1 => '',
        2 => 'Bi',
        3 => 'Tri',
        4 => 'Quad',
        5 => 'Penta',
        var i => throw 'Unsupported $i args function',
      };
      return '${arity}Function<$params, $retType4j>';
    }
  }
  @override
  String value4D(FormalParameterElement param) {
    final t = param.type as FunctionType;
    var value = param.callName;
    value = '$value.to${getAliasName(t)}Fn()';
    // Optional params arrive as a nullable pointer, so .toFn() is nullable.
    // When the Flutter parameter type is a NON-nullable function (it carries a
    // default value), fall back to a no-op builder so the value stays
    // assignable. Builder-style callbacks return Widget?/void, so => null fits.
    if (param.isOptional && t.nullabilitySuffix != NullabilitySuffix.question) {
      // Flutter treats these callbacks as non-nullable — it INVOKES them itself
      // (e.g. AnimatedSwitcher.layoutBuilder is called every rebuild, Draggable
      // .dragAnchorStrategy every drag start). If the Java caller didn't supply
      // one, fall back to Flutter's declared default so behaviour matches what
      // a plain-Flutter user would see.
      //
      // A default we cannot name (private: `_defaultToolbarBuilder`) has no
      // expression at all, so a constructor leaves the argument out when it
      // is unset (Params.hasNoDefaultToPass) and Flutter applies its own;
      // this value is then only read when the pointer is set.
      //
      // The other emitters (methods, top-level functions, state dispatch)
      // pass every argument, so the expression still has to stand on its own
      // there: a builder that returns null where the callback may return
      // null. Where it may not (`Widget`), no such expression exists and
      // only the leave-out path is valid, so the value is asserted.
      final defaultCode = Params.callbackDefaultCode(param);
      if (defaultCode != null) {
        value = '($value ?? $defaultCode)';
      } else if (t.returnType is VoidType ||
          t.returnType is DynamicType ||
          t.returnType.isDartAsyncFutureOr ||
          t.returnType.nullabilitySuffix == NullabilitySuffix.question) {
        final lambdaParams = List.generate(t.formalParameters.length, (i) => 'p$i').join(', ');
        value = '($value ?? ($lambdaParams) => null)';
      } else {
        value = '$value!';
      }
    }
    return value;
  }
  @override
  String value4FFM(FormalParameterElement param) {
    var value = Params.escape4J(types, param);
    final t = param.type as FunctionType;
    if (param.isOptional) {
      // Optional callbacks are emitted as ffi.Pointer<FFI> (Type*) in C, so the
      // stub address must be wrapped in an 8-byte holder (see ptrHolder).
      final fn = 'ptrHolder(ptr${getAliasName(t)}Fn($value.get()))';
      value = '$value.isPresent() ? $fn : MemorySegment.NULL';
    } else {
      value = 'ptr${getAliasName(t)}Fn($value)';
    }
    return value;
  }

  String functionMethod(FunctionType t) {
    String functional;
    if (t.returnType is VoidType) {
      functional = t.formalParameters.isEmpty ? 'run' : 'accept';
    } else {
      functional = t.formalParameters.isEmpty ? 'get' : 'apply';
    }
    return functional;
  }
}

String boxedType(String name) => switch (name.toLowerCase()) {
  'int' => 'Integer',
  'double' => 'Double',
  'bool' => 'Boolean',
  _ => name
};

FormalParameterElement paramElement(String name, DartType type, [ParameterKind? kind]) => FormalParameterElementImpl.synthetic(name, type as TypeImpl, kind ?? (type.nullabilitySuffix == NullabilitySuffix.question ? ParameterKind.POSITIONAL : ParameterKind.REQUIRED));

List<FormalParameterElement> bindTypeParameters(List<FormalParameterElement> parameters, List<DartType> typeArguments) {
  if (typeArguments.isEmpty) {
    return parameters;
  }
  List<FormalParameterElement> newParams = List.of(parameters, growable: false);
  var tpi = 0;
  for (var i=0; i < parameters.length; i++) {
    var parameter = parameters[i];
    if (parameter.type is TypeParameterType && tpi < typeArguments.length) {
      final arg = typeArguments[tpi];
      // If we'd be substituting T → T (same type-parameter element), skip:
      // the substitution is a no-op that also loses the original param's
      // nullability suffix (e.g. `T?` becomes `T`). Only substitute when arg
      // is a concrete instantiation.
      if (arg is TypeParameterType && arg.element == (parameter.type as TypeParameterType).element) {
        continue;
      }
      // Preserve the original parameter's nullability. `FormFieldSetter<T>` is
      // declared as `void Function(T? newValue)` in Flutter — instantiating T
      // as `String` must yield `String?`, not `String`. Without this, the
      // emitted lambda `(String newValue) { … }` is `void Function(String)`
      // and doesn't satisfy the alias's `void Function(String?)` contract.
      var boundType = arg;
      if (parameter.type.nullabilitySuffix == NullabilitySuffix.question &&
          arg.nullabilitySuffix != NullabilitySuffix.question &&
          arg is InterfaceTypeImpl) {
        boundType = arg.withNullability(NullabilitySuffix.question);
      }
      newParams[i] = paramElement(parameter.callName, boundType);
    }
  }
  return newParams;
}
