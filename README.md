### [1.9.0-Beta] Serialization: NPE at run time obtaining a serializer for a sealed class with a generic self-referencing property

With Kotlin 1.9.0-Beta, the following code fails at runtime:

```kotlin
import kotlinx.serialization.Serializable

@Serializable
class LazyReference<SpecificReferenceable> {
    var target: SpecificReferenceable? = null
}

@Serializable
sealed class MyReferenceable {
    var successor = LazyReference<MyReferenceable>()
}

fun main() {
    println("Hello from jvmMain – ${MyReferenceable.serializer()}")
}
```

Stack trace:
``` 
> Task :run FAILED
2 actionable tasks: 2 executed
Exception in thread "main" java.lang.ExceptionInInitializerError
	at MainKt.main(Main.kt:15)
	at MainKt.main(Main.kt)
Caused by: java.lang.NullPointerException
	at MyReferenceable$Companion.get$cachedSerializer(Main.kt:9)
	at MyReferenceable$Companion.serializer(Main.kt:9)
	at MyReferenceable.<clinit>(Main.kt:9)
	... 2 more
```

The code was doing fine with Kotlin 1.8.10.

### To reproduce

`./gradlew clean run`
