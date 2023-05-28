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

    // Possible workaround:
    // var component: SimpleReferenceable?
    //     get() = _component.getValue(this, ::component)
    //     set(value) = _component.setValue(this, ::component, value)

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
