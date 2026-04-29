import tapmoc.Severity

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.com.android.kotlin.multiplatform.library)
    alias(libs.plugins.com.gradleup.tapmoc)
    alias(libs.plugins.de.infix.testBalloon)
}

tapmoc {
    java(libs.versions.jdk.get().toInt().coerceAtLeast(libs.versions.org.junit.jupiter.jdk.get().toInt()))
    kotlin(libs.versions.org.jetbrains.kotlin.get())

    checkDependencies(Severity.ERROR)
}

kotlin {
    jvm()

    androidLibrary {
        namespace = "org.example.android.multiplatform.library"
        compileSdk = libs.versions.android.compileSdk.get().toInt()
        minSdk = libs.versions.android.minSdk.get().toInt()

        withHostTestBuilder {}.configure {
            // isIncludeAndroidResources = true
        }
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            managedDevices {
                localDevices {
                    @Suppress("UnstableApiUsage")
                    create("pixel2api30") {
                        // Use device profiles you typically see in Android Studio.
                        device = "Pixel 2"
                        // Use only API levels 27 and higher.
                        apiLevel = 30
                        // To include Google services, use "google".
                        systemImageSource = "aosp"
                    }
                }
            }
        }
    }

    sourceSets {
        commonTest {
            dependencies {
                implementation(libs.de.infix.testBalloon.framework.core)
            }
        }

        jvmTest {
            dependencies {
                implementation(libs.org.junit.jupiter.engine)
            }
        }

        named("androidHostTest") {
            dependencies {
                implementation(libs.de.infix.testBalloon.framework.core)
                implementation(libs.junit.junit4)
                implementation(libs.androidx.test.core)
            }
        }

        named("androidDeviceTest") {
            dependencies {
                implementation(libs.de.infix.testBalloon.framework.core)
                implementation(libs.androidx.test.runner)
            }
        }
    }
}
