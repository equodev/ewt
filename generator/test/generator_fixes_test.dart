// One group per generator fix, each on the Flutter class that showed the
// defect. The snapshot test only proves that today's output did not move; these
// say what the output has to be.

import 'package:analyzer/dart/element/element.dart';
import 'package:analyzer/dart/element/type.dart';
import 'package:analyzer/src/generated/utilities_dart.dart' show ParameterKind;
import 'package:generator/gen.dart';
import 'package:generator/types.dart';
import 'package:generator/emit/variants_gen.dart';
import 'package:test/test.dart';

import '../bin/generator.dart' show widgetsToGenerate;

Future<void> main() async {
  late Types types;
  late List<ClassElement> widgets;

  ClassElement cls(String name) => widgets.firstWhere((w) => w.name == name);
  WidgetGen generated(String name) => types.getGen(cls(name)) as WidgetGen..gen();
  String dartFactory(String name, String function) {
    final all = generated(name).genDartFactories();
    final start = all.indexOf(' $function(');
    return all.substring(start, all.indexOf('\n}', start));
  }

  setUpAll(() async {
    final (classes, _) = await widgetsToGenerate('test/fixtures/index_generator_fixes.dart');
    widgets = classes.toList();
    types = Types(widgets);
  });

  group('positional params of a factory (#102, #112)', () {
    test('the leading required params are positional', () {
      expect(
          Params.positionalNames(types, cls('TextSelectionToolbar').unnamedConstructor!.formalParameters),
          ['anchorAbove', 'anchorBelow']);
    });

    test('a required param after an optional one is not', () {
      // RadioGroup({super.key, this.groupValue, required this.onChanged, required this.child})
      expect(Params.positionalNames(types, cls('RadioGroup').unnamedConstructor!.formalParameters), isEmpty);
      // CupertinoDynamicColor.withBrightness({String? debugLabel, required color, required darkColor})
      final withBrightness =
          cls('CupertinoDynamicColor').constructors.firstWhere((c) => c.name == 'withBrightness');
      expect(Params.positionalNames(types, withBrightness.formalParameters), isEmpty);
    });

    test('an inlined constant passes such params as setters', () {
      final java = generated('CupertinoMenuDivider').genJavaClass();
      expect(java, contains('CupertinoDynamicColor.withBrightness().color('));
      expect(java, contains(').darkColor('));
    });
  });

  group('an unset callback whose default is private (#103)', () {
    test('is left out of the call when its return type cannot be null', () {
      final dart = dartFactory('TextSelectionToolbar', 'textSelectionToolbarTextSelectionToolbar');
      expect(dart, contains('final w = toolbarBuilder == ffi.nullptr'));
      // One call without the argument, one with it.
      expect('anchorAbove: '.allMatches(dart).length, 2);
      expect('toolbarBuilder: '.allMatches(dart).length, 1);
      expect(dart, isNot(contains('=> null')));
    });

    test('is left out too when it may return null, so Flutter builds its own', () {
      final dart = dartFactory('Scaffold', 'scaffoldScaffold');
      expect(dart, contains('bottomSheetScrimBuilder == ffi.nullptr'));
      expect('bottomSheetScrimBuilder: '.allMatches(dart).length, 1);
    });
  });

  group('a no-argument factory that shares its name with a getter (#101)', () {
    test('is named create<Name>, and the getter keeps the Flutter name', () {
      // Offstage({super.key, this.offstage = true, super.child})
      final java = generated('Offstage').genJavaClass();
      expect(java, contains('public static OffstageOffstageBuilder createOffstage() {'));
      expect(java, contains('public boolean offstage() {'));
      expect(java, isNot(contains('OffstageOffstageBuilder offstage()')));
    });

    test('keeps its name when the Java class has no such getter', () {
      // SizedBox has no `sizedBox` member.
      expect(generated('SizedBox').genJavaClass(), contains('SizedBoxSizedBoxBuilder sizedBox() {'));
      // LinearBorder.start() next to a Dart field `start` that gets no Java
      // getter: a Dart member of that name is not enough to rename.
      expect(generated('LinearBorder').genJavaClass(), contains('LinearBorderStartBuilder start() {'));
      expect(inClassFactoryName({'width'}, 'sizedBox', takesArguments: false), 'sizedBox');
    });

    test('keeps its name when it takes arguments: the signatures differ', () {
      expect(inClassFactoryName({'text'}, 'text', takesArguments: true), 'text');
      expect(inClassFactoryName({'text'}, 'text', takesArguments: false), 'createText');
    });
  });

  group('a const whose value only implements its declared type', () {
    test('its helper returns the class it builds', () {
      // static const Color _kDefaultTextColor = CupertinoDynamicColor.withBrightness(...);
      // CupertinoDynamicColor implements Color in Dart; in Java it is no Color.
      final java = generated('CupertinoMenuItem').genJavaClass();
      expect(java, contains('static CupertinoDynamicColor _kDefaultTextColor() {'));
      expect(java, isNot(contains('static Color _kDefaultTextColor() {')));
    });

    test('a const of its declared class keeps that type', () {
      // static const CupertinoDynamicColor kDefaultColor = CupertinoDynamicColor.withBrightness(...);
      expect(generated('CupertinoMenuDivider').genJavaClass(),
          contains('public static CupertinoDynamicColor kDefaultColor() {'));
      // static const int _kDefaultMaxLines = 2;
      expect(generated('CupertinoMenuItem').genJavaClass(), contains('static int _kDefaultMaxLines() {'));
    });
  });

  group('callbacks the variants sample (#117)', () {
    DartType paramType(String widget, String param) => cls(widget)
        .unnamedConstructor!
        .formalParameters
        .firstWhere((p) => p.name == param)
        .type;

    test('the generator rule decides: a builder that takes an Animation is supported', () {
      // Widget Function(BuildContext, int, Animation<double>), once off the
      // variants emitter's own allowlist.
      expect(types.supportsQuietly(paramType('AnimatedList', 'itemBuilder')), isTrue);
    });

    test('asking records no warn line and queues no type', () {
      final unsupported = Set.of(types.unsupportedTypes);
      final required = Set.of(types.requiredTypes);
      expect(types.supportsQuietly(paramType('AnimatedList', 'controller')), isFalse);
      expect(types.supportsQuietly(paramType('AnimatedList', 'itemBuilder')), isTrue);
      expect(types.unsupportedTypes, unsupported);
      expect(types.requiredTypes, required);
    });
  });

  group('a callback that returns a String Java may leave null', () {
    // What the Java upcall hands back to Flutter for a callback's return value.
    String returned(String widget, String param) {
      final callback = cls(widget)
          .unnamedConstructor!
          .formalParameters
          .firstWhere((p) => p.name == param)
          .type as FunctionType;
      return types.paramValue4FFM(
          types, paramElement('jFnRet', callback.returnType, ParameterKind.REQUIRED));
    }

    test('returns id 0, which Dart reads as null, for an object type that is nullable', () {
      // NullableIndexedWidgetBuilder: Widget? Function(BuildContext, int); null ends a
      // SliverList.builder. `: null` unboxed into the upcall's int and ended the JVM.
      final callback = cls('SliverList').getNamedConstructor('builder')!
          .formalParameters.firstWhere((p) => p.name == 'itemBuilder').type as FunctionType;
      expect(types.paramValue4FFM(types, paramElement('jFnRet', callback.returnType, ParameterKind.REQUIRED)),
          'jFnRet != null ? jFnRet.build().getId() : 0');
    });

    test('returns a null pointer for null when the type is String?', () {
      // FormFieldValidator<T>: String? Function(T?); null is the "valid" answer, and
      // arena.allocateFrom(null) throws inside the upcall, which ends the JVM.
      expect(returned('DropdownButtonFormField', 'validator'),
          'jFnRet == null ? MemorySegment.NULL : arena.allocateFrom(jFnRet)');
    });

    test('passes a String that cannot be null as is', () {
      // SemanticFormatterCallback: String Function(double)
      expect(returned('Slider', 'semanticFormatterCallback'), 'arena.allocateFrom(jFnRet)');
    });
  });

  group('a value typed by a type parameter (#115)', () {
    // Radio<T>({required T value, T? groupValue, ...}); DropdownMenuItem<T>({T? value, ...}).
    // The value Flutter compares (value == groupValue, item.value == the field's value) has
    // to be the object Java passed, and every widget of a group has to have the same T.
    test('reaches Flutter as the object Java passed, not the id or the pointer', () {
      final radio = dartFactory('Radio', 'radioRadio');
      expect(radio, contains('value: _widgetsMap[value]!,'));
      expect(radio, contains('groupValue: groupValue.objOrNul(),'));
      expect(dartFactory('DropdownMenuItem', 'dropdownMenuItemDropdownMenuItem'),
          contains('value: value.objOrNul(),'));
    });

    test('instantiates the class over Object, whatever Java passed', () {
      expect(dartFactory('Radio', 'radioRadio'), contains('final w = Radio<Object>('));
      expect(dartFactory('Radio', 'radioAdaptive'), contains('final w = Radio<Object>.adaptive('));
      expect(dartFactory('DropdownMenuItem', 'dropdownMenuItemDropdownMenuItem'),
          contains('final w = DropdownMenuItem<Object>('));
      // The group finds its radios by their exact type: both are over Object.
      expect(dartFactory('RadioGroup', 'radioGroupRadioGroup'), contains('final w = RadioGroup<Object>('));
    });

    test('a web list of items generic over it takes their type from the call', () {
      // `as DropdownMenuItem` makes a List<DropdownMenuItem<dynamic>>, which is not a
      // List<DropdownMenuItem<Object>>.
      expect(generated('DropdownButton').ctx.dartWebDecoders.toString(),
          contains("DropdownButton<Object>(items: ((p['items'] as List?) ?? const [])"
              ".map((e) => decodeEwtNode(e as Map<String,dynamic>) as DropdownMenuItem).toList().cast(),"));
    });

    test('crosses the web transport as a node', () {
      final radio = generated('Radio');
      expect(radio.ctx.javaSerializer.toString(), contains('p.put("value", node(value));'));
      expect(radio.ctx.javaSerializer.toString(),
          contains('groupValue.ifPresent(v -> p.put("groupValue", node(v)));'));
      final web = radio.ctx.dartWebDecoders.toString();
      expect(web, contains("Radio<Object>(value: decodeEwtNode(p['value'] as Map<String,dynamic>)!,"));
      expect(web,
          contains("groupValue: p['groupValue'] == null ? null : decodeEwtNode(p['groupValue'] as Map<String,dynamic>),"));
    });
  });

  group('a variant sample for a class EWT generates', () {
    VariantsEmitter emitter() => VariantsEmitter(widgets, (params) => Params.positionalNames(types, params),
        (c) => (types.getGen(c) as WidgetGen).javaGetterNames(), types.supportsQuietly);

    test('of an abstract class is one of its generated subclasses', () {
      // FocusTraversalOrder(FocusOrder order, ...) had no variant: FocusOrder is abstract.
      expect(emitter().sampleReturnFor(cls('FocusOrder').thisType),
          'NumericFocusOrder.numericFocusOrder(1.0).build()');
    });

    test('passes a callback that may return null', () {
      // CallbackAction<T extends Intent>({required Object? Function(T) onInvoke}), generic over
      // its own type parameter.
      expect(emitter().sampleReturnFor(cls('CallbackAction').thisType),
          'CallbackAction.callbackAction((_a0) -> null).build()');
    });
  });

  group('a constant of a type Java has no class for', () {
    test('is not emitted', () {
      // WidgetsApp._defaultShortcuts is a Map<ShortcutActivator, Intent>.
      expect(generated('WidgetsApp').genJavaClass(), isNot(contains('_defaultShortcuts')));
    });
  });

  group('the variants registry (#124)', () {
    // One Stream.of with every variant passed the JVM's 64 KB limit on a method's code.
    test('spreads its entries over methods of a bounded size, in their order', () {
      final java = VariantsEmitter.chunkedStream('allVariants', ['a', 'b', 'c', 'd', 'e'], chunk: 2);
      expect(java, contains('return Stream.<Stream<Arguments>>of(allVariants0(), allVariants1(), allVariants2())'
          '.flatMap(s -> s);'));
      expect(java, contains('private static Stream<Arguments> allVariants0() {\n    return Stream.of(\n'
          '        a,\n        b\n    );'));
      expect(java, contains('private static Stream<Arguments> allVariants2() {\n    return Stream.of(\n'
          '        e\n    );'));
      expect(java, isNot(contains('allVariants3')));
    });
  });

  group('a String a method returns', () {
    // The Dart side returns a C string; the FFM side threw "java-11 split v1 gap" instead of
    // reading it (EwtValue.text(), Navigator.restorablePushNamed).
    test('is read on the FFM side', () {
      final ffm = generated('Navigator').ctx.javaFactories.toString();
      expect(ffm, contains('return memToStr(WidgetFactories.NavigatorSt.restorablePushNamed.invoke(fn, '));
      expect(ffm, isNot(contains('java-11 split v1 gap')));
    });
  });

  group('a nullable param with a Flutter default (#119)', () {
    test('a non-nullable param with a default keeps its plain reader', () {
      // Offstage({this.offstage = true}): Java cannot ask for null here, so two states are enough.
      final dart = dartFactory('Offstage', 'offstageOffstage');
      expect(dart, contains('offstage.boolOr(true)'));
      expect(dart, isNot(contains('isUnset')));
    });

    test('is a three-state param only on a constructor, for a nullable type with a default', () {
      final rotate = cls('Transform').constructors.firstWhere((c) => c.name == 'rotate');
      FormalParameterElement p(String name) => rotate.formalParameters.firstWhere((p) => p.name == name);
      expect(Params.defaultWhenUnset(p('alignment')), isTrue); // AlignmentGeometry? = Alignment.center
      expect(Params.defaultWhenUnset(p('origin')), isFalse); // Offset?, no default
      expect(Params.defaultWhenUnset(p('transformHitTests')), isFalse); // bool = true, not nullable
      expect(Params.unsetDefaultCode(p('alignment')), 'Alignment.center');
    });

    test('the Dart factory, the Java factory and the web decoder each carry the three states', () {
      final gen = generated('Transform');
      final dart = gen.genDartFactories();
      expect(dart, contains(
          'alignment: (alignment.isUnset ? Alignment.center : alignment.isExplicitNull ? null : alignment.objOrNul())'));
      final java = gen.genJavaClass();
      expect(java, contains('@dev.equo.ewt.util.DefaultWhenUnset Optional<AlignmentGeometryI> alignment'));
      expect(java, contains('(alignment == null ? null : alignment.map(AlignmentGeometryI::build))'));
    });

    test('MaterialApp.title stays with the host on web, and gets its default natively', () {
      // WidgetsApp leaves <title> alone on web for a null title; '' would blank the host page's tab.
      final gen = generated('MaterialApp');
      expect(gen.genDartFactories(), contains("title: (title.isUnset ? '' : title.isExplicitNull ? null : title.strOrNul())"));
      final web = gen.ctx.dartWebDecoders.toString();
      expect(web, contains("title: p['title'] as String?,"));
      expect(web, isNot(contains("p.containsKey('title')")));
      // Another param of the same constructor still gets its default on web.
      expect(web, contains("p.containsKey('themeMode')"));
    });

    test('a default private to Flutter is left out of the call when unset', () {
      // FloatingActionButton({this.heroTag = const _DefaultHeroTag()})
      final heroTag = cls('FloatingActionButton')
          .unnamedConstructor!
          .formalParameters
          .firstWhere((p) => p.name == 'heroTag');
      expect(Params.defaultWhenUnset(heroTag), isTrue);
      expect(Params.unsetDefaultCode(heroTag), isNull);
      final dart = dartFactory('FloatingActionButton', 'floatingActionButtonFloatingActionButton');
      expect(dart, contains('final w = heroTag == ffi.nullptr'));
      expect(dart, contains('heroTag: (heroTag.isExplicitNull ? null : heroTag.objOrNul())'));
      expect('heroTag: '.allMatches(dart).length, 1);
    });
  });

  group('enum constants (#116)', () {
    test('a trailing private constant is not offered to Java', () {
      final sensitivity = cls('SensitiveContent')
          .unnamedConstructor!
          .formalParameters
          .firstWhere((p) => p.name == 'sensitivity')
          .type
          .element as EnumElement;
      final java = EnumGen(types, sensitivity).genJavaClass();
      expect(java, contains('autoSensitive, sensitive, notSensitive'));
      expect(java, isNot(contains('_unknown')));
    });
  });
}
