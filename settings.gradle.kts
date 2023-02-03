pluginManagement {
    plugins {
        kotlin("multiplatform") version "1.8.10" apply false
    }
    repositories {
        maven(url = "${System.getenv("HOME")!!}/.m2/local-repository")
        gradlePluginPortal()
    }
}

rootProject.name = "kotlin-multiplatform-arena"
