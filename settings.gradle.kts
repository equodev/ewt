pluginManagement {
    includeBuild("hot-reload-plugin")
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}

rootProject.name = "ewt"
include("annotation-processor")
include("ewt.api")
include("examples")
include("generator")
include("widgets")
include("hot-reload-client")

// CI compiles once: the job that compiles first fills this directory and hands it to the jobs
// after it as an artifact (see ewt_api_tests:linux in .gitlab-ci.yml), which run with
// --build-cache and take the compiled classes from it. Unset, Gradle keeps its default
// location and nothing changes for a local build.
buildCache {
    local {
        System.getenv("EWT_BUILD_CACHE_DIR")?.let { directory = file(it) }
    }
}
