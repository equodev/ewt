part of 'gen.dart';

class Params {
  Types types;
  List<FormalParameterElement> parameters;

  late String names = "";
  late String builderDecl = "";
  late String decl = "";
  late String required = "";
  late String requiredNames = "";
  bool allTypes;

  Params(this.types, List<FormalParameterElement> rawParameters,
      String Function(Types, FormalParameterElement, {bool annotated, bool wrap}) paramDef,
      {this.allTypes = false, String Function(Types, FormalParameterElement) paramValue = _paramName, String Function(Types, FormalParameterElement) escape = _paramName, bool relaxOnSurface = true}) : parameters = relaxOnSurface ? relaxFactoryParams(rawParameters) : List.of(rawParameters) {
    var filtered = _emitted(types, parameters, allTypes: allTypes);
    // Empty string is the "skip" sentinel (see paramValueJson / _paramValueJsonRaw); filter out
    // so that optional value-returning fn params are omitted from the constructor call entirely.
    names = filtered.map((p) => paramValue(types, p)).where((v) => v.isNotEmpty).join(',\n      ');
    var mandatory = _leadingRequired(filtered);
    builderDecl = filtered.map((p) => '${paramDef(types, p, annotated: mandatory.contains(p), wrap: p.isOptional)} ${escape(types, p)}').join(', ');
    decl = filtered.map((p) => '${paramDef(types, p, wrap: p.isOptional)} ${escape(types, p)}').join(', ');
    required = mandatory.map((p) => '${paramDef(types, p)} ${escape(types, p)}').join(', ');
    requiredNames = mandatory.map((p) => paramValue(types, p)).join(', ');
  }

  /// Names of the params a Java factory takes positionally: the leading run
  /// of required ones, after the unsupported and private-default params are
  /// taken out. A required param that follows an optional one is a mandatory
  /// builder setter instead (`CupertinoDynamicColor.withBrightness({String?
  /// debugLabel, required Color color, ...})` takes no arguments).
  ///
  /// For callers that write a call to a factory rather than the factory
  /// itself; the constructor above takes its `mandatory` from the same rule.
  static List<String> positionalNames(Types types, List<FormalParameterElement> rawParameters) =>
      _leadingRequired(_emitted(types, relaxFactoryParams(rawParameters)))
          .map((p) => p.name!)
          .toList();

  /// The params a factory is emitted with: the supported ones whose default
  /// can be written.
  static Iterable<FormalParameterElement> _emitted(Types types, List<FormalParameterElement> parameters,
          {bool allTypes = false}) =>
      (allTypes ? parameters : parameters.where((p) => types.supportedType(p.type)))
          .where((p) => !hasPrivateDefault(p));

  /// The one rule for "positional in Java": required, and not after an
  /// optional param.
  static Iterable<FormalParameterElement> _leadingRequired(Iterable<FormalParameterElement> emitted) =>
      emitted.takeWhile((p) => p.isRequired);

  static String paramDef4J(Types generation, FormalParameterElement param, {bool annotated = false, bool wrap = false}) {
    // Value handlers that mirror an inner type (WidgetStatePropertyHandler)
    // must select the primitive-optional wrapper based on the INNER type,
    // otherwise `WSP<double?>?` widens to the invalid `Optional<double>`
    // rather than `OptionalDouble`.
    final h = generation.getHandler(param.type);
    if (h != null) {
      final unwrapped = h.unwrapParam(param);
      if (unwrapped != null) return paramDef4J(generation, unwrapped, annotated: annotated, wrap: wrap);
    }
    var t ='${annotated ? '@Builder.Parameter ' : ''}${generation.type4J(param.type)}';
    if (wrap) {
      if (param.type.isDartCoreDouble) {
        t = 'OptionalDouble';
      }
      else if (param.type.isDartCoreInt) {
        t = 'OptionalInt';
      }
      else if (param.type.isDartCoreBool) {
        t = 'Optional<Boolean>';
      }
      else {
        t = 'Optional<$t>';
      }
    }
    return t;
  }

  static String paramDef4JBuilder(Types generation, FormalParameterElement param, {bool annotated = false, bool wrap = false}) =>
      '${_builderMarks(param, wrap)}${_paramDef4JBuilder(generation, param, annotated: annotated, wrap: wrap)}';

  /// `@DefaultWhenUnset` on the builder-factory param of a [defaultWhenUnset]
  /// param: the annotation processor starts its builder field at null, so
  /// "never set" and "set to null" stay two requests.
  static String _builderMarks(FormalParameterElement param, bool wrap) =>
      wrap && defaultWhenUnset(param) ? '@dev.equo.ewt.util.DefaultWhenUnset ' : '';

  static String _paramDef4JBuilder(Types generation, FormalParameterElement param, {bool annotated = false, bool wrap = false}) {
    // Value handlers that mirror an inner type on the Java surface (e.g.,
    // WidgetStatePropertyHandler exposing `WSP<Color?>?` as `Optional<Color>`)
    // must have the builder-interface derived from the inner type too. Without
    // this, the loop below would read the *outer* element name and emit
    // `Optional<WidgetStatePropertyI>` instead of `Optional<ColorI>`.
    final h = generation.getHandler(param.type);
    if (h != null) {
      final unwrapped = h.unwrapParam(param);
      if (unwrapped != null) return _paramDef4JBuilder(generation, unwrapped, annotated: annotated, wrap: wrap);
    }
    // var t ='${annotated ? '@Builder.Parameter ' : ''}${generation.type4J(param.type)}';
    var type = param.type;
    if (type is InterfaceType) {
      // if (namedType.isDartCoreList) {
      //   final arrayType = (namedType).typeArguments[0];
      //   return 'List<$arrayType>';
      // }
      // else if (namedType.isDartCoreObject) {
      //   return 'NativeObj';
      // }
      String? t;
      if (type.isDartCoreObject) {
        t = 'NativeObj.I';
      }
      else if (type.isDartCoreList) {
        final arrayType = type.typeArguments[0];
        if (!isPrimitive(arrayType)) {
          t = 'List<${arrayType.element!.name}I>';
        }
      }
      else if (!isPrimitive(type) && type.element is! EnumElement && !type.isDartCoreMap) {
        //   return '${namedType.element.name}Builder';
        // }
        t = '${type.element.name}I';
      }
      if (t != null) {
        if (wrap) {
          t = 'Optional<$t>';
        }
        if (annotated) {
          t = '@Builder.Parameter $t';
        }
        return t;
      }
    }
    return paramDef4J(generation, param, annotated: annotated, wrap: wrap);
  }

  static String paramDef4C(Types generation, FormalParameterElement param, {bool annotated = false, bool wrap = false}) {
    var t ='${annotated ? '' : ''}${generation.type4C(param.type)}';
    if (t.endsWith('ObjSt')) {
      t = 'DartObj';
    }
    if (wrap && !param.type.isDartCoreString) {
      t = '$t*';
    }
    return t;
  }

  static String paramDef4D(Types generation, FormalParameterElement param, {bool annotated = false, bool wrap = false}) {
    var t ='${annotated ? '' : ''}${generation.type4D(param.type)}';
    if (wrap && !param.type.isDartCoreString) {
      if (t.endsWith('ObjSt')) {
        t = 'DartObj';
      }
      t = 'ffi.Pointer<$t>';
    } else {
      if (t == 'ffi.Int' || t == 'ffi.Double') {
        t = t.substring(4).toLowerCase();
      }
      else if (t == 'DartObj' || t.endsWith('ObjSt')) {
        t = 'DartDartObj';
      }
    }
    return t;
  }

  static String _paramName(Types types, FormalParameterElement param) => param.callName;

  static String escape4J(Types types, FormalParameterElement param) => (param.callName == 'package') ? '_package' : ensureName(param);

  /// Dart source expression for a factory param on the Dart side of the
  /// bridge. Body lives in the [FfiToDart] strategy
  /// (emit/serialize/to_dart.dart).
  static String paramValue4D(Types types, FormalParameterElement param) =>
      const FfiToDart().apply(types, param);

  /// Dart source expression that decodes a param from the JSON node map.
  /// Body lives in the [JsonToDart] strategy (emit/serialize/to_json.dart).
  /// Handles the "skip sentinel" for un-crossable optionals and the
  /// named-param prefix; the strategy's apply() returns the bare expression.
  static String paramValueJson(Types types, FormalParameterElement param) {
    final value = const JsonToDart().apply(types, param);
    // Empty string is the "skip" sentinel (e.g. optional value-returning fn
    // params) — propagate as-is so Params.names can filter it out; avoid
    // emitting "name: " for skipped params.
    if (value.isEmpty) return '';
    var decoded = value;
    if (defaultWhenUnset(param) && !_hostOwnedOnWeb(param)) {
      // A missing key is "unset": Flutter's default. A key holding null is an
      // explicit null, which the plain decode already yields. With a default
      // we cannot name, the decoder leaves the argument out when the key is
      // missing (hasNoDefaultToPass), so the plain decode is all that is left.
      // The null test comes first for every kind: a plain decode may turn a
      // null into something else (a list decodes `null` to `[]`).
      final key = "p['${param.callName}']";
      final nullFirst = value.startsWith('$key == null ? null : ') ? value : '$key == null ? null : $value';
      final def = unsetDefaultCode(param);
      decoded = def != null ? "(p.containsKey('${param.callName}') ? ($nullFirst) : $def)" : '($nullFirst)';
    }
    return param.isNamed ? '${param.callName}: $decoded' : decoded;
  }

  /// Params whose Flutter default would reach outside the widget on web, so
  /// the web decoder keeps passing null when they are unset.
  ///
  /// `MaterialApp.title` defaults to `''`. On the desktop that is harmless.
  /// On web, WidgetsApp skips its `Title` for a null title because "the title
  /// is managed by the host app" (an EWT view is embedded in one), while for
  /// `''` it builds `Title('')` and the engine writes `document.title = ''`
  /// and the theme colour: an unset title would blank the host page's tab.
  /// Setting a title, or an explicit null, behaves as on the desktop.
  static const _hostOwnedParamsOnWeb = {'MaterialApp.title'};

  static bool _hostOwnedOnWeb(FormalParameterElement param) {
    final owner = param.enclosingElement?.enclosingElement?.name;
    return _hostOwnedParamsOnWeb.contains('$owner.${param.name}');
  }

  /// Dart source expression that marshals a Dart param INTO C.
  /// Body lives in the [DartToC] strategy (emit/serialize/to_c.dart).
  static String paramValueDtoC(Types ctx, FormalParameterElement param, {bool fromCallback = false}) =>
      DartToC(fromCallback: fromCallback).apply(ctx, param);


  /// The per-element map expression for a List param being serialized (variable {@code e}).
  /// Scalars/Strings are recorded as-is; enums as their ordinal; object-refs/Widgets via the
  /// recorded-node lookup, matching how single object-ref params are serialized.
  /// Serializes a Map param to a Map with String keys: values follow the same scalar/enum/object
  /// rules as list elements. Used e.g. for MaterialColor's swatch (Map&lt;int, Color&gt;).
  static String _mapSerialize(String varName, InterfaceType mapType) {
    final vt = mapType.typeArguments.length > 1 ? mapType.typeArguments[1] : null;
    String valExpr;
    if (vt is InterfaceType && vt.element is EnumElement) {
      valExpr = 'en.getValue().ordinal()';
    } else if (vt == null || isPrimitive(vt) || (vt is InterfaceType && vt.isDartCoreString)) {
      valExpr = 'en.getValue()';
    } else {
      valExpr = 'node(en.getValue())';
    }
    return '$varName.entrySet().stream().collect(java.util.stream.Collectors.toMap(en -> String.valueOf(en.getKey()), en -> $valExpr))';
  }

  static String _listElemSerialize(InterfaceType listType) {
    final elem = listType.typeArguments.isNotEmpty ? listType.typeArguments.first : null;
    if (elem is InterfaceType && elem.element is EnumElement) return 'e.ordinal()';
    if (elem == null || isPrimitive(elem) || (elem is InterfaceType && elem.isDartCoreString)) return 'e';
    return 'node(e)';
  }

  static String paramValueSerialize(Types types, FormalParameterElement param) {
    final stmt = _paramValueSerialize(types, param);
    if (stmt.isEmpty || !defaultWhenUnset(param)) return stmt;
    // Unset (null) writes no key; an explicit null writes the key with null,
    // which the decoder tells apart from a missing one.
    final name = Params.escape4J(types, param);
    return 'if ($name != null) { if ($name.isEmpty()) p.put("${param.callName}", dev.equo.ewt.web.EwtNodeJson.EXPLICIT_NULL); else { $stmt } }';
  }

  static String _paramValueSerialize(Types types, FormalParameterElement param) {
    final name = Params.escape4J(types, param);
    final key = param.callName;
    final t = param.type;
    final h = types.getHandler(t);
    // Value handlers that mirror an inner type (WidgetStatePropertyHandler)
    // must serialize using the inner type — otherwise `WSP<double?>?` falls
    // through to the object branch (`node(v)`) rather than the
    // OptionalDouble branch below. FunctionType handlers still enter the
    // callback path.
    if (h != null && t is! FunctionType) {
      final unwrapped = h.unwrapParam(param);
      if (unwrapped != null) return paramValueSerialize(types, unwrapped);
    }

    // Callback: reserve a numeric id and optionally store the Runnable.
    // Only FunctionType handlers are callbacks. Value handlers like MapHandler
    // or WidgetStatePropertyHandler fall through to the standard object/list
    // paths below.
    if (h != null && t is FunctionType) {
      if (_isZeroArgCallback(t)) {
        // Wire zero-arg callbacks: reserve the id, record it in the node, and keep the
        // real Runnable so EwtWidget can fire it when the browser reports a click.
        if (param.isOptional) {
          return 'if ($name.isPresent()) { int __cb_$key = nextCallbackId++; p.put("$key", __cb_$key); callbacks.put(__cb_$key, $name.get()); }';
        }
        return 'int __cb_$key = nextCallbackId++; p.put("$key", __cb_$key); callbacks.put(__cb_$key, $name);';
      }
      final vt = _valueCallbackJavaType(t);
      if (vt != null) {
        // Value callback: store a Consumer<Object> that coerces the JSON arg to the known Java
        // type and calls the real Consumer, so EwtWidget can invoke it with the browser's value.
        final coerce = _valueCallbackCoerce(vt, 'v');
        if (param.isOptional) {
          return 'if ($name.isPresent()) { int __cb_$key = nextCallbackId++; p.put("$key", __cb_$key); java.util.function.Consumer<$vt> __h_$key = $name.get(); callbacks.put(__cb_$key, (java.util.function.Consumer<Object>)(v -> __h_$key.accept($coerce))); }';
        }
        return 'int __cb_$key = nextCallbackId++; p.put("$key", __cb_$key); callbacks.put(__cb_$key, (java.util.function.Consumer<Object>)(v -> $name.accept($coerce)));';
      }
      final pe = _pointerEventCallbackType(t);
      if (pe != null) {
        // Pointer callback: the browser sends the event's fields; EwtWebPointerEvents rebuilds a
        // Java event of the declared type that carries them.
        types.webPointerEvents.add(pe);
        final make = 'EwtWebPointerEvents.${pe[0].toLowerCase()}${pe.substring(1)}(v)';
        if (param.isOptional) {
          return 'if ($name.isPresent()) { int __cb_$key = nextCallbackId++; p.put("$key", __cb_$key); java.util.function.Consumer<$pe> __h_$key = $name.get(); callbacks.put(__cb_$key, (java.util.function.Consumer<Object>)(v -> __h_$key.accept($make))); }';
        }
        return 'int __cb_$key = nextCallbackId++; p.put("$key", __cb_$key); callbacks.put(__cb_$key, (java.util.function.Consumer<Object>)(v -> $name.accept($make)));';
      }
      // Remaining arg-carrying callbacks stay inert: reserve the id only (future phase).
      if (param.isOptional) {
        return 'if ($name.isPresent()) { p.put("$key", nextCallbackId++); }';
      }
      return 'p.put("$key", nextCallbackId++);';
    }

    if (t is InterfaceType) {
      if (param.isOptional) {
        if (t.isDartCoreString || t.isDartCoreBool) {
          // Optional<String> / Optional<Boolean> — use ifPresent lambda
          return '$name.ifPresent(v -> p.put("$key", v));';
        } else if (t.isDartCoreInt) {
          // OptionalInt
          return 'if ($name.isPresent()) { p.put("$key", $name.getAsInt()); }';
        } else if (t.isDartCoreDouble) {
          // OptionalDouble
          return 'if ($name.isPresent()) { p.put("$key", $name.getAsDouble()); }';
        } else if (t.isDartCoreList) {
          return '$name.ifPresent(v -> p.put("$key", v.stream().map(e -> ${_listElemSerialize(t)}).collect(java.util.stream.Collectors.toList())));';
        } else if (t.isDartCoreMap) {
          return '$name.ifPresent(v -> p.put("$key", ${_mapSerialize('v', t)}));';
        } else if (t.element is EnumElement) {
          return '$name.ifPresent(v -> p.put("$key", v.ordinal()));';
        } else {
          // Optional<Widget/object>
          return '$name.ifPresent(v -> p.put("$key", node(v)));';
        }
      } else {
        // Required params
        if (t.isDartCoreString || t.isDartCoreBool || t.isDartCoreInt || t.isDartCoreDouble) {
          return 'p.put("$key", $name);';
        } else if (t.isDartCoreList) {
          return 'p.put("$key", $name.stream().map(e -> ${_listElemSerialize(t)}).collect(java.util.stream.Collectors.toList()));';
        } else if (t.isDartCoreMap) {
          return 'p.put("$key", ${_mapSerialize(name, t)});';
        } else if (t.element is EnumElement) {
          return 'p.put("$key", $name.ordinal());';
        } else {
          // Required object/Widget
          return 'p.put("$key", node($name));';
        }
      }
    }
    // A value typed by a type parameter (Radio.value) is any object Java made: a node (#115).
    if (t is TypeParameterType) {
      return param.isOptional
          ? '$name.ifPresent(v -> p.put("$key", node(v)));'
          : 'p.put("$key", node($name));';
    }
    // Fallback for primitives / other types: record as-is
    return 'p.put("$key", $name);';
  }

  static String? defaultEnumCode(FormalParameterElement param) {
    var defaultValue = _qualifyDefault(param, param.defaultValueCode!);
    return defaultValue.replaceFirst('ui.', '');
  }

  /// A default is written for the scope of the class that declares it; the
  /// generated factory is outside that scope. Names what the declaring class
  /// could leave implicit:
  ///
  ///   * a dot shorthand (`.zero`, `const .all(...)`, `.antiAlias`) reads
  ///     against the param's declared type;
  ///   * a bare static of the declaring class (`kDefaultSize` inside
  ///     `CupertinoMagnifier`) needs the class name.
  ///
  /// Shorthands nested inside the expression are left as they are.
  static final _bareIdentifier = RegExp(r'^[A-Za-z]\w*$');
  static String _qualifyDefault(FormalParameterElement param, String code) {
    final type = param.type;
    if (type is InterfaceType) {
      if (code.startsWith('.')) return '${type.element.name}$code';
      if (code.startsWith('const .')) return 'const ${type.element.name}${code.substring('const '.length)}';
    }
    if (_bareIdentifier.hasMatch(code)) {
      final owner = param.thisOrAncestorOfType<ClassElement>();
      if (owner?.getField(code)?.isStatic ?? false) return '${owner!.name}.$code';
    }
    return code;
  }

  /// Replaces private identifiers (`_kFoo`) in [defaultValue] with the source
  /// text of their initializer. Returns null if any private identifier can't be
  /// resolved to a const value — the caller should fall back to omitting the
  /// default so the param becomes an unset optional at the Java layer.
  ///
  /// Non-recursive: a replacement's own text (e.g. `_kA` → `_kB + 1`) is not
  /// re-scanned, so nested private refs remain unresolved and either fall
  /// through analyzer const-eval on the caller side or land in the emitted
  /// source verbatim (a latent codegen bug for widgets that hit the pattern).
  /// If this ever becomes recursive, add a `Set<String>` visited guard —
  /// `_kA = _kB; _kB = _kA` would otherwise loop.
  static String? _inlinePrivateRefs(FormalParameterElement param, String defaultValue) {
    if (!defaultValue.contains('_')) return defaultValue;
    var out = defaultValue;
    var targetParam = (param is SuperFormalParameterElement) ? param.superConstructorParameter! : param;
    var owner = targetParam.thisOrAncestorOfType<ClassElement>();
    // Match private identifiers as whole tokens (`\b_` won't help because `_`
    // is a word char, so use a manual boundary via lookahead/behind on
    // non-identifier chars or start/end). We walk matches once and rebuild the
    // string with a StringBuffer so `_k` doesn't corrupt `_kMore`.
    final pattern = RegExp(r'(?<![A-Za-z0-9_])_[A-Za-z0-9_]+');
    final buf = StringBuffer();
    var lastEnd = 0;
    for (final match in pattern.allMatches(defaultValue)) {
      final name = match.group(0)!;
      String? replacement;
      final field = owner?.getField(name);
      if (field != null && field.constantInitializer != null) {
        replacement = field.constantInitializer.toString();
      } else {
        final init = targetParam.library?.getTopLevelVariable(name)?.constantInitializer;
        if (init != null) replacement = init.toString();
      }
      if (replacement == null) return null;
      buf.write(defaultValue.substring(lastEnd, match.start));
      buf.write(replacement);
      lastEnd = match.end;
    }
    buf.write(defaultValue.substring(lastEnd));
    out = buf.toString();
    return out;
  }

  static String? defaultDoubleCode(FormalParameterElement param) {
    if (param.defaultValueCode == null) {
      // No source default — some factory ctors leave optionals bare; caller
      // handles null by leaving the param unset at the Java layer.
      final val = param.computeConstantValue()?.toDoubleValue();
      return val?.toString();
    }
    var defaultValue = param.defaultValueCode!;
    if (double.tryParse(defaultValue) != null) {
      return param.defaultValueCode;
    }
    if (defaultValue.contains('_')) {
      final inlined = _inlinePrivateRefs(param, defaultValue);
      if (inlined != null) return inlined;
      // Private ref we couldn't resolve — fall through the analyzer const
      // evaluator (may still yield a numeric literal). If that also fails,
      // return null so the caller emits an unset optional rather than pasting
      // an unresolved `_foo` into Dart source.
      final val = param.computeConstantValue()?.toDoubleValue();
      return val?.toString();
    }
    // Bare identifier (top-level from another library, class-scope public const,
    // etc.) — try the analyzer's constant evaluator before falling back to a
    // qualified name that may not be reachable from the widgets library.
    if (!defaultValue.contains('.')) {
      final val = param.computeConstantValue()?.toDoubleValue();
      if (val != null) return val.toString();
    }
    if (defaultValue.contains('.')) {
      return defaultValue;
    }
    return '${param.thisOrAncestorOfType<ClassElement>()!.name}.$defaultValue';
  }

  /// The parameter whose declaration states [param]'s default value.
  ///
  /// A redirecting factory (`const factory AlertDialog.adaptive({EdgeInsets
  /// insetPadding, …}) = _AdaptiveAlertDialog;`) and a bare `super.x` declare
  /// the param without a default; the value lives on the constructor they
  /// forward to. Follows those hops until one states a default.
  static FormalParameterElement _defaultSource(FormalParameterElement param) {
    var current = param;
    while (current.defaultValueCode == null) {
      FormalParameterElement? next;
      if (current is SuperFormalParameterElement) {
        next = current.superConstructorParameter;
      } else {
        final owner = current.enclosingElement;
        if (owner is ConstructorElement) {
          next = owner.redirectedConstructor?.formalParameters
              .where((p) => p.name == current.name)
              .firstOrNull;
        }
      }
      if (next == null) break;
      current = next;
    }
    return current;
  }

  /// How many of [node]'s emitted params can only be left out
  /// ([hasNoDefaultToPass]), for the transport [paramValue] writes.
  static int omittableCount(Types types, FunctionTypedElement node,
          String Function(Types, FormalParameterElement) paramValue) =>
      _omittable(types, node, paramValue).length;

  static List<FormalParameterElement> _omittable(Types types, FunctionTypedElement node,
          String Function(Types, FormalParameterElement) paramValue) =>
      node.formalParameters
          .where((p) => types.supportedType(p.type) && !hasPrivateDefault(p))
          .where((p) => hasNoDefaultToPass(types, p))
          // A param this transport does not write at all is already left out.
          .where((p) => paramValue(types, p).isNotEmpty)
          .toList();

  /// True for an optional object param the factory can only leave out, never
  /// fill in: its type is non-nullable and no constructor in its forwarding
  /// chain states a default for it.
  ///
  /// `AlertDialog.adaptive` declares `EdgeInsets insetPadding` this way; the
  /// private class it redirects to takes `EdgeInsets?` and resolves null
  /// against the theme. There is no expression to pass that means "unset".
  static bool hasNoDefaultToPass(Types types, FormalParameterElement param) {
    final t = param.type;
    if (defaultWhenUnset(param)) return param.isNamed && unsetDefaultCode(param) == null;
    if (t is FunctionType) {
      return param.isNamed &&
          param.isOptional &&
          t.nullabilitySuffix == NullabilitySuffix.none &&
          callbackDefaultCode(param) == null;
    }
    return param.isNamed &&
        param.isOptional &&
        t is InterfaceType &&
        t.nullabilitySuffix == NullabilitySuffix.none &&
        !isPrimitive(t) &&
        !t.isDartCoreList &&
        t.element is! EnumElement &&
        types.getHandler(t) == null &&
        defaultObjCode(param) == null;
  }

  /// A constructor param that Flutter types as nullable and still gives a
  /// non-null default (`this.alignment = Alignment.center` on an
  /// `AlignmentGeometry?` field, `this.maxLines = 1` on an `int?`).
  ///
  /// Dart applies that default only when the argument is left out, so for
  /// these "unset" and "null" are different requests: unset means the
  /// default, an explicit null means null (`TextField(maxLines: null)` is a
  /// field with no line limit). They cross the bridge as three states; see
  /// `DefaultWhenUnset` in ewt.api.
  ///
  /// Constructors only: their Java builders know whether a setter ran. A
  /// static or top-level function takes its `Optional`s directly, where an
  /// empty one has always meant "unset".
  static bool defaultWhenUnset(FormalParameterElement param) {
    if (!param.isOptional || param.type.nullabilitySuffix != NullabilitySuffix.question) return false;
    if (param.enclosingElement is! ConstructorElement) return false;
    final declared = declaredDefault(param);
    return declared != null && declared != 'null';
  }

  /// The Dart code of that default as a generated factory can write it, or
  /// null when it names something private to Flutter (`const
  /// _DefaultHeroTag()`): then the argument can only be left out.
  static String? unsetDefaultCode(FormalParameterElement param) {
    final code = defaultObjCode(param)?.replaceFirst('ui.', '');
    // The inliner replaces one level of private names; what it puts in can
    // name further ones (`_kDefaultNavBarBorder` holds
    // `_kDefaultNavBarBorderColor`). Still private means still unwritable.
    return code == null || _privateSymbol.hasMatch(code) ? null : code;
  }

  /// The default [param] has in Flutter, as declared: the source text on the
  /// constructor that states it, or null when none does. What the factory
  /// passes for an unset param is a different question (`defaultObjCode`).
  static String? declaredDefault(FormalParameterElement param) => _defaultSource(param).defaultValueCode;

  /// The default of an optional callback, when the generated factory can
  /// name it. Null when there is none, or when it is private to Flutter
  /// (`_defaultBottomSheetScrimBuilder`).
  static final _privateName = RegExp(r'\b_[A-Za-z]');
  static String? callbackDefaultCode(FormalParameterElement param) {
    final code = param.defaultValueCode;
    if (code == null || code.isEmpty || code == 'null' || _privateName.hasMatch(code)) return null;
    return code;
  }

  static String? defaultObjCode(FormalParameterElement param) {
    param = _defaultSource(param);
    if (param.defaultValueCode == null) {
      return null;
    }
    // Private refs are inlined whatever else the expression holds:
    // `const BorderRadius.all(Radius.circular(_borderRadius))` has both a dot
    // and a private name. An unresolved one returns null rather than pasting
    // `_foo` into Dart.
    return _inlinePrivateRefs(param, _qualifyDefault(param, param.defaultValueCode!));
  }

  /// The default of an optional non-nullable list, when it is not empty.
  ///
  /// An unset list used to arrive as `[]` whatever Flutter declared, which
  /// is right for `children` and wrong for `Magnifier.shadows` (one shadow by
  /// default). Null means "empty or none": the caller keeps passing `[]`.
  static final _emptyList = RegExp(r'^(const\s+)?(<[^>]*>\s*)?\[\s*\]$');
  static String? defaultListCode(FormalParameterElement param) {
    final code = defaultObjCode(param)?.trim();
    if (code == null || _emptyList.hasMatch(code)) return null;
    return code;
  }

  static String paramValue4JCallback(Types types, FormalParameterElement param) {
    final t = param.type;
    var value = escape4J(types, param);
    if (t is FunctionType) {
      return 'this::$value';
    }
    return value;
  }

  static String paramValue4JOptional(Types types, FormalParameterElement param) {
    // Forwarding "nothing set": null is the unset state of these params.
    if (defaultWhenUnset(param)) return 'null';
    if (param.isOptional) {
      var t = '';
      if (param.type.isDartCoreDouble) {
        t = 'OptionalDouble';
      }
      else if (param.type.isDartCoreInt) {
        t = 'OptionalInt';
      } else {
        t = 'Optional';
      }
      return '$t.empty()';
    } else {
      return paramValue4JBuilder(types, param);
    }
  }

  static String paramValue4JBuilder(Types types, FormalParameterElement param) {
    final value = _paramValue4JBuilder(types, param);
    final name = escape4J(types, param);
    // The Optional itself is null while unset: do not call into it.
    return defaultWhenUnset(param) && value != name ? '($name == null ? null : $value)' : value;
  }

  static String _paramValue4JBuilder(Types types, FormalParameterElement param) {
    // Mirror the unwrap done in [paramDef4JBuilder] so the `.map(NameI::build)`
    // callsite references the inner type's builder interface (`ColorI::build`)
    // rather than the wrapper's (`WidgetStatePropertyI::build`).
    final h = types.getHandler(param.type);
    if (h != null) {
      final unwrapped = h.unwrapParam(param);
      if (unwrapped != null) return paramValue4JBuilder(types, unwrapped);
    }
    final t = param.type;
    var value = escape4J(types, param);
    if (t is InterfaceType) {
      // if (namedType.isDartCoreList) {
      //   final arrayType = (namedType).typeArguments[0];
      //   return 'List<$arrayType>';
      // }
      // else if (namedType.isDartCoreObject) {
      //   return 'NativeObj';
      // }
      String? v;
      if (t.isDartCoreObject) {
        if (param.isOptional) {
          v = '$value.map(NativeObj.I::build)';
        } else {
          v = '$value.build()';
        }
      }
      else if (t.isDartCoreList) {
        final arrayType = t.typeArguments[0];
        if (!isPrimitive(arrayType)) {
          if (param.isOptional) {
            v = '$value.map(i -> i.stream().map(${arrayType.element!.name}I::build).collect(java.util.stream.Collectors.toList()))';
          } else {
            v = '$value.stream().map(${arrayType.element!.name}I::build).collect(java.util.stream.Collectors.toList())';
          }
        }
      }
      else if (!isPrimitive(t) && !t.isDartCoreList && !t.isDartCoreMap && t.element is! EnumElement) {
        if (param.isOptional) {
          v = '$value.map(${t.element.name}I::build)';
        } else {
          v = '$value.build()';
        }
      }
      if (v != null) {
        return v;
      }
    }
    return value;
  }

}

extension Case on String {
  firstUpper() => isEmpty ? "" : this[0].toUpperCase() + substring(1);
  firstLower() => isEmpty ? "" : this[0].toLowerCase() + substring(1);
}

/// Whether the param is a `{required T?}` named param — Dart-required *by name*
/// but null-allowed. `relaxFactoryParams` substitutes these with synthetic
/// optional-named params so widget-factory emitters (Java @Builder.Factory
/// signature, FFM factory, C typedef, Dart FFI adapter) wrap them as
/// `Optional<T>` and the C typedef treats them as nullable pointers — matching
/// Flutter's nullability 1:1 on the Java side (issue #44). variants_gen
/// consumes this predicate directly to decide which required-in-analyzer
/// params still need `.setter(sample)` chaining in the `_required` variant.
///
/// Positional-required params — even nullable ones like `Icon(this.icon, ...)`
/// or `Text(this.data, ...)` — stay raw so they remain leading @Builder.Parameter
/// positional args and don't collapse to a no-arg builder that would collide
/// with instance accessors of the same name (`Icon.icon()` static vs `IconData icon()` getter).
extension WrapPolicy on FormalParameterElement {
  bool get isOptionalOnSurface =>
      isOptional ||
      (isNamed && type.nullabilitySuffix == NullabilitySuffix.question);
}

/// Substitutes each `{required T?}` named param with a synthetic optional-named
/// counterpart (`{T? foo}`). Downstream code that keys on
/// [FormalParameterElement.isOptional] — Params ctor's `mandatory` / `wrap`
/// decisions, paramValue* helpers, FFI serialize strategies, FFM marshalers —
/// then treats the param as `Optional<T>` at the Java surface and as a nullable
/// pointer at the C/Dart FFI boundary without any per-caller flag plumbing.
///
/// Apply at each widget-factory entry point that feeds params into Params or
/// per-param iterators. Callback typedef processing (`addTypeDefs`) must NOT
/// call this — its params are wired through a Java `<...>Function<...>` that
/// receives the boxed value directly, and swapping them to nullable pointers
/// would break the FFM callback body (nullable `int?` in a callback arg has no
/// pointer-marshaller implementation).
List<FormalParameterElement> relaxFactoryParams(Iterable<FormalParameterElement> params) =>
    params.map((p) {
      if (!p.isRequiredNamed) return p;
      if (p.type.nullabilitySuffix != NullabilitySuffix.question) return p;
      return paramElement(p.callName, p.type, ParameterKind.NAMED);
    }).toList();
