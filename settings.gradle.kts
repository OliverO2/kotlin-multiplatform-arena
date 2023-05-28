pluginManagement {
    repositories {
        maven(url = "${System.getenv("HOME")!!}/.m2/local-repository")
        mavenLocal()
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

rootProject.name = "kotlin-multiplatform-arena"
