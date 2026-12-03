# Native rendering tests

Automated suite that boots a real Flutter engine and mounts every widget
variant produced by the code generator through it. Verifies that each widget
actually renders — the element is in the tree, the RenderBox has a positive
size, and no captured `FlutterError` fired during the frame.

**Platform:** Linux only for now. macOS and Windows have symbol-parity stubs
but the harness itself targets the GTK/Flutter Linux embedding under `xvfb-run`
in CI. See "Non-goals" at the end.

**Design:** [ADR-0009](adr/0009-native-render-test-harness.md).

## Running it

Local (Linux desktop with any X server already running — Manjaro, Ubuntu,
Fedora etc.):

```bash
JAVA_HOME=~/bin/jdk-22 ./gradlew :ewt.api:test \
    -DrunNativeTests=1 \
    --tests dev.equo.ewt.WidgetNativeRenderTest \
    --tests dev.equo.ewt.NativeRenderSmokeTest
```

Runs against your real `$DISPLAY`, so a Flutter window flashes per variant.
Fine for iterating; for a headless silent run install `xorg-server-xvfb`
(`sudo pacman -S xorg-server-xvfb` on Manjaro / Arch, `apt install xvfb`
on Debian / Ubuntu) and prepend `xvfb-run -a` to the command above.

The `@Tag("native")` + `@EnabledIfSystemProperty(named="runNativeTests")`
gate keeps these out of a regular `./gradlew test` run, so day-to-day dev
work does not need xvfb or the Flutter runtime. In CI the same command runs
under `xvfb-run -a` in the `ewt_native_render` job.

**The job is soft-gated (`allow_failure: true`) for now** — it runs and
uploads reports on every MR but does not block the `ewt_build:*` jobs. It becomes a
hard gate when the team decides the suite has been stable for long enough;
the slow frames that held it back are explained under "Why a third frame".

## What the harness does — walked through `Text`

`Text` is a good example: two `@Builder.Factory` constructors on the Java
side (`Text.text(String)` and `Text.rich(InlineSpan)`), eleven optional
params (`style`, `textAlign`, `textDirection`, `softWrap`, `overflow`,
`textScaleFactor`, `maxLines`, `semanticsLabel`, `semanticsIdentifier`,
`textWidthBasis`, `selectionColor`), and a mix of primitive, enum, and
complex-value types among those opts. The generator lands on it and emits
`TextVariants.java` with three method-level entries (the `.rich` factory is
skipped because `InlineSpan` has no sample in `type_samples.dart` yet):

- `text_required()` — `Text.text("hello").build()`. Baseline: does the
  widget render with only its required argument set?
- `text_allSet()` — required + every optional set to its sample value
  (`style` = `TextStyle.builder()`, `textAlign` = `TextAlign.left`,
  `maxLines` = `1`, and so on).
- `text_boundary()` — required + every optional set to its boundary value
  (`""`, `0`, `0.0`, first/last enum, etc.).

The registry (`WidgetVariantsRegistry.java`, also generated) exposes one
row per emitted method as a JUnit `Arguments` tuple:

```java
Arguments.of("Text", "text_required", (Callable<Widget>) TextVariants::text_required,     null),
Arguments.of("Text", "text_allSet",   (Callable<Widget>) TextVariants::text_allSet,       EXPECTATIONS.get("text_allSet")),
Arguments.of("Text", "text_boundary", (Callable<Widget>) TextVariants::text_boundary,     EXPECTATIONS.get("text_boundary")),
```

`WidgetNativeRenderTest` is a single `@ParameterizedTest` over that stream.
For every row:

1. `HotReloadRoot.setUserBuilder(() -> variant.call())` atomically swaps
   the current widget-tree builder.
2. `engine.requestRebuild()` posts a job to the GTK main loop; Dart's
   rebuild handler bumps the frame id, arms the snapshot capture, and
   mutates the `ValueNotifier<Widget>` that feeds Flutter's root.
3. Flutter runs a rebuild + layout + paint cycle. Once the frame's own
   post-frame callbacks have run (so anything the frame can still raise,
   such as a hover delivered by the mouse tracker, is already recorded), a
   post-frame callback walks the element tree depth-first and pushes a JSON
   snapshot back to Java via an FFM upcall.
4. Java swaps the root back to a sterile `SizedBox()` and waits for that
   frame too, then for one more sterile frame (see "Why a third frame"
   below), then asserts:
   - the snapshot contains a `{"t":"Text",…}` node,
   - that node has `hasSize == true` with a finite `width > 0` and
     `height > 0`,
   - the `FlutterErrorCollector` window `(preFrameId, unmountFrameId]` is
     empty (no captured `FlutterError.onError` while the variant was
     mounted or being disposed),
   - for `_allSet` and `_boundary`, every param that was set is verified
     against a `PropExpectation` — primitives/enums via `equalTo`,
     complex values via `notNull`. Reflection invokes the getter
     homonymous with the constructor param.

The unmount in step 4 happens for every variant, whether it rendered,
raised or timed out, and the next variant does not start until the variant's
frame has been rasterized. That is what keeps one variant's leftovers (a
broken tree, a frame still being drawn, tickers and animation controllers)
from landing on the variant that runs after it.

### Why a third frame

A frame reaches Java when Dart has built, laid out and painted it. Drawing
it is a later step, on the engine's raster thread, and the engine lets at
most two frames sit between the two steps: it does not start building
another one until the oldest has been drawn. So a variant's mount frame and
its unmount frame both arrive at once, however expensive the mount frame is
to draw, and it is the *next* frame that waits for the drawing. Without the
third frame that next frame is the following variant's mount, and the wait
is charged to a variant that has nothing to do with it.

That is what the "slow variants" seen on CI were. `NavigationToolbar_required`
(an empty toolbar) ran right after `GridPaper_allSet`, `ExcludeFocus_*` after
`SemanticsDebugger_*`, `FloatingActionButton_allSet` after
`MaterialApp_allSet`, `CupertinoPageScaffold_allSet` after
`CupertinoApp_allSet`: each one was waiting for its predecessor's frame.

The third frame makes every variant pay for its own drawing, so the time
JUnit reports for a variant is the time that variant costs. A variant that
takes more than a second also prints where the time went:

```
[native-render] slow variant GridPaper/gridPaper_allSet: frame built in 201 ms, unmounted and rasterized in 6398 ms
```

### Time limits

There is one limit, 20 seconds, and it is a safety net rather than a
budget: a frame has that long to be built, and a variant's frame has that
long to be drawn. A variant that exceeds either fails alone. If the engine
then does not come back to idle within 60 seconds it is wedged: the
remaining variants fail fast naming that cause, and the engine shuts down.
This supersedes the "5 seconds, three consecutive timeouts" policy described
in ADR-0009.

## Coverage today

The numbers move with every widget added; the suite itself reports them.
At the time of writing:

- **316 widgets** get a variant catalog, for **1115 variants** — a mix of
  `_required`, `_allSet`, `_boundary` and `_callbackWired` entries depending
  on which apply to each widget.
- **57 widgets** EWT generates have no variant at all. Each one shows up in
  the report as a skipped test, `<Widget>/no variant`. The report does not
  carry a skip's message, so the reason is printed instead: by the test on
  stderr (`[native-render] <Widget> is not render-tested: …`, in the
  report's standard error) and by the generator in the `generate` job
  (`variants: <Widget> — …`). It is the reason the generator gave (a required param with no sample, a factory on
  the deny-list, a widget that cannot be mounted on its own). "0 failed"
  therefore always reads next to "57 skipped": the green variants do not
  speak for those widgets.
- Each variant runs through the full mount+layout+paint+capture cycle.

### What a variant does and does not check

- **Size.** Width and height must be finite and positive. The one exception
  is a variant that asks for no extent: it sets an extent param (`height`,
  `width`, `…Extent`, …) to zero, or a param listed in `_collapsingParams`
  (`SliverOffstage.offstage`) to its collapsing value. The generator decides
  that per variant, from the values the variant actually sets.
- **Getters.** A param is checked against its getter only when the
  constructor stores the argument unchanged under that name
  (`storesArgument` in `generator/lib/constructor_constraints.dart`:
  `this.x`, `super.x`, `x = x`, `_x = x`, `x ?? …`, or passed as is to a
  constructor that does). A param the constructor transforms
  (`TapRegion.debugLabel` is nulled in release) or hands elsewhere
  (`CupertinoTextFormFieldRow.enabled`) has no getter to compare with.
- **Not checked: getters of a widget mounted inside a scaffold.** The
  harness keeps the outer widget of the variant, so for the widgets
  `contextual_scaffolds.dart` wraps, getter expectations are resolved
  against the wrapper and mostly find no getter. Those variants verify
  mount, size and errors only.
- **Not checked: errors raised after the unmount frame** (a timer, an image
  load, a future completing late). They are recorded but fall outside every
  variant's window. This is why `Image.network` and
  `FadeInImage.assetNetwork` are on the factory deny-list rather than
  tested: with no network their failure lands at an arbitrary time.
- **Drawing is slow without a GPU, and that is the suite's whole cost.**
  Under `xvfb-run` there is no GPU: Mesa's llvmpipe draws every frame on the
  CPU. Building a frame takes milliseconds; drawing the heaviest ones takes
  CPU-seconds: `SemanticsDebugger_*`, `MaterialApp_allSet` and
  `CupertinoApp_allSet` (performance overlay, checkerboards, material grid,
  semantics debugger all switched on) took 5 to 10 s in pipeline
  3149944110, against under 0.2 s on a developer machine. How long a frame
  takes on the clock depends on how much CPU the job gets, and the job does
  not reserve any, so those numbers move with the load of the node.
  A sample value can make a frame needlessly heavy: `GridPaper_allSet` took
  15 s of the 20 s limit while its `interval` was the generic `1.0` (a line
  per pixel), and is sampled with Flutter's default `100.0` since.
- **The harness waits for each variant's frame to be drawn**, with one empty
  frame after the unmount: the engine only builds it once the variant's
  frame has left the rasterizer. It costs one frame interval per variant
  (about 16 ms, 5 s per shard) and returns as soon as the drawing is done.
  Without it the drawing time of a heavy variant falls on the next one,
  which is how `NavigationToolbar_required` used to time out behind
  `GridPaper_allSet`.

### What is not covered

- `_nullExplicit` (verifying that a builder tolerates explicit
  `Optional.empty()` on every optional setter) — the emitter cannot
  reliably determine which optionals are Optional-wrapped on the Java
  surface without a second compilation pass. Tracked with the analogous
  serialization gap; see the ledger's parked-findings list.
- Imperative methods on widgets (`TabController.animateTo`,
  `AnimationController.forward`, etc.) — the round-trip helper only
  verifies value getters. Imperative methods need per-widget setup and
  assertions and belong in a separate suite.
- Golden-image / pixel diffing — this suite verifies "the widget
  rendered", not "the widget rendered pixel-for-pixel like last week".
  A visual-regression suite is a separate future project.
- `SubmenuButton`, `PopupMenuButton`, `DragTarget`, `CarouselView` —
  deferred (see issue #43); `SnackBar`, `Navigator`, `TableCell` — cannot be
  mounted as a plain child with what EWT generates today. All of them are
  among the skipped `no variant` tests.

## Adding a new widget to the catalog

Just add the widget's line to `generator/lib/generation_index.dart` as
usual and run the generation pipeline:

```bash
rm -f generator/build/pregeneration_index.dart.ts
JAVA_HOME=~/bin/jdk-22 ./gradlew :generator:generator
```

The variants emitter runs as part of that pipeline; the new widget picks
up `_required`/`_allSet`/`_boundary`/`_callbackWired` variants
automatically. If the widget has a required parameter whose type is not
yet in `generator/lib/type_samples.dart`, the emitter logs a warning to
stderr and skips it — extend the table when this happens.

If the new widget renders standalone but needs a specific parent (a
`Positioned` inside a `Stack`, a `Tab` inside a `DefaultTabController`),
add its wrapper template to `generator/lib/contextual_scaffolds.dart`.

## Non-goals

- **macOS / Windows.** The C entry points on both platforms accept the
  `StarterOpts` struct now and export no-op `Starter_requestRebuild` /
  `Starter_requestShutdown` stubs for symbol parity with Linux, so
  jextract'd Java bindings link on all three. But the Dart/GTK plumbing
  that drives per-variant rebuilds and captures the snapshot is
  Linux/GTK-specific. Rendering tests on other platforms would need a
  Win32-window-message or NSRunLoop equivalent for the rebuild trigger.
  Not scoped for this MR.
- **Multi-engine / per-test isolation.** One engine per JVM, per the
  ADR. If cross-test pollution ever forces isolation, the fallback is
  Gradle's `forkEvery=1` at the class level, but the shared-engine
  design is the primary path.
- **Serialization test unification.** `WidgetBuilderSerializationTest`
  keeps its hand-maintained catalog for now; delegation to the
  generator-emitted registry is deferred (see the parked-findings
  section of the ledger).
