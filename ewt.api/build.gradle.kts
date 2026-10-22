import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

plugins {
    id("java")
    id("maven-publish")
    id("jacoco")
}

group = "dev.equo"

// Map a Gradle version to a valid OSGi version: keep major.minor.micro, and turn any
// trailing qualifier (e.g. "-SNAPSHOT") into an OSGi-legal ".SNAPSHOT". "0.1.4" stays as-is.
fun osgiVersion(v: String): String {
    val m = Regex("""^(\d+)\.(\d+)\.(\d+)(?:[.-](.+))?$""").find(v) ?: return v
    val (maj, min, mic, q) = m.destructured
    return if (q.isEmpty()) "$maj.$min.$mic"
           else "$maj.$min.$mic." + q.replace(Regex("[^A-Za-z0-9_-]"), "_")
}

// Build qualifier for the OSGi units this build publishes, Eclipse-style (vYYYYMMDD-HHMM, UTC). Without
// it every rebuild of 0.1.6 is the same version to p2, which then keeps the unit it already has, and to
// the CLI's add-on stamp, which then skips the refresh. One value per CI pipeline (CI_PIPELINE_CREATED_AT),
// so the per-OS fragments of a pipeline share it; -PbuildQualifier pins it; otherwise the local build time.
val buildQualifier: String = (findProperty("buildQualifier") as String?)?.takeIf { it.isNotEmpty() }
    ?: (System.getenv("CI_PIPELINE_CREATED_AT")?.let { Instant.parse(it) } ?: Instant.now())
        .atZone(ZoneOffset.UTC)
        .format(DateTimeFormatter.ofPattern("'v'yyyyMMdd-HHmm"))

// osgiVersion plus the build qualifier: "0.1.6" -> "0.1.6.v20260917-1702", "0.1.6-SNAPSHOT" ->
// "0.1.6.SNAPSHOT-v20260917-1702".
fun qualifiedOsgiVersion(v: String): String = osgiVersion(v).let {
    if (it.count { c -> c == '.' } >= 3) "$it-$buildQualifier" else "$it.$buildQualifier"
}

// Target JDK 22 bytecode (class file v66) so JDK 22 stays the minimum runtime requirement,
// independent of which JDK runs the build (e.g. the CI image ships JDK 23). The FFM API used
// by the jextract bindings was finalized in JDK 22, so 22 is the real floor. Using release
// (instead of a toolchain) avoids requiring a JDK 22 install on every build machine/CI.
tasks.withType<JavaCompile>().configureEach {
    options.release.set(22)
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.assertj:assertj-core:3.27.2")

    compileOnly("org.immutables:value-annotations:2.10.1")
    compileOnly("org.immutables:builder:2.10.1")
    annotationProcessor("org.immutables:value:2.10.1")
    annotationProcessor("org.immutables:builder:2.10.1")
    annotationProcessor(project(":annotation-processor"))
}

// Split annotation processors from compile to modify immutable generated classes
val processCustom = tasks.register<JavaCompile>("processCustom") {
    source = sourceSets.main.get().java
    classpath = sourceSets.main.get().compileClasspath
    destinationDirectory.set(layout.buildDirectory.dir("generated/sources/immutables"))
    options.compilerArgs.add("-proc:only")
    options.annotationProcessorPath = configurations.annotationProcessor.get()
}

tasks.named<JavaCompile>("compileJava") {
    options.compilerArgs.add("-proc:none")
    dependsOn(processCustom)
}

// The FFM layer: the only classes allowed to reference java.lang.foreign / dev.equo.ewt.ffm.
// Everything else is the foreign-free core, which must compile at a lower release so it loads on
// pre-22 JVMs (the FFM layer ships under META-INF/versions/22 of a multi-release jar).
val ffmLayerPatterns = listOf(
    "dev/equo/ewt/App.java",
    "dev/equo/ewt/EngineHandle.java",
    "dev/equo/ewt/FfmWidgetConstructors.java",
    "dev/equo/ewt/WidgetConstructorsBase.java",
    "dev/equo/ewt/FfmNativeFactoryProvider.java",
    "dev/equo/ewt/internal/EmbedBridge.java",
    "dev/equo/ewt/ffm/**",
)

// Verification task: prove the core compiles at release 11 (no foreign, no java>11 language features).
val compileCore11 = tasks.register<JavaCompile>("compileCore11") {
    dependsOn(processCustom)
    source = sourceSets.main.get().java.matching { exclude(ffmLayerPatterns) }
    classpath = sourceSets.main.get().compileClasspath
    destinationDirectory.set(layout.buildDirectory.dir("classes/java/core11"))
    options.release.set(11)
    options.compilerArgs.add("-proc:none")
}

// The FFM layer as .class globs (top-level + nested $ classes), for filtering the release-22 output.
val ffmLayerClassPatterns = ffmLayerPatterns.flatMap { p ->
    if (p.endsWith("/**")) listOf(p.removeSuffix(".java"))
    else { val base = p.removeSuffix(".java"); listOf("$base.class", "$base\$*.class") }
}

// Multi-release jar: core classes (release 11) in the base, FFM layer (release 22) under
// META-INF/versions/22. A pre-22 JVM sees only the foreign-free core + comm impl; a JVM >= 22 also
// gets the FFM impl, which Bootstrap selects via ServiceLoader. The services file stays in the base
// (versioned service resources are not resolved) — Bootstrap's java>=22 guard keeps a pre-22 JVM from
// ever loading the FFM provider it names.
val mrJar = tasks.register<Jar>("mrJar") {
    dependsOn(compileCore11, "compileJava", "processResources")
    archiveClassifier.set("mr")
    manifest { attributes("Multi-Release" to "true") }
    from(compileCore11.map { it.destinationDirectory })          // base: core @release 11
    from(sourceSets.main.get().output.resourcesDir)              // base: resources (incl. META-INF/services)
    from(layout.buildDirectory.dir("classes/java/main")) {       // versions/22: FFM layer @release 22
        include(ffmLayerClassPatterns)
        into("META-INF/versions/22")
    }
}

sourceSets {
    main {
        java {
            srcDir("${layout.buildDirectory.get()}/generated/sources/immutables")
        }
        resources {
            srcDir(layout.buildDirectory.dir("generated/resources/main"))
        }
    }
}

// Integration-only source set: the SPI provider that hands Evolve the combined-bundle base.
// Gated on the sibling swt-evolve jar (compileOnly), so base ewt.api still builds without it.
// The swt-evolve checkout defaults to the conventional sibling layout; override its location
// with -PevolveHome=<path> (absolute, or relative to this repo root) — e.g. the CI passes the
// path it cloned to instead of relying on the implicit ../../ .
// Locate the sibling swt-evolve repo. -PevolveHome wins (the CI passes the path it cloned to);
// otherwise probe the conventional dev layouts — a true sibling of this repo (../swt-evolve) or
// one level up (../../swt-evolve) — picking the first that actually holds swt-evolve (swt_native/).
// Falls back to the sibling location so the "not found" error points at the natural spot.
val evolveHome = (project.findProperty("evolveHome") as String?)
    ?.let { rootProject.projectDir.resolve(it) }
    ?: listOf("../swt-evolve", "../../swt-evolve")
        .map { rootProject.projectDir.resolve(it) }
        .firstOrNull { it.resolve("swt_native").isDirectory }
    ?: rootProject.projectDir.resolve("../swt-evolve")
val evolvePlatform = System.getProperty("os.name").lowercase().let {
    when {
        it.contains("linux") -> "linux-x86_64"
        it.contains("win")   -> "windows-x86_64"
        // Evolve's macOS jar is per-arch (macos-aarch64 / macos-x86_64); follow the host JVM.
        it.contains("mac")   -> "macos-" +
            (if (System.getProperty("os.arch").lowercase().contains("aarch64")) "aarch64" else "x86_64")
        else -> throw GradleException("Unsupported OS: $it")
    }
}
val evolveJar = evolveHome.resolve("swt_native/build/libs/swt_evolve-$evolvePlatform.jar")
val evolveAvailable = evolveJar.exists()

if (evolveAvailable) {
    // ExternalWebBundleProvider ships only in the enterprise Evolve jar; the public swt-evolve jar
    // lacks it. Compiled here, kept off every jar (see the interface's javadoc).
    val evolveWebApi by sourceSets.creating
    tasks.named<JavaCompile>("compileEvolveWebApiJava") { options.release.set(11) }
    val evolve by sourceSets.creating {
        compileClasspath += sourceSets.main.get().output + files(evolveJar) + evolveWebApi.output
        runtimeClasspath += sourceSets.main.get().output + files(evolveJar) + evolveWebApi.output
    }
    tasks.named<JavaCompile>("compileEvolveJava") {
        dependsOn("compileJava")
        // release 11: the evolve source set (EwtWidget + the SPI providers) is foreign-free and must
        // load on a pre-22 JVM, since it lives in the multi-release fragment's base (see ewtEvolveJar).
        options.release.set(11)
    }

    // Make EwtWidget (evolve source set) visible to unit tests so EwtWidgetCallbackTest can
    // call EwtWidget.resolveCallback without instantiating a live Display. The evolve jar
    // itself is added compileOnly so tests that do not touch Evolve types are unaffected.
    sourceSets.test.get().compileClasspath += sourceSets["evolve"].output + files(evolveJar)
    sourceSets.test.get().runtimeClasspath += sourceSets["evolve"].output + files(evolveJar) + evolveWebApi.output
    tasks.named("compileTestJava") { dependsOn("compileEvolveJava") }

    // OS this ewt-evolve jar is built for. -Pclassifier=<os> overrides (CI); otherwise the
    // current OS. The combined-bundle subpath mirrors Evolve's per-OS external-bundle
    // constants (LINUX_X64_RELEASE / WIN_X64_RELEASE), so Evolve finds the bundle unchanged.
    val ewtEvolveOs = (project.findProperty("classifier") as String?)?.takeIf { it.isNotEmpty() }
        ?: System.getProperty("os.name").lowercase().let {
            when {
                it.contains("linux") -> "linux"
                it.contains("win")   -> "windows"
                it.contains("mac")   -> "macos"
                else -> throw GradleException("Unsupported OS: $it")
            }
        }
    val ewtEvolveBundleSubpath = when (ewtEvolveOs) {
        "linux"   -> "linux/x64/release"
        "windows" -> "windows/x64/runner/Release"
        "macos"   -> "macos/Build/Products/Release/swtflutter.app/Contents"
        else -> throw GradleException("Unsupported OS: $ewtEvolveOs")
    }

    // The EWT-owned combined bundle produced by :examples:buildCombinedBundle (per-OS layout).
    // Each OS mirrors its Flutter desktop embedder's convention: Linux nests the payload under
    // bundle/{lib,data}; Windows puts it directly under <Release>/data (no bundle/ wrapper, and
    // the snapshot is app.so — the Windows Evolve bridge creates its DartProject at <base>/data);
    // macOS uses Flutter's .app/Contents/Frameworks/*.framework layout, so the subpath IS the
    // bundle root.
    val ewtEvolveContentRel = when (ewtEvolveOs) {
        "macos"   -> ""
        "windows" -> "/data"
        else      -> "/bundle"
    }
    val combinedBundleDir = rootProject.projectDir.resolve(
        "evolve-app/build/$ewtEvolveBundleSubpath$ewtEvolveContentRel")
    // Where the bundle tree lands inside the jar (mirrors the property contract) and the cheapest
    // proof the assemble ran, both per-OS to match the layout above.
    val ewtEvolveIntoPath = "evolve-bundle/$ewtEvolveBundleSubpath$ewtEvolveContentRel"
    val ewtEvolveProbe = when (ewtEvolveOs) {
        "macos"   -> "Frameworks/App.framework/App"
        "windows" -> "app.so"
        else      -> "lib/libapp.so"
    }

    // Per-platform OSGi identity: the fragment's content IS platform-specific (it carries the native
    // combined bundle), so each os/arch gets a distinct Bundle-SymbolicName + Eclipse-PlatformFilter
    // (mirrors swt-evolve's org.eclipse.swt.<ws>.<os>.<arch> fragments). This lets ONE p2 feature/repo
    // carry every platform without an IU collision — only the matching fragment installs per product.
    // -Parch=<x86_64|aarch64> overrides (CI, for the two mac arches); otherwise the current JVM arch.
    val ewtEvolveArch = (project.findProperty("arch") as String?)?.takeIf { it.isNotEmpty() }
        ?: System.getProperty("os.arch").lowercase().let {
            if (it.contains("aarch64") || it.contains("arm64")) "aarch64" else "x86_64"
        }
    val (ewtEvolveWs, ewtEvolveSwtOs) = when (ewtEvolveOs) {
        "linux"   -> "gtk" to "linux"
        "windows" -> "win32" to "win32"
        "macos"   -> "cocoa" to "macosx"
        else -> throw GradleException("Unsupported OS: $ewtEvolveOs")
    }
    val ewtEvolvePlatformId = "$ewtEvolveWs.$ewtEvolveSwtOs.$ewtEvolveArch"   // e.g. gtk.linux.x86_64
    // The jar's classifier. macOS is built once per arch (a fragment installs on one arch only), so
    // its two jars must not share a name: the arch is part of the classifier there, and the Maven
    // publication carries the same classifier, so the CI publishes each one as it was built.
    val ewtEvolveClassifier = if (ewtEvolveOs == "macos") "macos-$ewtEvolveArch" else ewtEvolveOs

    // The combined WEB bundle (evolve-app `flutter build web`, from :examples:buildCombinedWebBundle).
    // Platform-independent (JS/wasm), but shipped INSIDE every per-OS ewt-evolve jar so ONE artifact
    // serves both modes — exactly like Evolve's own SWT jar carries web/ + bundle/lib/libapp.so.
    val ewtEvolveWebBundleDir = rootProject.projectDir.resolve("evolve-app/build/web")

    // Self-contained integration artifact (dev.equo:ewt-evolve). A consumer that already ships Evolve
    // (as its swt.jar replacement) adds only this jar + the Evolve jar — no separate base ewt.api. It
    // bundles the whole EWT toolkit, EwtWidget, BOTH SPI providers (desktop + web) and BOTH combined
    // bundles (native desktop + web), minus the standalone native resources (dead weight in attach mode).
    // The runtime mode flag (-Ddev.equo.swt.mode) picks which bundle Evolve loads, so one addon works
    // whether the POC runs desktop or web.
    tasks.register<Jar>("ewtEvolveJar") {
        group = "native"
        description = "Package the self-contained EWT↔Evolve integration jar (dev.equo:ewt-evolve, per-OS, both modes)."
        archiveBaseName.set("ewt-evolve")
        archiveClassifier.set(ewtEvolveClassifier)
        dependsOn(":examples:buildCombinedBundle", ":examples:buildCombinedWebBundle", compileCore11, "compileEvolveJava")
        // Multi-release fragment so it loads on any JVM >= 11 (the target product's own Java): the
        // foreign-free core + comm impl sit in the base at release 11, and the FFM layer sits under
        // META-INF/versions/22 at release 22, selected at runtime by NativeObj's ServiceLoader guard.
        // Mirrors the mrJar task, plus the evolve source set and the combined bundle.
        // BASE (release 11): the EWT toolkit core (EWT.*, NativeLibLoader, EvolveBundleExtractor, the
        // generated builders and the comm impl), foreign-free — compileCore11 excludes the FFM layer.
        from(compileCore11.map { it.destinationDirectory })
        // BASE (release 11): the SPI providers (EvolveBundleProvider + EvolveWebBundleProvider) +
        // their META-INF/services + EwtWidget. The evolve source set is foreign-free and now @11.
        from(sourceSets["evolve"].output)
        // BASE resources: the core's META-INF/services (dev.equo.ewt.NativeFactoryProvider, naming the
        // FFM provider). The services file MUST be in the base, not versioned — versioned service
        // resources are not resolved; NativeObj's java>=22 guard keeps a pre-22 JVM from loading it.
        // The standalone native/ libs are dead weight in attach mode (EWT uses the combined bundle), so
        // they are excluded — only the combined bundle below carries the native payload.
        from(sourceSets.main.get().output.resourcesDir) { include("META-INF/**") }
        // versions/22 (release 22): the FFM layer (App, EngineHandle, FfmWidgetConstructors,
        // WidgetConstructorsBase, FfmNativeFactoryProvider, EmbedBridge, dev.equo.ewt.ffm.*), filtered
        // out of the release-22 compileJava output. A pre-22 JVM never sees these.
        from(tasks.named<JavaCompile>("compileJava").flatMap { it.destinationDirectory }) {
            include(ffmLayerClassPatterns)
            into("META-INF/versions/22")
        }
        // The desktop combined bundle (native), mirroring the property contract path.
        from(combinedBundleDir) { into(ewtEvolveIntoPath) }
        // The web combined bundle under web-bundle/ (extracted by EvolveBundleExtractor.extractAndGetWebDir).
        from(ewtEvolveWebBundleDir) { into("web-bundle") }
        manifest {
            attributes(
                "Multi-Release" to "true",
                "Bundle-ManifestVersion" to 2,
                "Bundle-Name" to "EWT to Evolve integration",
                "Bundle-Vendor" to "Equo Tech, Inc.",
                "Bundle-SymbolicName" to "dev.equo.ewt.evolve.$ewtEvolvePlatformId",
                "Bundle-Version" to qualifiedOsgiVersion(project.version.toString()),
                // Attach to the org.eclipse.swt host Evolve provides, so EwtWidget joins the
                // host-exported org.eclipse.swt.widgets package (host has Eclipse-ExtensibleAPI:true)
                // and this fragment's META-INF/services is visible to the host classloader.
                "Fragment-Host" to "org.eclipse.swt;bundle-version=\"[3.100,4.0.0)\"",
                // p2 installs the fragment ONLY on the matching platform (its native bundle is per-OS).
                "Eclipse-PlatformFilter" to "(& (osgi.ws=$ewtEvolveWs) (osgi.os=$ewtEvolveSwtOs) (osgi.arch=$ewtEvolveArch) )",
                // Export only the EWT public API the integrator bundle imports. The jextract
                // bindings (dev.equo.ewt.ffm) and the SPI internals (dev.equo.ewt.evolve) stay
                // unexported. org.eclipse.swt.widgets is already exported by the host.
                "Export-Package" to "dev.equo.ewt,dev.equo.ewt.util",
                // Needed so the OSGi-aware bundle extraction can reach the framework API
                // (BundleReference / FrameworkUtil / Bundle) reflectively: reflection still
                // requires the classes to be visible, and the org.eclipse.swt host does not
                // import them. The system bundle always exports this package under OSGi;
                // on a flat classpath the whole manifest is ignored.
                "Import-Package" to "org.osgi.framework",
                "Automatic-Module-Name" to "dev.equo.ewt.evolve",
            )
        }
        doFirst {
            if (!combinedBundleDir.resolve(ewtEvolveProbe).exists()) {
                throw GradleException(
                    "Combined bundle missing at ${combinedBundleDir}. " +
                    "Run :examples:buildCombinedBundle first (needs the sibling swt-evolve).")
            }
            // A macOS fragment installs on one arch only (its Eclipse-PlatformFilter), so every binary the
            // loader opens must be built for that arch: a bundle built for the host once put arm64-only
            // binaries in the x86_64 fragment.
            if (ewtEvolveOs == "macos") {
                val want = if (ewtEvolveArch == "aarch64") "arm64" else "x86_64"
                for (bin in listOf("App.framework/App", "FlutterMacOS.framework/FlutterMacOS", "widgets.framework/widgets")) {
                    val path = combinedBundleDir.resolve("Frameworks/$bin").absolutePath
                    val archs = ProcessBuilder("lipo", "-archs", path).redirectErrorStream(true).start()
                        .inputStream.bufferedReader().readText().trim()
                    if (want !in archs.split(" ")) throw GradleException(
                        "$bin in the combined bundle is [$archs], but this is the $ewtEvolveArch fragment. " +
                        "Build it with -Parch=$ewtEvolveArch, which also sets the bundle's arch.")
                }
            }
            if (!ewtEvolveWebBundleDir.resolve("index.html").exists()) {
                throw GradleException(
                    "Combined web bundle missing at ${ewtEvolveWebBundleDir}. " +
                    "Run :examples:buildCombinedWebBundle first.")
            }
        }
    }

    // Publish ewt-evolve as its own artifact (a real artifactId, not a classifier of ewt.api).
    // Gated on Evolve availability, so base ewt.api still builds/publishes without swt-evolve.
    publishing {
        publications {
            create<MavenPublication>("ewtEvolve") {
                groupId = "dev.equo"
                artifactId = "ewt-evolve"
                version = project.version.toString()
                // Reference the built file (as the ewtApi publication does) rather than the
                // task, so publishing uploads an already-built jar without re-running the
                // combined-bundle merge — the CI publish job restores the jar as an artifact.
                artifact(file("build/libs/ewt-evolve-${project.version}-${ewtEvolveClassifier}.jar")) {
                    classifier = ewtEvolveClassifier
                }
                pom {
                    name.set("EWT ↔ Evolve integration")
                    description.set(
                        "Self-contained EWT toolkit + EwtWidget + SPI providers + both combined " +
                        "Flutter bundles (desktop + web) for embedding EWT widgets in an SWT Evolve " +
                        "surface (per-OS, both modes)."
                    )
                }
            }
        }
    }
}

// Evolve not available: exclude tests that reference Evolve types (EwtWidget, Serializer) so
// compileTestJava succeeds on a plain ewt.api build without swt-evolve on the classpath.
if (!evolveAvailable) {
    tasks.named<JavaCompile>("compileTestJava") {
        exclude("org/eclipse/swt/widgets/EwtWidget*Test.java")
        exclude("dev/equo/ewt/evolve/SerializerArrayParseTest.java")
    }
}

// --- EWT ↔ Swing-Evolve integration source set (#59) ---
// The comm-only mirror of the `evolve` source set (ADR-0010): SwingEvolveComm + EwtSwingRegion,
// which drive an EWT subtree into a swing-evolve ForeignRegion over comm (no FFM). Gated on the
// sibling swing-evolve module jars (compileOnly), so base ewt.api still builds without them.
// -PswingEvolveHome wins; otherwise probe the conventional dev layouts, picking the first that
// actually holds swing-evolve (swing-lib/).
val swingEvolveHome = (project.findProperty("swingEvolveHome") as String?)
    ?.let { rootProject.projectDir.resolve(it) }
    ?: listOf("../swing-evolve", "../../swing-evolve", "../../../swing-evolve", "../../../../swing-evolve")
        .map { rootProject.projectDir.resolve(it) }
        .firstOrNull { it.resolve("swing-lib").isDirectory }
    ?: rootProject.projectDir.resolve("../../../swing-evolve")
val swingEvolveModules = listOf("engine", "bridge", "repaint", "laf", "toolkit", "modpatch", "graphics")
// Whatever version the checkout builds (swing-evolve versions its jars per release), one per module;
// the -sources/-javadoc jars are not classpath.
fun swingEvolveJar(module: String): File? =
    swingEvolveHome.resolve("swing-lib/$module/build/libs")
        .listFiles { f -> f.name.startsWith("$module-") && f.name.endsWith(".jar") &&
            !f.name.endsWith("-sources.jar") && !f.name.endsWith("-javadoc.jar") }
        ?.maxByOrNull { it.lastModified() }
val swingEvolveJars = files(swingEvolveModules.mapNotNull { swingEvolveJar(it) })
val swingEvolveAvailable = swingEvolveJar("engine") != null

if (swingEvolveAvailable) {
    // Compile against the foreign-free release-11 core (compileCore11), NOT the full compileJava
    // output: this layer uses only core types, and at run time it sits on the release-11 core on
    // JDK 17/21 (swing-evolve's floor, below the FFM floor). This also sidesteps the FFM layer,
    // which needs the regenerated jextract bindings to compile.
    val core11Classes = files(layout.buildDirectory.dir("classes/java/core11"))
    val swingevolve by sourceSets.creating {
        compileClasspath += core11Classes + sourceSets.main.get().compileClasspath + swingEvolveJars
        runtimeClasspath += core11Classes + swingEvolveJars
    }
    tasks.named<JavaCompile>("compileSwingevolveJava") {
        dependsOn("compileCore11")
        options.release.set(17)
    }
}

tasks.test {
    useJUnitPlatform {
        // @Tag("native") tests need a live Flutter runtime and the shared
        // FFM MemorySegment initialised by App.runApp — excluded by default
        // so `./gradlew test` stays green. Opt in with -DrunNativeTests.
        if (System.getProperty("runNativeTests") == null) {
            excludeTags("native")
        }
    }

    systemProperty("os.name", System.getProperty("os.name"))

    // Propagate -DrunNativeTests to the test-worker JVM so @EnabledIfSystemProperty
    // on FlutterRenderTestBase / NativeRenderSmokeTest sees the flag.  Without
    // this, the property is only visible to the Gradle build script's JVM and the
    // test classes are disabled even when the CI job explicitly asks for them.
    System.getProperty("runNativeTests")?.let {
        systemProperty("runNativeTests", it)
        // Native tests exercise the real FFM path — the generated widget getters
        // (Text.style, Column.children, …) have a web-mode branch that casts
        // WidgetConstructors to SerializingWidgetConstructors.  Web-mode default
        // per EwtWebTransport.isWebMode() is TRUE when unset, so any getter
        // round-trip under native would ClassCastException unless we opt out here
        // (same value examples/build.gradle.kts sets for the gallery apps).
        systemProperty("dev.equo.swt.mode", "desktop")
    }

    if (System.getProperty("os.name").lowercase().contains("mac")) {
        jvmArgs("-XstartOnFirstThread")
    }
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true)
    }
    // Exclude jextract-generated FFM bindings — machine output, not worth measuring.
    classDirectories.setFrom(files(classDirectories.files.map {
        fileTree(it) { exclude("dev/equo/ewt/ffm/**") }
    }))
}

fun flutterBuildTarget(): String {
    val clf = project.findProperty("classifier")?.toString()
    if (!clf.isNullOrEmpty()) return clf
    val os = System.getProperty("os.name").lowercase()
    return when {
        os.contains("linux") -> "linux"
        os.contains("mac")   -> "macos"
        os.contains("win")   -> "windows"
        else -> throw GradleException("Unsupported OS: $os")
    }
}

fun nativeOsDir(): String = when (flutterBuildTarget()) {
    "linux"   -> "linux-x64"
    "macos"   -> "macos-arm64"
    "windows" -> "windows-x64"
    else -> throw GradleException("Unsupported platform: ${flutterBuildTarget()}")
}

val skipFlutter = System.getProperty("skipFlutterBuild") != null

fun flutterExecutable(): String {
    val isWindows = System.getProperty("os.name").lowercase().contains("win")
    return if (isWindows) "flutter.bat" else "flutter"
}

tasks.register<Exec>("buildFlutter") {
    group = "native"
    description = "Build Flutter widgets/example for the current platform (always re-runs)"
    workingDir = rootProject.file("widgets/example")
    commandLine(flutterExecutable(), "build", flutterBuildTarget(), "--release", "--no-tree-shake-icons")
    outputs.upToDateWhen { false }
}

tasks.register<Copy>("copyNativeLibs") {
    group = "native"
    description = "Copy platform native libs from Flutter build into jar resources"
    if (!skipFlutter) dependsOn("buildFlutter")
    val releaseDir = when (flutterBuildTarget()) {
        "linux"   -> rootProject.file("widgets/example/build/linux/x64/release/bundle/lib")
        "windows" -> rootProject.file("widgets/example/build/windows/x64/runner/Release")
        // macOS: libStarter.dylib is at Release/; frameworks are inside the .app bundle.
        // NativeLibLoader loads FlutterMacOS and widgets before libStarter so that dyld can
        // resolve their LC_LOAD_DYLIB entries without needing rpath adjustments.
        "macos"   -> rootProject.file("widgets/example/build/macos/Build/Products/Release")
        else -> throw GradleException("Unsupported OS: ${flutterBuildTarget()}")
    }
    val libs = when (flutterBuildTarget()) {
        "linux"   -> listOf("libflutter_linux_gtk.so", "libwidgets.so", "libStarter.so", "libapp.so")
        "windows" -> listOf("flutter_windows.dll", "widgets.dll", "Starter.dll")
        "macos"   -> listOf("libStarter.dylib")
        else -> throw GradleException("Unsupported OS: ${flutterBuildTarget()}")
    }
    from(releaseDir) { include(libs) }
    into(layout.buildDirectory.dir("generated/resources/main/native/${nativeOsDir()}/lib"))
}

// macOS only: copy FlutterMacOS.framework and widgets.framework binaries so they can be
// loaded via System.load() before libStarter.dylib (see NativeLibLoader macOS load order).
tasks.register<Copy>("copyMacOSFrameworkLibs") {
    group = "native"
    description = "Copy FlutterMacOS and widgets framework binaries for macOS JAR embedding"
    enabled = flutterBuildTarget() == "macos"
    if (!skipFlutter) dependsOn("buildFlutter")
    val frameworksDir = rootProject.file(
        "widgets/example/build/macos/Build/Products/Release/" +
        "widgets_example.app/Contents/Frameworks")
    from(frameworksDir) {
        include("FlutterMacOS.framework/FlutterMacOS")
        include("FlutterMacOS.framework/Resources/icudtl.dat")
        include("widgets.framework/widgets")
    }
    into(layout.buildDirectory.dir("generated/resources/main/native/${nativeOsDir()}/lib"))
}

tasks.named("processResources") {
    dependsOn("copyNativeLibs", "copyFlutterData")
    if (flutterBuildTarget() == "macos") dependsOn("copyMacOSFrameworkLibs")
}

tasks.register<Copy>("copyFlutterData") {
    group = "native"
    description = "Copy Flutter data from Flutter build into jar resources"
    if (!skipFlutter) dependsOn("buildFlutter")
    // macOS embeds Dart code and assets inside App.framework (a directory bundle), not a flat
    // data/ dir. We copy the entire framework so NativeLibLoader can pass it to FlutterDartProject.
    // Linux and Windows use a flat data/ dir with flutter_assets/ and icudtl.dat.
    when (flutterBuildTarget()) {
        "linux" -> {
            from(rootProject.file("widgets/example/build/linux/x64/release/bundle/data"))
            into(layout.buildDirectory.dir("generated/resources/main/native/${nativeOsDir()}/data"))
        }
        "macos" -> {
            from(rootProject.file(
                "widgets/example/build/macos/Build/Products/Release/" +
                "widgets_example.app/Contents/Frameworks/App.framework"))
            into(layout.buildDirectory.dir(
                "generated/resources/main/native/${nativeOsDir()}/data/App.framework"))
        }
        "windows" -> {
            from(rootProject.file("widgets/example/build/windows/x64/runner/Release/data"))
            into(layout.buildDirectory.dir("generated/resources/main/native/${nativeOsDir()}/data"))
        }
        else -> throw GradleException("Unsupported OS: ${flutterBuildTarget()}")
    }
}

// Append OS classifier to JAR name when -Pclassifier=<os> is passed (used by CI)
val classifier = project.findProperty("classifier")?.toString() ?: ""
if (classifier.isNotEmpty()) {
    tasks.jar {
        archiveClassifier.set(classifier)
    }
}

tasks.register<Exec>("jextract") {
    group = "native"
    description = "Generate Starter lib FFM bindings"
    val isWindows = System.getProperty("os.name").lowercase().contains("win")
    val home = System.getProperty("user.home")
    val jextractBin = if (isWindows) "jextract.exe" else "$home/bin/jextract-25/bin/jextract"
    executable = jextractBin
    val header = "../widgets/example/native/Starter.h"
    val output = "./src/main/java"
    args("-t", "dev.equo.ewt.ffm", "--header-class-name", "StarterBridge", "--output", output, header)
    inputs.files(header, "../widgets/src/common.h", "../widgets/src/factories.h", "../widgets/src/objects.h")
    outputs.dir("$output/dev/equo/ewt/ffm")

    doLast {
        // jextract 25 emits SymbolLookup.findOrThrow(...), which only exists in JDK 23+.
        // Rewrite it to the JDK 22-compatible find(...).orElseThrow() so the generated
        // bindings keep JDK 22 as the minimum runtime requirement.
        val ffmDir = file("$output/dev/equo/ewt/ffm")
        val pattern = Regex("""\.findOrThrow\((.*?)\)""")
        ffmDir.walkTopDown()
            .filter { it.isFile && it.extension == "java" }
            .forEach { f ->
                val text = f.readText()
                if (pattern.containsMatchIn(text)) {
                    f.writeText(pattern.replace(text) { ".find(${it.groupValues[1]}).orElseThrow()" })
                }
            }

        // jextract hardcodes C_LONG as a cast to ValueLayout.OfLong, assuming the 8-byte
        // "long" of LP64 (Linux/macOS). On Windows (LLP64), native "long" is 4 bytes, so
        // canonicalLayouts().get("long") returns an OfInt at runtime and the cast throws
        // ClassCastException during class init. Starter.h never actually uses C `long`,
        // so declare the field as the common MemoryLayout supertype instead of casting.
        val sharedFile = file("$output/dev/equo/ewt/ffm/StarterBridge\$shared.java")
        if (sharedFile.exists()) {
            val longPattern = Regex("""ValueLayout\.OfLong C_LONG = \(ValueLayout\.OfLong\) (Linker\.nativeLinker\(\)\.canonicalLayouts\(\)\.get\("long"\));""")
            val text = sharedFile.readText()
            if (longPattern.containsMatchIn(text)) {
                sharedFile.writeText(longPattern.replace(text) { "MemoryLayout C_LONG = ${it.groupValues[1]};" })
            }
        }
    }

    doFirst {
        val versionOutput = ProcessBuilder(jextractBin, "--version")
            .redirectErrorStream(true)
            .start()
            .inputStream.bufferedReader().readText()
        if (!versionOutput.trimStart().startsWith("jextract 25")) {
            throw GradleException(
                "Wrong jextract version. Expected jextract 25, got:\n$versionOutput\n" +
                "Install jextract 25 to ~/bin/jextract-25/bin/jextract\n" +
                "Download: https://jdk.java.net/jextract/"
            )
        }
    }
}

publishing {
    repositories {
        maven {
            name = "Gitlab"
            url = uri(
                "${System.getenv("CI_API_V4_URL") ?: "http://localhost"}" +
                        "/projects/${System.getenv("CI_PROJECT_ID") ?: "0"}/packages/maven"
            )
            credentials(HttpHeaderCredentials::class) {
                name = "Job-Token"
                value = System.getenv("CI_JOB_TOKEN") ?: ""
            }
            authentication {
                create<HttpHeaderAuthentication>("header")
            }
        }
    }
    publications {
        // Single publication with three classifier-distinct artifacts so a single
        // POM/module is published for dev.equo:ewt.api:VERSION. Three separate
        // publications with the same GAV would trip Gradle's duplicate-coordinates
        // warning and leave a non-deterministic POM (last-write-wins) in the registry.
        create<MavenPublication>("ewtApi") {
            groupId = "dev.equo"
            artifactId = "ewt.api"
            version = project.version.toString()
            pom {
                name.set("EWT API")
                description.set("Equo Widget Toolkit — multi-platform JARs (linux/macos/windows classifiers)")
            }
            listOf("linux", "macos", "windows").forEach { os ->
                artifact(file("build/libs/ewt.api-${project.version}-${os}.jar")) {
                    classifier = os
                }
            }
        }
    }
}

tasks.register("publishAllPlatforms") {
    group = "publishing"
    description = "Publish all three platform JARs to the configured Maven repository"
    dependsOn(tasks.withType<PublishToMavenRepository>())
}