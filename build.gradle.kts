plugins {
    kotlin("multiplatform")
    application
}

kotlin {
    jvmToolchain(11)

    jvm {
        withJava() // WORKAROUND https://youtrack.jetbrains.com/issue/KT-42683 – "Could not find or load main class"
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
            }
        }
    }
}

application {
    mainClass.set("MainKt")
}
