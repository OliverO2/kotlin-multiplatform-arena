plugins {
    // https://github.com/Splitties/refreshVersions/releases
    // WORKAROUND Gradle 9 incompatibility – https://github.com/Splitties/refreshVersions/issues/735
    // id("de.fayard.refreshVersions") version "0.60.5"
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    pluginManagement {
        repositories {
            mavenCentral()
            specialRepositories()
            gradlePluginPortal()
        }
    }
    repositories {
        mavenCentral()
        specialRepositories()
    }
}

fun RepositoryHandler.specialRepositories() {
    System.getProperty("user.home")?.let { home ->
        maven(url = uri("$home/.m2/local-repository"))
    }
    // maven("https://redirector.kotlinlang.org/maven/dev")
    maven("https://packages.jetbrains.team/maven/p/kt/bootstrap")
    // google()
}

// WORKAROUND Gradle 9 incompatibility – https://github.com/Splitties/refreshVersions/issues/735
// refreshVersions {
//     featureFlags {
//         enable(de.fayard.refreshVersions.core.FeatureFlag.LIBS)
//     }
// }

rootProject.name = "kotlin-multiplatform-arena"
