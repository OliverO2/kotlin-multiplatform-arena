pluginManagement {
    plugins {
        kotlin("multiplatform") version "1.9.0-RC" apply false
    }
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    pluginManagement {
        repositories {
            gradlePluginPortal()
            kotlinDevelopmentRepositories()
            composeDevelopmentRepositories()
        }
    }
    repositories {
        google()
        mavenCentral()
        kotlinDevelopmentRepositories()
        composeDevelopmentRepositories()
    }
}

fun RepositoryHandler.kotlinDevelopmentRepositories() {
    maven("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/bootstrap")
    maven("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/dev")
    maven("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/temporary")
    maven("https://maven.pkg.jetbrains.space/public/p/kotlinx-coroutines/maven")
    maven("https://maven.pkg.jetbrains.space/kotlin/p/wasm/experimental")
}

fun RepositoryHandler.composeDevelopmentRepositories() {
    maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    maven("https://androidx.dev/storage/compose-compiler/repository/")
}

fun RepositoryHandler.localDevelopmentRepositories() {
    maven(url = "${System.getenv("HOME")!!}/.m2/local-repository")
    mavenLocal()
}

rootProject.name = "kotlin-multiplatform-arena"
