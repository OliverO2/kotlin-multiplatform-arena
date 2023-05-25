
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
