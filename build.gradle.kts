@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.com.gradleup.tapmoc)
    alias(libs.plugins.org.jetbrains.kotlin.plugin.power.assert)
    alias(libs.plugins.de.infix.testBalloon)
}

tapmoc {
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

    linuxX64()

    js {
        nodejs()
        browser()
    }

    wasmJs {
        nodejs()
        browser()
    }

    wasmWasi {
        nodejs()
    }

    sourceSets {
        commonMain {
            dependencies {
            }
        }

        commonTest {
            dependencies {
                implementation(libs.de.infix.testBalloon.framework.core)
                implementation(kotlin("test"))
            }
        }
    }
}

fun Project.versionFromCatalog(alias: String): String =
    the<VersionCatalogsExtension>().named("libs").findVersion(alias).get().displayName
