@file:Suppress("UNUSED_VARIABLE")

plugins {
    kotlin("multiplatform")
    id("de.infix.gradle-plugins.kotlin-multiplatform-js") version "0.2.0"
    application
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(11)

    jvm {
        withJava() // WORKAROUND https://youtrack.jetbrains.com/issue/KT-42683 – "Could not find or load main class"
    }

    js(IR) {
        useCommonJs()
        binaries.executable()
        browser()
    }

    sourceSets {
        val jvmMain by getting {
            dependencies {
            }
        }
        val jsMain by getting {
            dependencies {
            }
        }
    }
}

application {
    mainClass.set("MainKt")
}
