package fundamentals

fun consume(a: Any) {
    if (a is String) {
        println(a.length) // the type of a is String
    }
    if (a is Int) {
        println(a * 10) // the type of a is Int
    }
}

fun consumeString(a: String?) {
    if (a != null) {
        println(a.length) // the type of a is String
    } else {
        println("Cannot handle null")
    }
}

fun consumeA(a: String?) {
    if (a == null || a.length == 0) return // after || a is smart-casted to String
    println(a.length) // the type of a is String
}

var a: String? = null

fun main() {
    consume("ABC") // 3
    consume(10) // 100

    consumeString("ABC") // 3
    consumeString(null) // Cannot handle null

    consumeA("ABC") // 3
    consumeA(null)
    consumeA("")

    a = "Sam"
    if (a != null) {
        //println(a.length) // COMPILATION ERROR, smart-casting not allowed
    }

    val x:Any = 23
    val y: String = x as String
    when (x) {
        is Int -> print(x + 1)
        is String -> print(x.length + 1)
        is IntArray -> print(x.sum())
    }

    val z: String? = y as String?

    val t: String? = z as? String // safe cast operator as?, which returns null on failure
}