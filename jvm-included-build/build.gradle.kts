@file:Suppress("ktlint:standard:no-wildcard-imports")

import de.infix.testBalloon.framework.shared.internal.DebugLevel
import tapmoc.Severity

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.jvm)
    alias(libs.plugins.com.gradleup.tapmoc)
    alias(libs.plugins.org.jetbrains.kotlin.plugin.power.assert)
    alias(libs.plugins.de.infix.testBalloon)
}

tapmoc {
    java(libs.versions.jdk.get().toInt())
    kotlin(libs.versions.org.jetbrains.kotlin.get())

    for (configurationName in listOf(
        "testAnnotationProcessor",
        "testApi",
        "testApiDependenciesMetadata",
        "testCompileClasspath",
        "testCompileOnly",
        "testCompileOnlyDependenciesMetadata",
        "testImplementation",
        "testImplementationDependenciesMetadata",
        "testIntransitiveDependenciesMetadata",
        "testKotlinScriptDef",
        "testKotlinScriptDefExtensions",
        "testResultsElementsForTest",
        "testRuntimeClasspath",
        "testRuntimeOnly"
    )) {
        checkKotlinMetadata(configurationName, Severity.WARNING)
    }
}

dependencies {
    testImplementation(libs.de.infix.testBalloon.framework.core)
}

// testBalloon {
//     debugLevel = DebugLevel.BASIC
// }

// configurations.forEach { println(">>> $it") }
