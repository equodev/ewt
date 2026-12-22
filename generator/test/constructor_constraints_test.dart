// The constraints read here decide which optional params the variant emitter
// sets. Getting one wrong produces a widget Flutter rejects in debug and
// crashes on in release, so each recognized assert shape is pinned against
// the real Flutter constructor that uses it.

import 'package:analyzer/dart/element/element.dart';
import 'package:generator/constructor_constraints.dart';
import 'package:test/test.dart';

import '../bin/generator.dart' show widgetsToGenerate;

Future<void> main() async {
  late List<ClassElement> widgets;
  setUpAll(() async {
    final (classes, _) = await widgetsToGenerate('test/fixtures/index_constraints.dart');
    widgets = classes.toList();
  });

  List<String> groupsOf(String className, [String constructor = 'new']) {
    final cls = widgets.firstWhere((w) => w.name == className);
    final ctor = cls.constructors.firstWhere((c) => c.name == constructor);
    return paramGroupsOf(ctor).map((g) => g.toString()).toList();
  }

  test('`(a == null) != (b == null)` is exactly one', () {
    expect(groupsOf('Tooltip'), contains('exactly one of message/richMessage'));
  });

  test('`(a != null && b == null) || (a == null && b != null)` is exactly one', () {
    expect(groupsOf('ReorderableList'), contains('exactly one of onReorderItem/onReorder'));
  });

  test('`a != null || b != null || c != null` is at least one', () {
    expect(groupsOf('Tab'), contains('at least one of text/child/icon'));
  });

  test('`a == null || b == null` is at most one', () {
    expect(groupsOf('Tab'), contains('at most one of text/child'));
  });

  test('both constraints of a constructor are read', () {
    expect(
        groupsOf('BackdropFilter'),
        containsAll([
          'at least one of filter/filterConfig',
          'at most one of filter/filterConfig',
        ]));
  });

  test('`a == null || (b ?? c ?? …) == null` is one param excluding the rest', () {
    expect(groupsOf('CardTheme'),
        contains('data excludes clipBehavior/color/surfaceTintColor/shadowColor/elevation/margin/shape'));
  });

  test('a constructor with no such assert has no groups', () {
    expect(groupsOf('Center'), isEmpty);
  });

  // storesArgument decides which getters the native render suite checks
  // against the value a variant passed. Saying "stored" for a param the
  // constructor changes makes a correct widget fail; saying "not stored" for
  // one it keeps silently drops the check.
  group('storesArgument', () {
    bool stores(String className, String param, [String constructor = 'new']) {
      final cls = widgets.firstWhere((w) => w.name == className);
      final ctor = cls.constructors.firstWhere((c) => c.name == constructor);
      return storesArgument(ctor, ctor.formalParameters.firstWhere((p) => p.name == param));
    }

    test('`super.x` that reaches a `this.x`', () {
      expect(stores('Center', 'widthFactor'), isTrue);
    });

    test('`_x = x`, the private field behind the getter', () {
      expect(stores('CardTheme', 'color'), isTrue);
    });

    test('a redirecting factory whose target stores it', () {
      expect(stores('AlertDialog', 'title', 'adaptive'), isTrue);
    });

    test('a factory body that passes it on to its own class', () {
      expect(stores('Positioned', 'width', 'directional'), isTrue);
    });

    test('not when the factory body turns it into another param', () {
      expect(stores('Positioned', 'start', 'directional'), isFalse);
    });

    test('not when the initializer transforms it', () {
      // debugLabel = kReleaseMode ? null : debugLabel
      expect(stores('TapRegion', 'debugLabel'), isFalse);
    });

    test('not when it goes to something other than the field', () {
      // `enabled` configures the inner text field; FormField.enabled is not set.
      expect(stores('CupertinoTextFormFieldRow', 'enabled'), isFalse);
    });
  });
}
