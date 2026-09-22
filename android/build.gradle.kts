import de.infix.testBalloon.framework.shared.internal.DebugLevel

plugins {
    alias(libs.plugins.com.android.application)
    alias(libs.plugins.org.jetbrains.kotlin.android)
    alias(libs.plugins.de.infix.testBalloon)
    alias(libs.plugins.com.gradleup.tapmoc)
}

tapmoc {
    java(libs.versions.jdk.get().toInt())
    kotlin(libs.versions.org.jetbrains.kotlin.get())
}

android {
    namespace = "org.example.android"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        applicationId = "org.example.android"
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        @Suppress("UnstableApiUsage")
        testOptions {
            animationsDisabled = true
            managedDevices {
                localDevices {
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

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1,LICENSE*.md}"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
        }
    }
}

dependencies {
    testImplementation(libs.de.infix.testBalloon.framework.core)
    testImplementation(libs.junit.junit4)
    testImplementation(libs.androidx.test.core)

    androidTestImplementation(libs.de.infix.testBalloon.framework.core)
    androidTestImplementation(libs.androidx.test.runner)
}

afterEvaluate {
    val generateTestBalloonEntryPoint = tasks.named("generateTestBalloonEntryPoint")
    for (taskName in listOf(
        "lintAnalyzeDebugUnitTest",
        "lintAnalyzeDebugAndroidTest",
        "generateDebugUnitTestLintModel",
        "generateDebugAndroidTestLintModel"
    )) {
        tasks.named(taskName) {
            dependsOn(generateTestBalloonEntryPoint)
        }
    }
}
