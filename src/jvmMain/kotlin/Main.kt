fun main() {
    println("Hello from jvmMain")
    with(MyContext("top-level")) {
        b()
    }
}

data class MyContext(val name: String)

context(myContext: MyContext)
fun a() {
    println("a: $myContext")
}

context(myContext: MyContext)
fun b() {
    println("b: $myContext")
    with(MyContext("sub-b")) {
        a()
    }
}
