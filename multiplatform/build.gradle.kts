@file:OptIn(ExperimentalWasmDsl::class)

import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.com.gradleup.tapmoc)
    alias(libs.plugins.org.jetbrains.kotlin.plugin.power.assert)
    alias(libs.plugins.de.infix.testBalloon)
}

tapmoc {
    java(libs.versions.jdk.get().toInt())
    kotlin(libs.versions.org.jetbrains.kotlin.get())
}

kotlin {
    jvm {
        @OptIn(org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi::class)
        binaries {
            executable {
                mainClass.set("MainKt")
            }
        }
    }

    linuxX64()

    val useJsAndWasm = true

    if (useJsAndWasm) {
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
    }

    sourceSets {
        commonMain {
            dependencies {
            }
        }

        commonTest {
            dependencies {
                implementation(libs.de.infix.testBalloon.framework.core)
            }
        }
    }
}
