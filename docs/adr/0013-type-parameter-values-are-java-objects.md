# A value typed by a type parameter is the object Java made, and `EwtValue` is the plain one

Some Flutter params are typed by the widget's own type parameter: `Radio<T>.value` and `groupValue`, `DropdownMenuItem<T>.value`, `DropdownButtonFormField<T>.initialValue`, `PopupMenuItem<T>.value`, `Draggable<T>.data`, `RadioGroup<T>.groupValue`. Flutter compares them with `==` to decide which radio is checked, which item is selected, and whether a form field's initial value changed. Until now the generated Dart factory passed them through undecoded: a required one as the int id, an optional one as a pointer to the id, allocated again on every call. Nothing was equal to anything, so a `DropdownButtonFormField` was reset to its initial value on every rebuild, and a `Radio` built from Java never found its `RadioGroup` (issue #115).

We chose to decode such a param into the object Java made (`_widgetsMap[id]`), on both transports, and to instantiate every class that takes one over `Object` (or the type parameter's bound), so that a group and its members agree on `T`. Java still passes any `NativeObj`. For the common case, a value that only names a choice, EWT adds its own class `EwtValue` (in `widgets_ext`). It holds a `String`, and two of them are equal when their text is: Java builds its widgets again on every build, and the value a rebuild passes has to equal the one Flutter kept. `text()` reads it in Java, also when Flutter hands the value back through a callback.

- **Status**: accepted
- **Date**: 2026-12-22
- **Deciders**: Equo EWT team

## Considered Options

| Option | Outcome |
|--------|---------|
| Decode the id only (`_widgetsMap[id]`) | Not enough: the object is new on every Java build, and Flutter's classes compare by identity unless they override `==` |
| Keep the object between builds (by key or id) | Rejected: Java values have no identity that lasts across builds, and the build scope frees what a build made |
| A Java-side wrapper of a Java object, compared by Java `equals` | Rejected: Flutter compares on the Dart side, in the middle of its own build, without calling Java |
| A Dart class with value equality, built from Java | **Chosen** (`EwtValue`) |
| Let Dart infer `T` | Rejected: it infers the decoded argument's static type, so a `RadioGroup` and its `Radio`s could disagree |

## Consequences

- Any EWT object with value equality also works as a value (`Color`, `Offset`, `Duration`); widgets compare by identity, so a widget used as a value only matches itself within one build.
- `EwtValue` holds a String only. A choice that needs more is encoded in the text, or gets its own value class later.
- On the web transport these params are recorded as nodes and decoded with `decodeEwtNode`, like any other object.
- A method that returns a `String` (`EwtValue.text()`, `Navigator.restorablePushNamed`) now reads it on the FFM side. It used to throw.
