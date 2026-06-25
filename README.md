### Gradle isolated projects

#### OK without JS and Wasm targets

* Setting `val useJsAndWasm = false` in `multiplatform/build.gradle.kts`
* `./gradlew help -Dorg.gradle.unsafe.isolated-projects=true --warn`

#### Failing with JS and Wasm targets

* Setting `val useJsAndWasm = true` in `multiplatform/build.gradle.kts`
* `./gradlew help -Dorg.gradle.unsafe.isolated-projects=true --warn`

```
Configuration cache problems found in this build.

43 problems were found storing the configuration cache, 13 of which seem unique.
- Build file 'multiplatform/build.gradle.kts': Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
- Build file 'multiplatform/build.gradle.kts': Project ':multiplatform' cannot access 'Project.plugins' functionality on another project ':'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsPlugin': Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsRootPlugin': Project ':' cannot access 'Project.afterEvaluate' functionality on subprojects via 'allprojects'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsRootPlugin': Project ':' cannot access 'Project.state' functionality on subprojects via 'allprojects'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.js.npm.NpmResolverPlugin': Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.js.npm.NpmResolverPlugin': Project ':multiplatform' cannot access 'Project.plugins' functionality on another project ':'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.wasm.binaryen.BinaryenPlugin': Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.wasm.nodejs.WasmNodeJsPlugin': Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.wasm.nodejs.WasmNodeJsRootPlugin': Project ':' cannot access 'Project.afterEvaluate' functionality on subprojects via 'allprojects'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.wasm.nodejs.WasmNodeJsRootPlugin': Project ':' cannot access 'Project.state' functionality on subprojects via 'allprojects'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.wasm.npm.WasmNpmResolverPlugin': Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
- Plugin class 'org.jetbrains.kotlin.gradle.targets.wasm.npm.WasmNpmResolverPlugin': Project ':multiplatform' cannot access 'Project.plugins' functionality on another project ':'

See the complete report at file:///___/kotlin-multiplatform-arena/build/reports/configuration-cache/drgdlvz8w2ges7ff9n1fdwuw3/c7k0z745y9epsnl4qo1exspf9/configuration-cache-report.html
> Project ':multiplatform' cannot access 'Project.plugins' functionality on another project ':'
> Project ':' cannot access 'Project.state' functionality on subprojects via 'allprojects'
> Project ':' cannot access 'Project.afterEvaluate' functionality on subprojects via 'allprojects'
> Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
> Project ':multiplatform' cannot access 'Project.extensions' functionality on another project ':'
```
