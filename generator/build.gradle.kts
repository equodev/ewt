tasks.register<Exec>("generator") {
    group = "native"
    description = "Generate source from flutter widgets"

    val isWindows = System.getProperty("os.name").lowercase().contains("win")
    executable = if (isWindows) "dart.bat" else "dart"
    args("run", "bin/generator.dart")
    inputs.dir("lib")
    inputs.file("bin/generator.dart")
    // The index imports EWT's own classes from widgets_ext (ext.EwtValue, ext.EwtMapView).
    inputs.dir("../widgets_ext/lib")
    outputs.dirs("../ewt.api/src/main/java/dev/equo/ewt")
    outputs.files("../widgets/src/factories.h", "../widgets/lib/factories_gen.dart")
    finalizedBy(project(":widgets").tasks.named("ffigen"),
        project(":ewt.api").tasks.named("jextract")
        /*,project(":widgets").tasks.named("native")*/
        /*project(":ewt.api").tasks.named("processCustom")*/)
}
