package fundamentals

fun main() {
    val something: Any = "ABC" // or 123, 0.1, true
    when (something) {
        is String -> println("This is String")
        is Int -> println("This is Int")
        is Double -> println("This is Double")
        is Boolean -> println("This is Boolean")
        }
    println(something)

    val any = "Hello"
    if (any is String) {
        any.uppercase()
    }
//    println((any as? String)?.uppercase())
//    val s = if (a is String) a else null
//    val b: String? = a as? String

    val s = "abc"
    println(s as? Int) // null = safe cast
    println(s as Int?) // throws ClassCastException
}