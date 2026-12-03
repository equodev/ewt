import java.util.jar.JarFile
import java.util.zip.ZipFile

/*
 * Assembles the ewt-swing-evolve p2 repository, with the same tooling as ../ewt-evolve-p2 (Gradle +
 * the Eclipse p2 publisher apps, no Tycho). Design: ../docs/adr/0012-ewt-swing-evolve-packaging.md.
 *
 *   feature dev.equo.ewt.swingevolve.feature
 *     = per-platform ewt-swing-evolve bundles (dev.equo.ewt.swingevolve.<ws>.<os>.<arch>)
 *     + dev.equo.swing.evolve  — the plain swing-evolve jar wrapped as a bundle, at the EXACT version
 *
 * Consumes ALREADY-BUILT artifacts (does not rebuild ewt or swing-evolve):
 *   - ewt-swing-evolve jars  ← :ewt.api:ewtSwingEvolveJar, one per platform (already OSGi bundles)
 *   - swing-evolve jar       ← dev.equo.swing:swing-evolve:<v> (the -javaagent jar), from
 *                              -PswingEvolveJar=<path>, else ~/.m2 for the version the ewt jars name
 *   - an Eclipse install     ← equinox launcher + p2 publisher apps
 *
 * Run (local):
 *   gradle assembleP2 -PewtSwingEvolveJarsDir=../ewt.api/build/libs [-PswingEvolveJar=<jar>]
 */

plugins { base }

val eclipseHome: String = (findProperty("eclipseHome") as String?)
    ?: System.getenv("ECLIPSE_HOME")
    ?: "/home/equo/Downloads/renesas_linux_x64/eclipse"

/** The per-platform ewt-swing-evolve jars: -PewtSwingEvolveJar=<one> or -PewtSwingEvolveJarsDir=<dir>. */
val ewtJars: List<File> = when {
    findProperty("ewtSwingEvolveJar") != null -> listOf(file(findProperty("ewtSwingEvolveJar") as String))
    else -> fileTree((findProperty("ewtSwingEvolveJarsDir") as String?)?.let { file(it) }
        ?: file("../ewt.api/build/libs")) { include("ewt-swing-evolve-*.jar"); exclude("*-samples*") }
        .files.sortedBy { it.name }.toList()
}

fun manifestAttr(jar: File, name: String): String? = JarFile(jar).use { it.manifest?.mainAttributes?.getValue(name)?.trim() }

/** OSGi version order: major, minor, micro numerically, then the qualifier as a string. */
fun osgiVersionOrder(): Comparator<String> = compareBy(
    { it.split('.').getOrNull(0)?.toIntOrNull() ?: 0 },
    { it.split('.').getOrNull(1)?.toIntOrNull() ?: 0 },
    { it.split('.').getOrNull(2)?.toIntOrNull() ?: 0 },
    { it.split('.', limit = 4).getOrNull(3) ?: "" },
)

/** Same mapping as ewt.api's osgiVersion: "0.10.13-local.fr104" -> "0.10.13.local_fr104". */
fun osgiVersion(v: String): String {
    val m = Regex("""^(\d+)\.(\d+)\.(\d+)(?:[.-](.+))?$""").find(v) ?: return v
    val (maj, min, mic, q) = m.destructured
    return if (q.isEmpty()) "$maj.$min.$mic" else "$maj.$min.$mic." + q.replace(Regex("[^A-Za-z0-9_-]"), "_")
}

/**
 * The swing-evolve version every ewt-swing-evolve jar was built against (Swing-Evolve-Version in its
 * manifest). They must agree: one feature carries one swing-evolve.
 */
val swingEvolveVersion: String? = ewtJars.mapNotNull { manifestAttr(it, "Swing-Evolve-Version") }.distinct().let {
    if (it.size > 1) throw GradleException("ewt-swing-evolve jars built against different swing-evolve versions: $it")
    it.firstOrNull()
}
val swingEvolveJar: File? = (findProperty("swingEvolveJar") as String?)?.let { file(it) }
    ?: swingEvolveVersion?.let {
        file("${System.getProperty("user.home")}/.m2/repository/dev/equo/swing/swing-evolve/$it/swing-evolve-$it.jar")
    }
val seOsgiVersion: String = swingEvolveVersion?.let(::osgiVersion) ?: "0.0.0"

val featureId = "dev.equo.ewt.swingevolve.feature"
val featureVersion: String = (findProperty("featureVersion") as String?)
    ?: ewtJars.mapNotNull { manifestAttr(it, "Bundle-Version") }.maxWithOrNull(osgiVersionOrder()) ?: "0.0.0"

fun bdir(sub: String) = layout.buildDirectory.dir(sub)
val p2SourceDir = bdir("p2-source")
val p2RepoDir = bdir("p2-repo")

fun firstJar(glob: String): File = fileTree("$eclipseHome/plugins") { include(glob) }.files
    .sortedBy { it.name }.lastOrNull()
    ?: throw GradleException("Not found in $eclipseHome/plugins: $glob (set -PeclipseHome)")

val cleanP2 = tasks.register<Delete>("cleanP2") { delete(p2SourceDir, p2RepoDir) }

val checkInputs = tasks.register("checkInputs") {
    doLast {
        if (ewtJars.isEmpty()) throw GradleException("No ewt-swing-evolve jar found. Build one first:\n" +
            "  (cd .. && ./gradlew :ewt.api:ewtSwingEvolveJar -PswingEvolveVersion=<v>)\n" +
            "or pass -PewtSwingEvolveJar=<path> / -PewtSwingEvolveJarsDir=<dir>.")
        if (swingEvolveVersion == null) throw GradleException("${ewtJars.first()} names no Swing-Evolve-Version.")
        if (swingEvolveJar?.isFile != true) throw GradleException("swing-evolve $swingEvolveVersion jar not at " +
            "$swingEvolveJar: pass -PswingEvolveJar=<dev.equo.swing:swing-evolve:$swingEvolveVersion jar>.")
        val impl = manifestAttr(swingEvolveJar, "Implementation-Version")
        if (impl != swingEvolveVersion) throw GradleException(
            "$swingEvolveJar is swing-evolve $impl, but the ewt-swing-evolve jars were built against $swingEvolveVersion.")
    }
}

// ---- dev.equo.swing.evolve: the plain swing-evolve jar + an OSGi manifest ----
// Same bytes otherwise, and its agent attributes are kept, so the installed bundle jar is itself
// what a launch passes as -javaagent. Exports every dev.equo.swing package it carries except the
// relocated third-party ones (dev.equo.swing.shaded.*), which stay private. No
// Bundle-RequiredExecutionEnvironment (as the ewt bundles): its osgi.ee requirement only resolves in a
// profile that carries an a.jre unit, and the JDK 21 floor is the launch's, not p2's, to enforce.

val wrapSwingEvolve = tasks.register<Jar>("wrapSwingEvolve") {
    description = "Wrap the swing-evolve jar as the OSGi bundle dev.equo.swing.evolve."
    dependsOn(cleanP2, checkInputs)
    destinationDirectory.set(p2SourceDir.map { it.dir("plugins") })
    archiveFileName.set("dev.equo.swing.evolve_$seOsgiVersion.jar")
    swingEvolveJar?.let { jar -> from(zipTree(jar)) { exclude("META-INF/MANIFEST.MF") } }
    doFirst {
        val packages = ZipFile(swingEvolveJar!!).use { z ->
            z.entries().asSequence().map { it.name }
                .filter { it.startsWith("dev/equo/swing/") && it.endsWith(".class") && !it.startsWith("dev/equo/swing/shaded/") }
                .map { it.substringBeforeLast('/').replace('/', '.') }.toSortedSet()
        }
        manifest.attributes(mapOf(
            "Bundle-ManifestVersion" to 2,
            "Bundle-Name" to "Swing-Evolve",
            "Bundle-Vendor" to "Equo Tech, Inc.",
            "Bundle-SymbolicName" to "dev.equo.swing.evolve",
            "Bundle-Version" to seOsgiVersion,
            "Eclipse-BundleShape" to "jar",
            "Export-Package" to packages.joinToString(",") { "$it;version=\"$seOsgiVersion\"" },
            "Premain-Class" to "dev.equo.swing.engine.EngineAgent",
            "Can-Retransform-Classes" to "true",
            "Implementation-Title" to "swing-evolve",
            "Implementation-Version" to swingEvolveVersion!!,
        ))
    }
}

// ---- The ewt-swing-evolve jars are already bundles (manifest written by :ewt.api:ewtSwingEvolveJar) ----

val stageBundles = tasks.register<Copy>("stageBundles") {
    dependsOn(cleanP2, checkInputs)
    from(ewtJars)
    into(p2SourceDir.map { it.dir("plugins") })
    // The publisher names the artifact from the manifest; a bundle-style file name keeps the source
    // tree readable.
    rename { name ->
        val jar = ewtJars.first { it.name == name }
        "${manifestAttr(jar, "Bundle-SymbolicName")}_${manifestAttr(jar, "Bundle-Version")}.jar"
    }
}

// ---- Feature jar ----

val stageFeatureXml = tasks.register<Copy>("stageFeatureXml") {
    inputs.property("featureVersion", featureVersion)
    inputs.property("seOsgiVersion", seOsgiVersion)
    from("feature/feature.xml") {
        filter { it.replace("@FEATURE_VERSION@", featureVersion).replace("@SWING_EVOLVE_OSGI_VERSION@", seOsgiVersion) }
    }
    into(bdir("feature-staged"))
}

val featureJar = tasks.register<Jar>("featureJar") {
    dependsOn(cleanP2, stageFeatureXml)
    destinationDirectory.set(p2SourceDir.map { it.dir("features") })
    archiveFileName.set("${featureId}_$featureVersion.jar")
    from(bdir("feature-staged")) { include("feature.xml") }
}

// ---- Publish with the Eclipse p2 publisher apps (as ../ewt-evolve-p2) ----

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
    listOf("-source", p2SourceDir.get().asFile.absolutePath, "-configs", "ANY", "-compress", "-publishArtifacts"),
).apply { configure { dependsOn(wrapSwingEvolve, stageBundles, featureJar) } }

val publishCategory = p2App(
    "publishCategory",
    "org.eclipse.equinox.p2.publisher.CategoryPublisher",
    listOf("-categoryDefinition", file("category.xml").toURI().toString(), "-compress"),
).apply { configure { dependsOn(publishBundlesAndFeatures) } }

tasks.register("assembleP2") {
    group = "p2"
    description = "Build the ewt-swing-evolve p2 repository into build/p2-repo/."
    dependsOn(publishCategory)
    doLast {
        logger.lifecycle("p2 repository assembled at ${p2RepoDir.get().asFile} " +
            "($featureId $featureVersion, swing-evolve $swingEvolveVersion)")
    }
}

// Publish stub (as ../ewt-evolve-p2): rsync to <bucket>/<swingEvolveVersion>/p2 (immutable) and
// <bucket>/latest/p2. Needs -Pp2Bucket. For a manual publish: CI publishes with gsutil in
// publish_ewt_swing_evolve_p2 (.gitlab-ci.yml).
tasks.register<Exec>("publishP2") {
    group = "p2"
    description = "rsync the assembled p2 repo to <bucket>/{<swingEvolveVersion>,latest}/p2 (needs -Pp2Bucket)."
    dependsOn("assembleP2")
    val bucket = findProperty("p2Bucket") as String?
    onlyIf {
        if (bucket == null) logger.warn("publishP2 skipped: pass -Pp2Bucket=<gs://…>.")
        bucket != null
    }
    doFirst {
        val repo = p2RepoDir.get().asFile
        commandLine("bash", "-lc",
            "gsutil -m -h 'Cache-Control:no-cache' rsync -r -d '$repo' '$bucket/$swingEvolveVersion/p2' && " +
            "gsutil -m -h 'Cache-Control:no-cache' rsync -r -d '$repo' '$bucket/latest/p2'")
    }
}
