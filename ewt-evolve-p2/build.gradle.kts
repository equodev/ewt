import java.util.jar.JarFile

/*
 * Assembles the ewt-evolve p2 repository (workstream 10 — see ../ewt-evolve-p2-distribution-spec.md).
 *
 *   feature (dev.equo.ewt.evolve.feature) = ewt-evolve fragment + demo plugin,
 *   pinned to the swt-evolve release it was built against (p2.inf requires [X,X.swu)),
 *   published as a p2 repo via the Eclipse p2 publisher.
 *
 * Consumes ALREADY-BUILT artifacts as inputs (does not rebuild ewt or swt-evolve):
 *   - ewt-evolve fragment jar   ← :ewt.api:ewtEvolveJar   (dev.equo.ewt.evolve, per-OS)
 *   - swt-evolve hybrid host jar ← swt-evolve :swt_native  (read Bundle-Version for the pin)
 *   - an Eclipse install         ← equinox launcher + p2 publisher apps + platform bundles
 *
 * Run (local):
 *   gradle assembleP2 \
 *     -PewtEvolveJar=../ewt.api/build/libs/ewt-evolve-0.1.6-linux.jar \
 *     -PevolveHostJar=../../../swt-evolve/swt_native/build/libs/org.eclipse.swt-hybrid.jar
 * Defaults resolve those from the sibling repos + a local Eclipse; override per-flag or via env.
 */

plugins { base }

// ---- Inputs (all overridable via -P<name> or env; sane local defaults) ----

/** Eclipse install providing the equinox launcher, p2 publisher apps, and platform bundles. */
val eclipseHome: String = (findProperty("eclipseHome") as String?)
    ?: System.getenv("ECLIPSE_HOME")
    ?: "/home/equo/Downloads/renesas_linux_x64/eclipse"

/**
 * The per-platform ewt-evolve fragment jars — each a distinct Bundle-SymbolicName
 * (dev.equo.ewt.evolve.<ws>.<os>.<arch>). Each jar carries BOTH bundles (desktop native + web) and
 * BOTH SPI providers, so one addon works whichever mode the POC runs. ONE p2 repo carries them all;
 * p2 installs the platform match. -PewtEvolveJar=<one jar> OR -PewtEvolveJarsDir=<dir> (glob all).
 */
val ewtEvolveJars: List<File> = when {
    findProperty("ewtEvolveJar") != null -> listOf(file(findProperty("ewtEvolveJar") as String))
    else -> fileTree((findProperty("ewtEvolveJarsDir") as String?)?.let { file(it) }
        ?: file("../ewt.api/build/libs")) { include("ewt-evolve-*.jar") }
        .files.sortedBy { it.name }.toList()
}
val firstFragment: File? = ewtEvolveJars.firstOrNull()   // any one carries the demo's compile deps

/**
 * IU whose EXACT version pins Evolve, so p2 refuses to install onto a mismatched Evolve (fail-closed).
 * Pin **dev.equo.swt.evolve.feat.hybrid.feature.group** (per Matias' handoff 2026-09-17): `equo modernize`
 * ALWAYS installs feat.hybrid from <release>/desktop-hybrid/p2 — in BOTH web and desktop mode (the
 * -Ddev.equo.swt.mode flag is a runtime rendering toggle, NOT a different install; feat.web is only used
 * by cloudify, which never installs add-ons). Each Eclipse line publishes its own build of an Evolve release,
 * versioned <release>.swt<SWT release> (1.0.17.swt3_135), and releases before that one were the release
 * alone (0.336.0): the pin takes every one of them and no other release, so ONE repo, ONE pin. The release
 * is the Evolve tag we built against (EVOLVE_REF minus v, e.g. 0.336.0), passed via -PevolveVersion.
 */
val evolveIu: String = (findProperty("evolveIu") as String?) ?: "dev.equo.swt.evolve.feat.hybrid.feature.group"

/** Exact version to pin = the Evolve tag we built against (e.g. 0.336.0). Required (-PevolveVersion). */
val evolveVersionOverride: String? = findProperty("evolveVersion") as String?

/**
 * The feature and the demo take the fragments' Bundle-Version (x.y.z.vYYYYMMDD-HHMM, stamped by
 * :ewt.api:ewtEvolveJar), so each rebuild publishes a version that p2 and the CLI's add-on stamp tell
 * apart from the last one, and the feature names the build of the fragments it ships. The fragments of
 * one CI pipeline share it; fragments from separate local builds may not, and the newest wins.
 */
val fragmentVersion: String? = ewtEvolveJars.map(::bundleVersion).maxWithOrNull(osgiVersionOrder())
val featureVersion: String = (findProperty("featureVersion") as String?) ?: fragmentVersion ?: "0.0.0"
val demoVersion: String = (findProperty("demoVersion") as String?) ?: featureVersion
val featureId = "dev.equo.ewt.evolve.feature"

// ---- Helpers ----

fun bundleVersion(jar: File): String = JarFile(jar).use { jf ->
    val mf = jf.manifest ?: throw GradleException("No MANIFEST in $jar")
    (mf.mainAttributes.getValue("Bundle-Version")
        ?: throw GradleException("No Bundle-Version in $jar")).trim()
}

/** OSGi version order: major, minor, micro numerically, then the qualifier as a string. */
fun osgiVersionOrder(): Comparator<String> = compareBy(
    { it.split('.').getOrNull(0)?.toIntOrNull() ?: 0 },
    { it.split('.').getOrNull(1)?.toIntOrNull() ?: 0 },
    { it.split('.').getOrNull(2)?.toIntOrNull() ?: 0 },
    { it.split('.', limit = 4).getOrNull(3) ?: "" },
)

fun firstJar(glob: String): File = fileTree("$eclipseHome/plugins") { include(glob) }.files
    .sortedBy { it.name }.lastOrNull()
    ?: throw GradleException("Not found in $eclipseHome/plugins: $glob (set -PeclipseHome)")

fun bdir(sub: String) = layout.buildDirectory.dir(sub)
val p2SourceDir = bdir("p2-source")   // plugins/ + features/ the publisher reads
val p2RepoDir = bdir("p2-repo")       // the assembled p2 repository (output)

// Every build names its feature and demo jars with a new version, and the publisher appends to an existing
// repo, so start both from empty: otherwise a local re-run publishes the previous build's units beside the new.
val cleanP2 = tasks.register<Delete>("cleanP2") {
    delete(p2SourceDir, p2RepoDir)
}

// ---- Feature p2.inf: pin feat.hybrid at the Evolve release (-PevolveVersion, required) ----

val genFeatureP2Inf = tasks.register("genFeatureP2Inf") {
    description = "Generate the feature p2.inf pinned to the Evolve release."
    val template = file("feature/p2.inf")
    val outFile = bdir("feature-staged").map { it.file("p2.inf") }
    inputs.file(template)
    inputs.property("evolveIu", evolveIu)
    inputs.property("evolveVersion", evolveVersionOverride ?: "")
    outputs.file(outFile)
    doLast {
        val ver = evolveVersionOverride ?: throw GradleException(
            "-PevolveVersion is required: the Evolve version to pin (the tag you built against, e.g. 0.336.0).")
        val f = outFile.get().asFile
        f.parentFile.mkdirs()
        f.writeText(
            "# Generated by genFeatureP2Inf — do not edit. Template: ewt-evolve-p2/feature/p2.inf\n" +
            "requires.1.namespace = org.eclipse.equinox.p2.iu\n" +
            "requires.1.name = $evolveIu\n" +
            "requires.1.range = [$ver,$ver.swu)\n"
        )
        logger.lifecycle("ewt-evolve.feature pinned to  $evolveIu  [$ver,$ver.swu)")
    }
}

// ---- Feature jar (feature.xml + generated p2.inf) → p2-source/features/ ----

val stageFeatureXml = tasks.register<Copy>("stageFeatureXml") {
    inputs.property("featureVersion", featureVersion)   // the filter's value is not tracked on its own
    from("feature/feature.xml") { filter { it.replace("0.1.0.qualifier", featureVersion) } }
    into(bdir("feature-staged"))
}

val featureJar = tasks.register<Jar>("featureJar") {
    description = "Package $featureId (feature.xml + exact-version p2.inf)."
    dependsOn(cleanP2, stageFeatureXml, genFeatureP2Inf)
    destinationDirectory.set(p2SourceDir.map { it.dir("features") })
    archiveFileName.set("${featureId}_$featureVersion.jar")
    from(bdir("feature-staged")) { include("feature.xml", "p2.inf") }
}

// ---- Demo plugin: compile the ViewPart, jar it → p2-source/plugins/ ----

val compileDemo = tasks.register<JavaCompile>("compileDemo") {
    description = "Compile the demo ViewPart against the Eclipse platform + ewt-evolve fragment."
    doFirst {
        if (firstFragment == null) throw GradleException(
            "No ewt-evolve fragment jar found. Build it first:\n" +
            "  (cd .. && ./gradlew :ewt.api:ewtEvolveJar -PuseLocal=true -PevolveHome=../../swt-evolve)\n" +
            "or pass -PewtEvolveJar=<path> / -PewtEvolveJarsDir=<dir>.")
    }
    source = fileTree("demo/src")
    // Eclipse platform (ViewPart, SWT, core.runtime, …) + a fragment (EwtWidget, dev.equo.ewt.* —
    // the Java is identical across platforms, so any one fragment resolves the demo's compile deps).
    classpath = files(fileTree("$eclipseHome/plugins") { include("*.jar") }) +
        (firstFragment?.let { files(it) } ?: files())
    destinationDirectory.set(layout.buildDirectory.dir("demo/classes"))
    // release 11: the demo is foreign-free and mounts EWT via comm, so it must load on the same
    // pre-22 JVM the multi-release fragment targets (the feature is useless if its view can't load).
    // ewt-evolve-p2 applies only the `base` plugin (no `java`), so this hand-registered JavaCompile
    // gets no source/target convention; Gradle 8.10 fails task validation unless they are set. Set
    // them to 11 to match; `options.release` still drives the actual compile (release wins, so no
    // `-source`/`-target` is emitted — same as ewt.api's compileJava, which pairs release with a
    // convention-provided sourceCompatibility).
    sourceCompatibility = "11"
    targetCompatibility = "11"
    options.release.set(11)
}

val demoJar = tasks.register<Jar>("demoJar") {
    description = "Package dev.equo.ewt.evolve.demo (ViewPart + plugin.xml)."
    dependsOn(cleanP2, compileDemo)
    destinationDirectory.set(p2SourceDir.map { it.dir("plugins") })
    archiveFileName.set("dev.equo.ewt.evolve.demo_$demoVersion.jar")
    manifest {
        // Concretise 0.1.0.qualifier on the merge itself: on a clash the merged file's value wins over
        // attributes(), which is how the demo used to ship as 0.1.0.qualifier.
        from("demo/META-INF/MANIFEST.MF") {
            eachEntry { if (key == "Bundle-Version") value = demoVersion }
        }
    }
    from(compileDemo.map { it.destinationDirectory })
    from("demo") { include("plugin.xml") }
}

// ---- Stage the prebuilt ewt-evolve fragment jar into p2-source/plugins/ (publisher reads its manifest) ----

val stageFragment = tasks.register<Copy>("stageFragment") {
    dependsOn(cleanP2, compileDemo)   // compileDemo: shares its missing-input guard message
    from(ewtEvolveJars)      // all per-platform fragments → one repo; p2 filters at install
    into(p2SourceDir.map { it.dir("plugins") })
}

// ---- Assemble the p2 repo with the Eclipse p2 publisher apps ----

fun p2App(taskName: String, app: String, extraArgs: List<String>) =
    tasks.register<JavaExec>(taskName) {
        classpath = files(firstJar("org.eclipse.equinox.launcher_*.jar"))
        mainClass.set("org.eclipse.equinox.launcher.Main")
        val repoUri = p2RepoDir.get().asFile.toURI().toString()
        args = listOf(
            "-nosplash",
            "-configuration", layout.buildDirectory.dir("p2-config").get().asFile.absolutePath,
            "-application", app,
            "-metadataRepository", repoUri,
            "-artifactRepository", repoUri,
        ) + extraArgs
    }

val publishBundlesAndFeatures = p2App(
    "publishBundlesAndFeatures",
    "org.eclipse.equinox.p2.publisher.FeaturesAndBundlesPublisher",
    listOf(
        "-source", p2SourceDir.get().asFile.absolutePath,
        "-configs", "ANY",
        "-compress", "-publishArtifacts",
    ),
).apply { configure { dependsOn(demoJar, featureJar, stageFragment) } }

val publishCategory = p2App(
    "publishCategory",
    "org.eclipse.equinox.p2.publisher.CategoryPublisher",
    listOf(
        "-categoryDefinition", file("category.xml").toURI().toString(),
        "-compress",
    ),
).apply { configure { dependsOn(publishBundlesAndFeatures) } }

val assembleP2 = tasks.register("assembleP2") {
    group = "p2"
    description = "Build the ewt-evolve p2 repository into build/p2-repo/."
    dependsOn(publishCategory)
    doLast { logger.lifecycle("p2 repository assembled at ${p2RepoDir.get().asFile} ($featureId $featureVersion)") }
}

// ---- Publish stub. The CI job publishes the ONE assembled repo to <bucket>/latest/p2. This local
// convenience does the same; needs -Pp2Bucket (e.g. gs://equo-ewt/ewt-evolve). ----

val publishP2 = tasks.register<Exec>("publishP2") {
    group = "p2"
    description = "rsync the assembled p2 repo to <bucket>/latest/p2 (needs -Pp2Bucket)."
    dependsOn(assembleP2)
    val bucket = findProperty("p2Bucket") as String?               // e.g. gs://equo-ewt/ewt-evolve
    onlyIf {
        if (bucket == null) logger.warn("publishP2 skipped: pass -Pp2Bucket=<gs://…>. Layout: <bucket>/latest/p2.")
        bucket != null
    }
    doFirst {
        commandLine("bash", "-lc",
            "gsutil -m -h 'Cache-Control:no-cache' rsync -r -d '${p2RepoDir.get().asFile}' '$bucket/latest/p2'")
    }
}
