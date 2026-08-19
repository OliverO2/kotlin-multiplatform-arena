### Reproducer

* `./gradlew clean :multiplatform:jsBrowserTest`

Result:
``` 
> Task :multiplatform:jsTestTestDevelopmentExecutableCompileSync
Server start failed on port 9876: Error: Cannot find module 'mocha'
Require stack:
- /home/oliver/Repositories/experimental/Kotlin/Issues/kotlin-multiplatform-arena/build/js/node_modules/karma-mocha/lib/index.js
- /home/oliver/Repositories/experimental/Kotlin/Issues/kotlin-multiplatform-arena/build/js/node_modules/karma/lib/plugin.js
- /home/oliver/Repositories/experimental/Kotlin/Issues/kotlin-multiplatform-arena/build/js/node_modules/karma/lib/server.js
- /home/oliver/Repositories/experimental/Kotlin/Issues/kotlin-multiplatform-arena/build/js/node_modules/karma/lib/cli.js
- /home/oliver/Repositories/experimental/Kotlin/Issues/kotlin-multiplatform-arena/build/js/node_modules/karma/bin/karma
> Task :multiplatform:jsBrowserTest FAILED
```
