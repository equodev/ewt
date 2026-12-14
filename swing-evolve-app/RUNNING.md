# Running the EWT ↔ Swing-Evolve sample

`SwingEvolveSample` (`ewt.api/src/swingevolve/.../SwingEvolveSample.java`) is a plain Swing window
with two `ForeignRegion` holes, each filled by an EWT (Flutter) subtree over Swing-Evolve's comm:

- **Widgets + state** — a rich card (Container, BoxDecoration + shadow, Icon, Chip, buttons,
  Divider) with a counter in a `SubAnimatedState`; a `ScaleTransition` pulses it over the anim
  channel and the buttons fire callbacks.
- **Explicit animations** — two `AnimationController`s (`repeat()` over the anim channel) spinning
  gears + a pulsing badge.

## How it fits

```
JVM (JDK 17/21)                              Flutter client (the combined app, this dir)
plain Swing app + ForeignRegion   ──comm──►  SwingMirror → ForeignRegionMount
  + EwtSwingRegion.attach(region, …)           → foreignRegionBuilder(id, comm)
       publishes EwtNode JSON on                  → EwtSwingEvolveRegion(id, comm)
       ForeignRegion/<compId>/subtree               subscribes, decodes (widgets_web), renders
```

Transport is **comm only** (no FFM): Swing-Evolve's client is out-of-process. The region id is
`Engine.compIdOf(region)`, agreed by both ends (swing-evolve ADR-040). EWT owns this combined binary (ADR-0010).

## Production consumption (the packaged artifact)

An application needs two jars and no other setup (design: `docs/adr/0012-ewt-swing-evolve-packaging.md`):

- `dev.equo.swing:swing-evolve:<v>`: the **plain** swing-evolve jar, passed as `-javaagent`.
- `dev.equo:ewt-swing-evolve:<ewtVersion>:<platform>` on the class path. It holds the EWT core
  (comm, FFM-free), `EwtSwingRegion`, and the combined EWT+swing-evolve client for that platform
  (`dev/equo/swing/client/`) plus the combined web client (`dev/equo/swing/web/`). Its POM depends
  on the exact `<v>` it was built against. Use that one.

```bash
java -javaagent:swing-evolve-<v>.jar \
  -cp ewt-swing-evolve-<ewtVersion>-linux-x86_64.jar:<the application> \
  com.example.Main                                   # add -Dswing.evolve.client=web for the browser
```

The agent starts the client the class path carries. The application's class path comes before the
agent jar, which the JVM appends last, so the combined client is found before swing-evolve's own.
Do not also put a swing-evolve *standalone* (`-<platform>`) jar earlier on the class path: its stock
client would win. No `-Dswing.evolve.flutterApp` and no `--patch-module`/argfile: the agent applies
those itself. JDK 21 or newer, including 22+. The jar has no FFM provider, so EWT stays on comm.

### Building the artifact

CI builds and publishes it (ADR-0012, *CI* and *Release pin*) against the swing-evolve release named
in `../swing-evolve.properties`, which swing-evolve's release moves. Locally:

```bash
# swing-evolve from its registry (private: -PswingEvolveToken=<PAT read_api> or SWING_EVOLVE_TOKEN),
# or, for an unreleased swing-evolve branch, `./gradlew :dist:publishToMavenLocal` there first and
# add -PswingEvolveRepo=mavenLocal.
./gradlew :ewt.api:ewtSwingEvolveJar -PswingEvolveVersion=<v> [-PswingEvolveRef=<tag|branch>] -x buildFlutter
#   → ewt.api/build/libs/ewt-swing-evolve-<ewtVersion>-<platform>.jar
./gradlew :ewt.api:swingEvolveSamplesJar ...            # the samples as a jar (not published)
./gradlew -p ewt-swing-evolve-p2 assembleP2             # p2 repo from the jars in ewt.api/build/libs
```

`prepareSwingEvolveApp` writes `pubspec_overrides.yaml` so swingflutter comes from the swing-evolve
git ref that matches `<v>` (`v<v>`, or `-PswingEvolveRef`; `-PswingEvolveFlutterLib=<path>` for a
local checkout). It then copies swing-evolve's runner and web template from that ref.
`buildSwingEvolveClient` / `buildSwingEvolveWebClient` build the release clients
(`--no-tree-shake-icons`). The desktop client is built on its own platform (`-PswingEvolvePlatform`,
default the host). `client.properties` records the swing-evolve version, the ref and the commit pub
resolved.

## Development loop (prebuilt binary, loose jars)

### Prerequisites

1. **JDK 17 or 21** (Swing-Evolve's floor; the EWT side runs on the release-11 core). **Not 22/23.**
2. **Flutter 3.50.1** (EWT's pinned SDK; `widgets_web` is generated against it) + Linux desktop enabled (`flutter config --enable-linux-desktop`).
3. **Swing-Evolve built** (branch `feat/foreign-region-mount`, its MR):
   ```bash
   cd <swing-evolve>/swing-lib
   ./gradlew jar jvmArgfile :launcher:classes
   ```
4. **EWT built** — the release-11 core + the swingevolve layer (skip the native Flutter build;
   compile against the foreign-free core, not the FFM full compile):
   ```bash
   cd <ewt>
   JAVA_HOME=~/.sdkman/candidates/java/23.0.2-tem \
     ./gradlew :ewt.api:compileCore11 :ewt.api:compileSwingevolveJava :ewt.api:processResources \
       -PswingEvolveHome=<swing-evolve> -x buildFlutter
   ```
5. **Combined app** — resolve deps and build the binary with the bridge port baked in:
   ```bash
   cd <ewt>/swing-evolve-app
   flutter pub get
   # The runner is Swing-Evolve's, not `flutter create`'s: it owns the window chrome, secondary
   # windows and the tray, and a generic runner shows an empty window. Copy it (gitignored):
   rm -rf linux && cp -r <swing-evolve>/flutter-lib/linux linux
   flutter build linux --debug --dart-define=commPort=8765
   ```
   `swingflutter` is a git dependency (see `pubspec.yaml`). To build against a local swing-evolve
   checkout instead, point a (gitignored) `pubspec_overrides.yaml` at it:
   `dependency_overrides: {swingflutter: {path: <swing-evolve>/flutter-lib}}`.

### Run

Point Swing-Evolve's launcher at the **prebuilt binary** (avoids `flutter run` project detection),
on **JDK 21**, with the same port on both sides (a prebuilt binary dials the port compiled into
it). Without the ADR-030 agent jar, a launch adds the two path flags the args file names:

```bash
SE=<swing-evolve>/swing-lib ; EWT=<ewt>
CP="$EWT/ewt.api/build/classes/java/core11:$EWT/ewt.api/build/classes/java/swingevolve"
CP="$CP:$EWT/ewt.api/build/resources/main:$SE/launcher/build/classes/java/main"
for m in engine bridge repaint laf toolkit graphics modpatch; do CP="$CP:$(ls $SE/$m/build/libs/$m-*.jar | grep -v sources)"; done
# plus swing-evolve's runtime deps from the gradle cache: asm, dsl-json, msgpack-core, Java-WebSocket, slf4j-api

/usr/lib/jvm/java-21-openjdk/bin/java @"$SE/build/jvm/swing-evolve.args" \
  --patch-module java.desktop="$(ls $SE/modpatch/build/libs/modpatch-*.jar | grep -v sources)" \
  -javaagent:"$(ls $SE/engine/build/libs/engine-*.jar | grep -v sources)" \
  -Dswing.evolve.commPort=8765 \
  -Dswing.evolve.flutterApp="$EWT/swing-evolve-app/build/linux/x64/debug/bundle/swingflutter" \
  -cp "$CP" \
  dev.equo.swing.launcher.SwingMain dev.equo.ewt.swingevolve.SwingEvolveSample
```

## Graft EWT into an existing Swing app

`SwingEvolveGraftSample` launches another app's `main` **unmodified** — by default Swing-Evolve's
`GallerySnippet`, its broadest sample (menus, tables, tree, toolbar, spinners, sliders, text panes, an
in-window option pane) — waits for its frame and adds an EWT column on the right. The EWT inspector is
wired both ways to the app's own components, found by walking its tree: the horizontal `JSlider`,
the `JCheckBox`, the status `JLabel` and the scrolling `JTable`'s `DefaultTableModel`. Swing listeners
call `setState`; EWT callbacks set the Swing components on the EDT.

```bash
( cd <swing-evolve>/swing-lib && ./gradlew :examples:classes )
# as "Run" above, with <swing-evolve>/examples/build/classes/java/main on the classpath and
#   dev.equo.ewt.swingevolve.SwingEvolveGraftSample [host.MainClass]
# as the SwingMain argument
```

Needs ewt's `SubAnimatedState.widget()` on the comm path (the inspector reads its host off its
widget). The client window keeps its own size: a frame the host already showed is not resized by
a later `setSize`, so the sample scrolls its column instead.

## Drag and drop between Swing and an EWT region

A `ForeignRegion` is a `JComponent`, so it takes a Swing `TransferHandler` like any other
component, and swing-evolve's drag session treats it as one: the transfer data is resolved in Java,
and no EWT-specific DnD code is involved. `SwingEvolveDndSample` shows both directions:

- **Swing → EWT:** the region's `TransferHandler.importData` receives the drop and calls
  `setState` on the EWT state.
- **EWT → Swing:** a `mouseDragged` on the region calls `exportAsDrag`, and a Swing drop target
  receives what `createTransferable` returns.

```bash
# as "Run" above, with dev.equo.ewt.swingevolve.SwingEvolveDndSample as the SwingMain argument
```

While a drag started on the region is in flight, its picture is what the client drew of the
region, asked from the client at the drag's start (swing-evolve transport.md §6
`ForeignRegionPicture`, needs a swing-evolve with it). A `TransferHandler.setDragImage` still wins
when the application wants a smaller picture. The press reaches Swing even when it lands on an
interactive EWT widget (a button, a slider), so an application decides itself where a drag may start
inside the region.

## Run on the web

The same app runs in a browser: Swing-Evolve serves a web build from the classpath
(`dev/equo/swing/web/`) when `-Dswing.evolve.client=web`, and injects the bridge URL into its page.

```bash
cd <ewt>/swing-evolve-app
rm -rf web && cp -r <swing-evolve>/flutter-lib/web web    # Swing-Evolve's page template (gitignored)
flutter build web --release --no-tree-shake-icons          # icons are chosen in Java at run time
mkdir -p /tmp/ewt-web/dev/equo/swing/web && cp -r build/web/. /tmp/ewt-web/dev/equo/swing/web/
```

Then launch as above, but with `/tmp/ewt-web` first on the classpath and, instead of
`-Dswing.evolve.flutterApp=…`, `-Dswing.evolve.client=web` (optionally `-Dswing.evolve.webPort=8766`
and `-Dswing.evolve.openBrowser=false`). The JVM prints the page's address and opens it.

`--no-tree-shake-icons` matters for any **release** build (web or desktop): the EWT subtree picks
its `Icons.*` in Java, so Flutter's tree shaking would drop every glyph the Dart code never names.

## Comm-path notes (findings)

The EWT subtree is rebuilt client-side from `EwtNode` JSON by `widgets_web`; a few things don't
cross that path yet, so the sample avoids them:

- **No `CircularProgressIndicator` / `LinearProgressIndicator`** — `widgets_web` has no decoder for
  them (`EWT web: no decoder for factory …`). Use explicit `AnimationController` transitions instead.
- **`MaterialColor.shadeNNN()`** threw on this path (native read-back); ewt !103 fixed the read-back
  over comm, not yet re-verified here — the sample keeps literal `Color_fromRGBO(...)`.
- **Some Material controls / `InputDecoration`+`OutlineInputBorder`** hit a `FontWeight`/`Color`
  decode cast on this path; prefer the simpler widget vocabulary the sample uses.
- **Objects built outside the region** (a `static final Color`, a value kept in a state field) serialize
  as themselves since ewt !142 — the sample's colours are static constants initialised in `main`.
  Two cases still only warn: an object built by the native (FFM) factory on JDK ≥ 22 is left out, and a
  widget with callbacks built outside the region renders but its callbacks do not fire.
- **Region roots:** a `SubAnimatedState` root works; a plain `SubState` root currently serializes as
  an undecodable `subStatefulWidget` node — so the stateful region uses `SubAnimatedState`.
