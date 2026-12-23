part of '../../gen.dart';

/// Dart source expression for a factory param on the Dart side of the FFI
/// bridge. Reads the FFI-typed value the caller pushed into the callback
/// signature and turns it back into something the Flutter constructor
/// accepts. Was `Params.paramValue4D`.
class FfiToDart extends SerializeStrategy {
  const FfiToDart();

  @override
  String apply(Types types, FormalParameterElement param) {
    final t = param.type;
    var value = param.callName;
    final h = types.getHandler(t);
    if (h != null) {
      value = h.value4D(param);
    } else if (t is InterfaceType) {
      value = dispatchInterface(types, param, t);
    } else if (t is TypeParameterType) {
      // A value typed by a type parameter (Radio.value, DropdownMenuItem.value) is any object
      // Java made: its id when required, a pointer to the id when optional. Flutter compares
      // these values, so it gets the object itself (#115).
      value = param.isOptional ? '${param.callName}.objOrNul()' : '_widgetsMap[${param.callName}]!';
    }
    if (Params.defaultWhenUnset(param)) {
      // Three states on the pointer: unset is Flutter's default, the
      // explicit-null address is null, anything else is read as before. With
      // a default we cannot name, the constructor call leaves the argument
      // out when unset (Params.hasNoDefaultToPass), so only two remain here.
      final ptr = param.callName;
      final def = Params.unsetDefaultCode(param);
      value = def != null
          ? '($ptr.isUnset ? $def : $ptr.isExplicitNull ? null : $value)'
          : '($ptr.isExplicitNull ? null : $value)';
    }
    if (param.isNamed) value = '${param.callName}: $value';
    return value;
  }

  @override
  String onString(Types types, FormalParameterElement param, InterfaceType t) {
    if (!param.isOptional) return '${param.callName}.cast<Utf8>().toDartString()';
    return t.nullabilitySuffix == NullabilitySuffix.none
        ? '${param.callName}.strOr(${param.defaultValueCode})'
        : '${param.callName}.strOrNul()';
  }

  @override
  String onBool(Types types, FormalParameterElement param, InterfaceType t) {
    if (!param.isOptional) return '${param.callName}.toBool()';
    return t.nullabilitySuffix == NullabilitySuffix.none
        ? '${param.callName}.boolOr(${param.defaultValueCode ?? 'false'})'
        : '${param.callName}.boolOrNul()';
  }

  @override
  String onInt(Types types, FormalParameterElement param, InterfaceType t) {
    if (!param.isOptional) return param.callName;
    return t.nullabilitySuffix == NullabilitySuffix.none
        ? '${param.callName}.intOr(${param.defaultValueCode})'
        : '${param.callName}.intOrNul()';
  }

  @override
  String onDouble(Types types, FormalParameterElement param, InterfaceType t) {
    if (!param.isOptional) return param.callName;
    return t.nullabilitySuffix == NullabilitySuffix.none
        ? '${param.callName}.doubleOr(${Params.defaultDoubleCode(param)})'
        : '${param.callName}.doubleOrNul()';
  }

  @override
  String onList(Types types, FormalParameterElement param, InterfaceType t) {
    if (!param.isOptional) return '${param.callName}.listOrEmpty()';
    if (t.nullabilitySuffix != NullabilitySuffix.none) return '${param.callName}.listOrNul()';
    final def = Params.defaultListCode(param);
    return def == null ? '${param.callName}.listOrEmpty()' : '${param.callName}.listOr($def)';
  }

  @override
  String onEnum(Types types, FormalParameterElement param, InterfaceType t) {
    // A required enum arrives as its raw int index, so decode it from the
    // enum's values. Without this it falls through to the _widgetsMap
    // lookup below and is wrongly treated as a widget id (Flex.direction).
    if (!param.isOptional) return '${t.element.name}.values[${param.callName}]';
    return t.nullabilitySuffix == NullabilitySuffix.none
        ? '${param.callName}.enumOr(${t.element.name}.values, ${Params.defaultEnumCode(param)})'
        : '${param.callName}.enumOrNul(${t.element.name}.values)';
  }

  @override
  String onObject(Types types, FormalParameterElement param, InterfaceType t) {
    if (isPrimitive(t)) return param.callName;
    if (!param.isOptional) {
      final targetType = t.typeArguments.isNotEmpty && t.typeArguments.any((p) => p is TypeParameterType)
          ? t.element.name
          : t.toString();
      return '_widgetsMap[${param.callName}]! as $targetType';
    }
    // With no default to fall back on, the value is only read when the
    // pointer is set: WidgetGen.writeDFactory leaves the argument out of the
    // constructor call otherwise (see Params.hasNoDefaultToPass).
    return t.nullabilitySuffix == NullabilitySuffix.none
        ? '${param.callName}.objOr(${Params.defaultObjCode(param)})'
        : '${param.callName}.objOrNul()';
  }
}
