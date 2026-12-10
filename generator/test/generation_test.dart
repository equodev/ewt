// Coverage for the code generator (gen.dart). These tests lock in the current
// shape of the Java / Dart / C emission for a small hand-picked set of Flutter
// widgets. When the generator's intentional output changes, update the
// assertions here — treating them as goldens for the pieces most likely to
// silently regress.
//
// Landmines from feedback_ewt_generator_landmines.md that DO live on main
// today are covered here; landmines that live only on feat/add-standard-new-widgets
// (private-refs recursion gap, abstract-factory allowlist, T→T? widening in
// dart lambdas, raw build() return type) will be picked up on that branch.

import 'package:analyzer/dart/element/element.dart';
import 'package:test/test.dart';

import '../bin/generator.dart' show widgetsToGenerate, getSdkPath;
import 'package:generator/gen.dart';
import 'package:generator/types.dart';

Future<void> main() async {
  const indexFile = 'test/fixtures/index_min.dart';

  late List<ClassElement> widgets;
  late Types types;
  setUpAll(() async {
    final (classes, _) = await widgetsToGenerate(indexFile);
    widgets = classes.toList();
    // Types() drops the first widget (which becomes widgetElement) — match the
    // slicing the real generator does in Generation's constructor.
    types = Types(widgets);
  });

  test('SDK path resolves under a flutter cache', () {
    final sdk = getSdkPath();
    expect(sdk, endsWith('bin/cache/dart-sdk'));
    expect(sdk, contains('flutter'));
  });

  test('widgetsToGenerate returns the classes declared in the index', () {
    // First declaration in index_min.dart is `w.Widget? widget;` — that's the
    // sentinel Types uses as its `widgetElement` and is skipped by Generation.
    expect(widgets.map((w) => w.name),
        containsAll(['Widget', 'Text', 'Center', 'Icon', 'Padding', 'Icons']));
  });

  group('WidgetGen — Text', () {
    late ClassElement textClass;
    late WidgetGen gen;
    late String java;

    setUpAll(() {
      textClass = widgets.firstWhere((w) => w.name == 'Text');
      gen = WidgetGen(types, textClass)..gen();
      java = gen.genJavaClass();
    });

    test('emits a StatelessWidget-derived Java class in the correct package', () {
      expect(java, contains('package dev.equo.ewt;'));
      expect(java, contains('public class Text extends StatelessWidget'));
    });

    test('Text.text factory is wired to the immutables builder', () {
      // Text has two public constructors — the primary one takes `String data`
      // as its @Builder.Parameter. The factory name and static entry point are
      // the pair that keeps EWT.Text("hi") compiling.
      expect(java, contains('@Builder.Factory'));
      expect(java, contains('String data'));
      expect(java, contains('public static TextTextBuilder text(String data)'));
    });

    test('Text.rich factory takes an InlineSpan (via its I interface) as its @Builder.Parameter', () {
      // InlineSpan is abstract, so the generator exposes it through the
      // synthesized `InlineSpanI` interface — TextSpan then extends both.
      expect(java,
          contains('public static TextRichBuilder rich(InlineSpanI textSpan)'));
    });

    test('Dart factory wiring generates a _setupText and text/rich hooks', () {
      final dart = gen.genDartFactories();
      expect(dart, contains('_setupText(WidgetFactories f)'));
      expect(dart, contains('f.text.text = ffi.Pointer.fromFunction'));
      expect(dart, contains('f.text.rich = ffi.Pointer.fromFunction'));
    });
  });

  group('EnumGen', () {
    test('emits a Java enum with one entry per Dart value', () {
      // TextWidthBasis is a small closed enum reachable from Text — perfect for
      // a smoke test that doesn't need to change every time we add widgets.
      final textClass = widgets.firstWhere((w) => w.name == 'Text');
      final field = textClass.getField('textWidthBasis')!;
      final enumType = field.type.element as EnumElement;

      final java = (EnumGen(types, enumType)..gen()).genJavaClass();

      expect(java, contains('package dev.equo.ewt;'));
      expect(java, contains('public enum TextWidthBasis'));
      expect(java, contains('parent'));
      expect(java, contains('longestLine'));
    });
  });

  group('Params.defaultObjCode', () {
    // Landmine #5 from feedback_ewt_generator_landmines.md:
    // "defaultDoubleCode / defaultObjCode must return null when a private ref
    //  can't be resolved. Previously fell through and pasted `_privateName`
    //  into Dart source." — verified indirectly here by checking that params
    //  with no defaultValueCode (i.e. required or nullable-with-no-default)
    //  return null instead of throwing.
    test('returns null when the param has no default value code', () {
      final textClass = widgets.firstWhere((w) => w.name == 'Text');
      final textCtor = textClass.constructors.firstWhere(
          (c) => c.formalParameters.any((p) => p.name == 'data'));
      final data = textCtor.formalParameters.firstWhere((p) => p.name == 'data');

      // `data` is a required positional String — no default value.
      expect(data.defaultValueCode, isNull);
      expect(Params.defaultObjCode(data), isNull);
    });
  });

  group('WidgetGen — Center (no-arg factory, optional child)', () {
    late WidgetGen gen;
    late String java;

    setUpAll(() {
      final cls = widgets.firstWhere((w) => w.name == 'Center');
      gen = WidgetGen(types, cls)..gen();
      java = gen.genJavaClass();
    });

    test('no @Builder.Parameter — all params are optional', () {
      // Center has no required positional param, so all factory args are
      // Optional/OptionalDouble. @Builder.Parameter must NOT appear.
      expect(java, isNot(contains('@Builder.Parameter')));
    });

    test('center() static factory takes no arguments', () {
      expect(java, contains('public static CenterCenterBuilder center()'));
    });

    test('child param is typed as Optional<WidgetI>', () {
      // Widget is abstract — generator always exposes child via the I interface
      // so any builder (not just a built Widget) can be passed.
      expect(java, contains('Optional<WidgetI> child'));
    });

    test('Dart factory wiring emits _setupCenter and center hook', () {
      final dart = gen.genDartFactories();
      expect(dart, contains('_setupCenter('));
      // The Dart struct field strips the class prefix: centerCenter → center.
      expect(dart, contains('f.center.center = ffi.Pointer.fromFunction'));
    });
  });

  group('WidgetGen — Padding (required named param → @Builder.Parameter)', () {
    late WidgetGen gen;
    late String java;

    setUpAll(() {
      final cls = widgets.firstWhere((w) => w.name == 'Padding');
      gen = WidgetGen(types, cls)..gen();
      java = gen.genJavaClass();
    });

    test('required named param becomes @Builder.Parameter with I interface', () {
      // `padding: required EdgeInsetsGeometry` — generator promotes it to
      // @Builder.Parameter and uses the I interface so builders are accepted.
      expect(java, contains('@Builder.Parameter EdgeInsetsGeometryI padding'));
    });

    test('padding() static factory takes the required param', () {
      expect(java, contains('public static PaddingPaddingBuilder padding(EdgeInsetsGeometryI padding)'));
    });

    test('child is typed as Optional<WidgetI>', () {
      expect(java, contains('Optional<WidgetI> child'));
    });

    test('Dart factory wiring emits _setupPadding', () {
      final dart = gen.genDartFactories();
      expect(dart, contains('_setupPadding('));
      // Field strips class prefix: paddingPadding → padding.
      expect(dart, contains('f.padding.padding = ffi.Pointer.fromFunction'));
    });
  });

  group('WidgetGen — Icon (required positional param + accessor web branch)', () {
    late WidgetGen gen;
    late String java;

    setUpAll(() {
      final cls = widgets.firstWhere((w) => w.name == 'Icon');
      gen = WidgetGen(types, cls)..gen();
      java = gen.genJavaClass();
    });

    test('required positional IconData becomes @Builder.Parameter with I interface', () {
      expect(java, contains('@Builder.Parameter IconDataI icon'));
    });

    test('icon() static factory takes the IconDataI param', () {
      expect(java, contains('public static IconIconBuilder icon(IconDataI icon)'));
    });

    test('optional double params use OptionalDouble', () {
      expect(java, contains('OptionalDouble size'));
    });

    test('optional String param uses Optional<String>', () {
      // Scalar types like String are not wrapped in I interface — they pass through as-is.
      expect(java, contains('Optional<String> semanticLabel'));
    });

    test('Dart factory wiring emits _setupIcon and icon hook', () {
      final dart = gen.genDartFactories();
      expect(dart, contains('_setupIcon('));
      // Field strips class prefix: iconIcon → icon.
      expect(dart, contains('f.icon.icon = ffi.Pointer.fromFunction'));
    });
  });

  group('WidgetGen — Column (List<WidgetI> children)', () {
    late WidgetGen gen;
    late String java;

    setUpAll(() {
      final cls = widgets.firstWhere((w) => w.name == 'Column');
      gen = WidgetGen(types, cls)..gen();
      java = gen.genJavaClass();
    });

    test('children param is Optional<List<WidgetI>>', () {
      // Multi-child widgets receive a list; each element uses the I interface
      // so builders — not just built widgets — can be passed inline.
      expect(java, contains('Optional<List<WidgetI>> children'));
    });

    test('no @Builder.Parameter — column() factory takes no args', () {
      expect(java, isNot(contains('@Builder.Parameter')));
      expect(java, contains('public static ColumnColumnBuilder column()'));
    });

    test('children list is mapped through WidgetI::build when forwarded', () {
      // Forwarding must call .build() on each element so the native/serializing
      // factory receives concrete Widget IDs, not builders. java-11 split: the
      // terminal is Collectors.toList() (Stream.toList() is Java 16+).
      expect(java, contains('i.stream().map(WidgetI::build).collect(java.util.stream.Collectors.toList())'));
    });

    test('Dart factory wiring emits _setupColumn and column hook', () {
      final dart = gen.genDartFactories();
      expect(dart, contains('_setupColumn('));
      // Field strips class prefix: columnColumn → column.
      expect(dart, contains('f.column.column = ffi.Pointer.fromFunction'));
    });
  });

  group('WidgetGen — GestureDetector (optional Runnable callbacks + ptrHolder)', () {
    late WidgetGen gen;
    late String java;
    late String factories;

    setUpAll(() {
      final cls = widgets.firstWhere((w) => w.name == 'GestureDetector');
      gen = WidgetGen(types, cls)..gen();
      java = gen.genJavaClass();
      factories = gen.ctx.javaFactories.toString();
    });

    test('void Function() callbacks become Optional<Runnable>', () {
      // `onTap: GestureTapCallback?` (= void Function()?) — generator maps
      // zero-arg Dart callbacks to Java Runnable wrapped in Optional.
      expect(java, contains('Optional<Runnable> onTap'));
    });

    test('no @Builder.Parameter — gestureDetector() factory takes no args', () {
      expect(java, isNot(contains('@Builder.Parameter')));
      expect(java, contains('public static GestureDetectorGestureDetectorBuilder gestureDetector()'));
    });

    test('optional callbacks use ptrHolder to avoid SIGSEGV on null function pointers', () {
      // Regression: before commit 416223b, optional callbacks were passed
      // without ptrHolder, causing a SIGSEGV when the Flutter C bridge tried
      // to dereference a null ffi.Pointer. Every optional callback call site
      // must use the `ptrHolder(ptr…Fn(…)) : MemorySegment.NULL` ternary.
      expect(factories, contains('ptrHolder(ptrGestureTapCallbackFn(onTap.get()))'));
      expect(factories, contains('MemorySegment.NULL'));
    });

    test('Dart factory wiring emits _setupGestureDetector', () {
      final dart = gen.genDartFactories();
      expect(dart, contains('_setupGestureDetector('));
      expect(dart, contains('f.gestureDetector.gestureDetector = ffi.Pointer.fromFunction'));
    });
  });

  group('ObjSt layout — a subclass struct starts with its Java superclass struct', () {
    // A Java widget class inherits its superclass's read-back getters, and
    // each of those reads the widget's own native struct at the superclass
    // struct's offsets (`Column.mainAxisAlignment()` runs
    // `Flex_readBack_mainAxisAlignment` on a ColumnObjSt). That is only sound
    // while the subclass struct begins with the superclass struct's members,
    // in the same order and with the same C types.
    List<String> structMembers(ClassElement cls) {
      final gen = types.getGen(cls) as WidgetGen..gen();
      final struct = RegExp(r'typedef struct \{\n(.*?)\} \w+;', dotAll: true)
          .firstMatch(gen.ctx.objectsHFile.toString())!;
      return struct.group(1)!.trim().split('\n').map((l) => l.trim()).toList();
    }

    for (final name in ['Column', 'Center']) {
      test('$name extends its superclass layout', () {
        final cls = widgets.firstWhere((w) => w.name == name);
        final superclass = cls.supertype!.element as ClassElement;
        final own = structMembers(cls);
        final inherited = structMembers(superclass);

        expect(inherited.length, greaterThan(1),
            reason: '${superclass.name} must expose read-back fields for this to test anything');
        expect(own.take(inherited.length), inherited);
      });
    }

    test('Column populates the inherited members from the widget', () {
      final cls = widgets.firstWhere((w) => w.name == 'Column');
      final dart = (types.getGen(cls) as WidgetGen..gen()).genDartFactories();
      expect(dart, contains('stObj.mainAxisAlignment = w.mainAxisAlignment.index;'));
    });
  });

  group('Web decoder — Animation params', () {
    late List<ClassElement> animWidgets;
    late Types animTypes;
    String webDecoders(String name) {
      final cls = animWidgets.firstWhere((w) => w.name == name);
      return (WidgetGen(animTypes, cls)..gen()).ctx.dartWebDecoders.toString();
    }

    setUpAll(() async {
      final (classes, _) = await widgetsToGenerate('test/fixtures/index_web_animation.dart');
      animWidgets = classes.toList();
      animTypes = Types(animWidgets);
    });

    test('an optional Animation param leaves the widget web-decodable', () {
      // CircularProgressIndicator.valueColor (Animation<Color?>?) used to keep the
      // whole widget off the web: its client logged "no decoder for factory
      // circularProgressIndicatorCircularProgressIndicator" and drew nothing.
      final web = webDecoders('CircularProgressIndicator');
      expect(web, contains("'circularProgressIndicatorCircularProgressIndicator': (p) => CircularProgressIndicator("));
      expect(web, contains("'circularProgressIndicatorAdaptive': (p) => CircularProgressIndicator.adaptive("));
    });

    test('the optional Animation is cast to its own type arguments', () {
      // `as Animation` would be Animation<dynamic>, which the valueColor param does not accept.
      expect(webDecoders('CircularProgressIndicator'),
          contains("valueColor: p['valueColor'] == null ? null : "
              "decodeEwtNode(p['valueColor'] as Map<String,dynamic>) as Animation<Color?>,"));
    });

    test('a required Animation still has no generated decoder', () {
      // FadeTransition's decoder is hand-maintained in gen.dart; a generated one would be a
      // duplicate key in webFactories.
      expect(webDecoders('FadeTransition'), isNot(contains("'fadeTransitionFadeTransition'")));
    });
  });

  group('Web wiring — pointer-event callbacks', () {
    late List<ClassElement> pointerWidgets;
    late Types pointerTypes;
    WidgetGen genFor(String name) {
      final cls = pointerWidgets.firstWhere((w) => w.name == name);
      return WidgetGen(pointerTypes, cls)..gen();
    }

    setUpAll(() async {
      final (classes, _) = await widgetsToGenerate('test/fixtures/index_web_pointer.dart');
      pointerWidgets = classes.toList();
      pointerTypes = Types(pointerWidgets);
    });

    test('InkWell.onHover, a ValueChanged<bool>, is wired on both sides', () {
      final gen = genFor('InkWell');
      expect(gen.ctx.dartWebDecoders.toString(), contains("onHover: ewtWireValueCallback(p['onHover'])"));
      expect(gen.ctx.javaSerializer.toString(), contains('callbacks.put(__cb_onHover'));
    });

    for (final key in ['onEnter', 'onExit', 'onHover']) {
      test('MouseRegion.$key decodes to a closure that reaches the callback sink', () {
        final web = genFor('MouseRegion').ctx.dartWebDecoders.toString();
        expect(web, contains("'mouseRegionMouseRegion': (p) => MouseRegion("));
        expect(web, isNot(contains('$key: ([Object? a, Object? b, Object? c]) {}')));
        expect(web, contains("p['$key']"));
      });

      test('MouseRegion.$key keeps its Java handler under the id it sends', () {
        final java = genFor('MouseRegion').ctx.javaSerializer.toString();
        expect(java, contains('p.put("$key", __cb_$key)'));
        expect(java, contains('callbacks.put(__cb_$key'));
      });
    }

    test('every pointer factory a site calls is emitted, overriding each PointerEvent getter', () {
      final java = genFor('MouseRegion').ctx.javaSerializer.toString();
      final events = webPointerEventsJava(pointerTypes.webPointerEvents,
          pointerWidgets.firstWhere((w) => w.name == 'PointerEventMethods'));
      final called = RegExp(r'EwtWebPointerEvents\.(\w+)\(v\)').allMatches(java).map((m) => m[1]!).toSet();
      expect(called, {'pointerEnterEvent', 'pointerExitEvent', 'pointerHoverEvent'});
      for (final f in called) {
        expect(events, contains(' $f(Object payload)'));
      }
      for (final g in ['position', 'delta', 'pointer', 'buttons', 'down', 'pressure', 'distance', 'size']) {
        expect(RegExp('@Override public \\w+ $g\\(\\) \\{ return f\\.\\w+\\("$g"\\); \\}').allMatches(events).length,
            called.length, reason: g);
      }
    });
  });

  // No top-level Generation.gen() smoke test: gen() calls WidgetGen.write()
  // via processWidget, which writes directly to ../ewt.api/src/main/java/…
  // regardless of which fixture drives it. Running it here rewrote the real
  // tracked Java sources with partial output. Restore this test only after
  // gen.dart grows a way to redirect (or suppress) those writes.
}
