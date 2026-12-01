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

  test('a constructor with no such assert has no groups', () {
    expect(groupsOf('Center'), isEmpty);
  });
}
