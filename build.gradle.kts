plugins {
    alias(libs.plugins.org.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.com.gradleup.compat.patrouille)
}

compatPatrouille {
    java(project.versionFromCatalog("jdk").toInt())
    kotlin(project.versionFromCatalog("org.jetbrains.kotlin"))
}

kotlin {
    compilerOptions {
        freeCompilerArgs.add("-Xcontext-parameters")
    }
    jvm {
        @OptIn(org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi::class)
        binaries {
            executable {
                mainClass.set("MainKt")
            }
        }
    }

    sourceSets {
        commonMain {
            dependencies {
            }
        }

        commonTest {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}

fun Project.versionFromCatalog(alias: String): String =
    the<VersionCatalogsExtension>().named("libs").findVersion(alias).get().displayName
