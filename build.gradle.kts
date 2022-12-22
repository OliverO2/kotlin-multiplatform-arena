@file:Suppress("UNUSED_VARIABLE")

plugins {
    id("de.infix.gradle-plugins.kotlin-multiplatform-js") version "0.1.4"
    kotlin("multiplatform")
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
