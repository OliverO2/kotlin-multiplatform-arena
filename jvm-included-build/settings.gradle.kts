@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    pluginManagement {
        repositories {
            commonRepositories()
            gradlePluginPortal()
        }
    }
    repositories {
        commonRepositories()
    }

    versionCatalogs.create("libs") {
        from(files("../gradle/libs.versions.toml"))
    }
}

fun RepositoryHandler.commonRepositories() {
    System.getProperty("user.home")?.let { home ->
        maven(url = uri("$home/.m2/local-repository"))
    }
    mavenCentral()
    maven("https://packages.jetbrains.team/maven/p/kt/bootstrap")
    google()
    maven("https://central.sonatype.com/repository/maven-snapshots/")
    maven("https://storage.googleapis.com/gradleup/m2/")
}

rootProject.name = rootDir.name
