@file:Suppress("UNUSED_VARIABLE")

plugins {
    kotlin("multiplatform") version "1.6.20-M1"
    application
}

repositories {
    mavenCentral()
}

kotlin {
    jvm {
        compilations.all {
            kotlinOptions {
                jvmTarget = "1.8"
                freeCompilerArgs += listOf("-Xcontext-receivers")
            }
        }
        withJava()
    }
    sourceSets {
        val jvmMain by getting
        val jvmTest by getting
    }
}

application {
    mainClass.set("MainKt")
}
