@file:Suppress("UNUSED_VARIABLE")

plugins {
    kotlin("multiplatform") version "1.7.10"
    application
}

repositories {
    mavenCentral()
}

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(11))
}

kotlin {
    jvm {
        withJava() // WORKAROUND https://youtrack.jetbrains.com/issue/KT-42683 – "Could not find or load main class"
    }

    js(IR) {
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
