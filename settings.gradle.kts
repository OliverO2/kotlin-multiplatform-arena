plugins {
    // https://github.com/Splitties/refreshVersions/releases
    id("de.fayard.refreshVersions") version "0.60.5"
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    pluginManagement {
        repositories {
            specialRepositories()
            gradlePluginPortal()
        }
    }
    repositories {
        specialRepositories()
        google()
        mavenCentral()
    }
}

fun RepositoryHandler.specialRepositories() {
    // maven(url = "${System.getenv("HOME")!!}/.m2/local-repository")
    // mavenLocal()

    // maven("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/bootstrap")
    // maven("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/dev")
    // maven("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/temporary")
    // maven("https://maven.pkg.jetbrains.space/public/p/kotlinx-coroutines/maven")
    // maven("https://maven.pkg.jetbrains.space/kotlin/p/wasm/experimental")

    // maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    // maven("https://androidx.dev/storage/compose-compiler/repository/")

    // Kotest snapshot versions and dates (NOTE: The Kotest Gradle plugin is not published with snapshots):
    // https://s01.oss.sonatype.org/content/repositories/snapshots/io/kotest/kotest-framework-engine/
    // maven("https://s01.oss.sonatype.org/content/repositories/snapshots/") {
    //     name = "MavenCentralSnapshots"
    //     mavenContent { snapshotsOnly() }
    // }
}

refreshVersions {
    featureFlags {
        enable(de.fayard.refreshVersions.core.FeatureFlag.LIBS)
    }
}

rootProject.name = "kotlin-multiplatform-arena"
