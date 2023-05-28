@file:Suppress("UNUSED_VARIABLE")

plugins {
    kotlin("multiplatform") version "1.9.0-Beta"
    kotlin("plugin.serialization") version "1.9.0-Beta"
    application
}

repositories {
    mavenLocal()
    mavenCentral()
}

kotlin {
    jvmToolchain(11)

    jvm {
        withJava() // WORKAROUND https://youtrack.jetbrains.com/issue/KT-42683 – "Could not find or load main class"
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.5.1")
            }
        }
    }
}

application {
    mainClass.set("MainKt")
}
