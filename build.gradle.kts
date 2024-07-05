import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.plugin.KotlinSourceSet
import org.jetbrains.kotlin.gradle.targets.js.dsl.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig

plugins {
    alias(libs.plugins.org.jetbrains.kotlin.multiplatform)
    alias(libs.plugins.de.infix.gradle.plugins.kotlin.multiplatform.js)
    alias(libs.plugins.io.kotest.multiplatform)
}

kotlin {
    jvmToolchain(11)

    jvm {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        mainRun {
            mainClass = "MainKt"
        }
    }

    js {
        binaries.executable()
        browser()
        nodejs()
    }

    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        binaries.executable()
        browser {
            commonWebpackConfig {
                devServer = (devServer ?: KotlinWebpackConfig.DevServer()).apply {
                    static = (static ?: mutableListOf()).apply {
                        // Serve sources to debug inside browser
                        add(project.rootDir.path)
                        add(project.projectDir.path + "/commonMain/")
                    }
                }
            }
        }
        nodejs()
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
                implementation(libs.io.kotest.kotest.assertions.core)
                // implementation(libs.io.kotest.kotest.framework.engine)
            }
        }

        val jvmTest by getting {
            dependencies {
                // implementation(libs.org.jetbrains.kotlinx.kotlinx.coroutines.debug)
                implementation(libs.io.kotest.kotest.runner.junit5)
            }
        }
    }
}

tasks.withType<Test>().configureEach {
    // https://docs.gradle.org/current/userguide/java_testing.html
    // NOTE: Tests launched via the Kotest IntelliJ plugin will ignore the Gradle configuration.
    // https://kotest.io/docs/intellij/intellij-properties.html
    useJUnitPlatform()
    maxHeapSize = "8G"
}

tasks {
    register("sourceSetDependencies") {
        group = "help"
        doLast {
            println("---\ntitle: Source Set Dependencies\n---\nclassDiagram")
            val dependersDependees = HashMap<KotlinSourceSet, HashSet<KotlinSourceSet>>()
            for (target in kotlin.targets.sortedBy { it.name }) {
                for (compilation in target.compilations) {
                    if (target.platformType.name != "common") {
                        println("  class ${compilation.defaultSourceSet.name}")
                        println(
                            "  ${compilation.defaultSourceSet.name}" +
                                " : ${target.platformType.name}[${compilation.name}] target"
                        )
                    }
                    for (dependeeSourceSet in compilation.allKotlinSourceSets.sortedBy { it.name }) {
                        for (dependerSourceSet in dependeeSourceSet.dependsOn.sortedBy { it.name }) {
                            if (dependersDependees[dependerSourceSet]?.contains(dependeeSourceSet) != true) {
                                dependersDependees.computeIfAbsent(dependerSourceSet) { HashSet() }
                                    .add(dependeeSourceSet)
                                println("    ${dependerSourceSet.name} <|-- ${dependeeSourceSet.name}")
                            }
                        }
                    }
                }
            }
        }
    }
}
