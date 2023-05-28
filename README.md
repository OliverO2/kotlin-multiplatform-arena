### Serialization: NPE at run time when accessing a delegating property of a deserialized object

With Kotlin 1.9.0-Beta, the following code fails at runtime:

```kotlin
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.reflect.KProperty

@Serializable
open class LazyReference<Target> {
    private var target: Target? = null

    operator fun getValue(thisRef: Any?, property: KProperty<*>): Target? {
        return target
    }

    operator fun setValue(thisRef: Any?, property: KProperty<*>, value: Target?) {
        target = value
    }
}

@Serializable
class SimpleClass(val content: String)

@Serializable
class ClassWithDelegate(val id: String) {

    private var _component = LazyReference<SimpleClass>()
    var component: SimpleClass? by _component // <- NPE accessing property of deserialized object

    constructor(
        id: String,
        component: SimpleClass?
    ) : this(id) {
        this.component = component
    }
}

fun main() {
    val json = Json {}
    val originalComponent = ClassWithDelegate("id", SimpleClass("content"))
    val encodedComponent = json.encodeToString(originalComponent)
    val decodedComponent = json.decodeFromString<ClassWithDelegate>(encodedComponent)
    assert(decodedComponent.component?.content == originalComponent.component?.content)
}
```

Stack trace:
``` 
Exception in thread "main" java.lang.NullPointerException
	at ClassWithDelegate.getComponent(Main.kt:26)
	at MainKt.main(Main.kt:46)
	at MainKt.main(Main.kt)
```

### Observations

* Examining the object state in the debugger right before the NPE is thrown shows that `component$delegate = null`. It seems that the delegate itself is not constructed correctly during deserialization.

* The code is doing fine with Kotlin 1.8.21.

* A possible workaround with 1.9.0-Beta is to replace the delegating property with explicit getter and setter:
    ```kotlin
        var component: SimpleReferenceable?
            get() = _component.getValue(this, ::component)
            set(value) = _component.setValue(this, ::component, value)
    ``` 

### To reproduce

`./gradlew clean run`
