plugins {
    alias(libs.plugins.org.jetbrains.kotlin.multiplatform) apply false
    alias(libs.plugins.org.jetbrains.kotlin.jvm) apply false
    alias(libs.plugins.org.jetbrains.kotlin.android) apply false
    alias(libs.plugins.com.gradleup.tapmoc) apply false
    alias(libs.plugins.org.jetbrains.kotlin.plugin.power.assert) apply false
    alias(libs.plugins.de.infix.testBalloon) apply false
    alias(libs.plugins.com.android.application) apply false
    alias(libs.plugins.com.android.kotlin.multiplatform.library) apply false
}

println("Using Gradle version: ${gradle.gradleVersion}")
