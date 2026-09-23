import de.infix.testBalloon.framework.shared.internal.DebugLevel

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.jvm)
    alias(libs.plugins.com.gradleup.tapmoc)
    alias(libs.plugins.org.jetbrains.kotlin.plugin.power.assert)
    alias(libs.plugins.de.infix.testBalloon)
}

tapmoc {
    java(libs.versions.jdk.get().toInt())
    kotlin(libs.versions.org.jetbrains.kotlin.get())
    checkDependencies()
}

dependencies {
    testImplementation(libs.de.infix.testBalloon.framework.core)
}

testBalloon {
    debugLevel = DebugLevel.BASIC
}
