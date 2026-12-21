---
name: add-widget
description: Use when exposing a Flutter widget or value class to Java in EWT through generation_index.dart, when a widget added there is missing from EWT.java or fails its native render variants, or when a widget has to be deferred.
---

# Add a Widget to EWT

A widget is added when Java can build it, the web transport can serialize it and
Flutter renders every variant of it. The index line is the start, not the proof.

Anything that needs a change under `generator/lib/` besides
`generation_index.dart` is `modify-generator`, not this skill.

## 1. Read its row in the gap report

`generator/build/gap_report.md` (written by every generator run) says what the
widget needs first, which optional params it will lose, and whether it was left
out on purpose. Check `docs/gen_structure.md` §4 too. Dependencies go in before
the widget.

## 2. Declare it and regenerate

In `generator/lib/generation_index.dart`, one nullable field per class (its name
is free; the Java factory takes the class's). The report prints the exact line.

```dart
m.Card? card;   // EWT.Card(...)   w. widgets   m. material   c. cupertino
```

```bash
rm -f generator/build/pregeneration_index.dart.ts   # or *ObjSt symbols go missing
JAVA_HOME=~/bin/jdk-22 ./gradlew :generator:generator
```

`flutter --version` must be the one in CLAUDE.md's Toolchain table: another
version rewrites committed files that have nothing to do with your widget.

## 3. Read what came out

- `EWT.java` has `public static … <Widget>(` or `<Widget>_<ctor>(`. Without one
  it is a *shell*: a class nobody can build, which the coverage count still ticks.
- Java can call it: for every required argument of that factory, `EWT.java` has
  a factory for the type or for a subclass of it (primitives, `String`, enums,
  callbacks and widgets always do; `AnimationController` is an
  `Animation<Double>`, and only of doubles). Otherwise it compiles and nobody
  can use it: defer.
- `support/variants/<Widget>Variants.java` exists. If not, the report's
  "Variants coverage" names the type with no sample. Add the sample
  (`modify-generator`, `type_samples.dart`) or defer: a widget that never
  rendered is not added.
- `git status`: every modified file that already existed is explained by your
  widget. A builder of another widget changing means a shape or type now matches
  more than you meant.
- The report again: your gap is gone, no shell is new.

## 4. Build

```bash
JAVA_HOME=~/bin/jdk-22 ./gradlew :ewt.api:jar -PuseLocal=true
```

Separate call: chained to the generator task, Gradle rejects the undeclared
dependency. When javac or Dart rejects emitted code, see
[troubleshooting.md](troubleshooting.md).

## 5. Catalog entry (web transport)

One line per class in
`ewt.api/src/test/java/dev/equo/ewt/support/WidgetBuilderCatalog.java`:
`mountableWidgets()` for widgets, `nativeObjValues()` for value classes, with the
minimum required arguments.

```java
w("opacity", () -> Opacity(0.5).build()),
```

```bash
JAVA_HOME=~/bin/jdk-22 ./gradlew :ewt.api:test --tests dev.equo.ewt.WidgetBuilderSerializationTest
```

## 6. Native render (Linux)

```bash
EWT_VARIANT_FILTER='Opacity|Offstage' JAVA_HOME=~/bin/jdk-22 ./gradlew :ewt.api:test -DrunNativeTests=1 \
    --tests dev.equo.ewt.WidgetNativeRenderTest --no-daemon
```

The filter is a regex matched against the whole widget name; a filter that
matches nothing fails. Needs an X display (prefix `xvfb-run -a` if installed).
`docs/native-tests.md` explains the harness.

Every variant of your widget passes; failures of other widgets only matter if
you touched what they use. The run also reports each widget that has no
variant as a skipped `<Widget>/no variant` test, with the reason on stderr.
Your widget among them means it got no variant at all, which fails this step:
the reason (often a type with no sample) is what to fix. These runs are release builds: Dart asserts are
stripped, and `_callbackWired` proves a callback is accepted, not called.

## 7. Commit, then the generator tests

```bash
(cd generator && dart run tool/update_snapshots.dart)
git add <index, catalog, snapshots, every tracked output> && git commit
(cd generator && dart test)
```

In that order: `snapshot_test` compares the tracked outputs with git, so it is
red until they are committed. If it is red on anything else, fix and amend.
Snapshot changes must be proportional to your widget. `docs/coverage.md` is CI's.

## When it doesn't fit

Remove its index line and, by hand, the files it generated (the generator never
deletes). Then both:

1. A section `### \`<Widget>\`` in `docs/gen_structure.md` §4: the specific gap
   and the work that closes it. The gap report reads these headings and stops
   ranking the widget. Deferrals live there, not in index comments.
2. An issue, if none exists (`glab issue list --search "<Type>"`):

```bash
glab issue create --title "gap(<Type>): <what it blocks>" --label needs-generator-work \
  --description "<widget, generator or compiler output, suggested fix>"
```

## Demo

Before the push, `widget-demo`: it decides whether the widgets are worth
showing, and makes their gallery and video. In a campaign batch the campaign
calls it, once for the whole batch.
