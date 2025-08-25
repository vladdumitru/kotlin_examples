package fundamentals

fun main() {
    println(biggerOf(3, 1)) // 3
    println(biggerOf(10, 20)) // 20
    println(triangleArea(10.0, 20.0)) // 100.0
    println(factorial(1)) // 1
    println(factorial(2)) // 2
    println(factorial(3)) // 6
    println(factorial(4)) // 24
    println(factorial(5)) // 120
    println(factorial(6)) // 720
    //default arguments
    openBrowser("website1.com") // Opening website1.com
    openBrowser("website2.com") // Opening website2.com
    openBrowser("website3.com", true) // Opening website3.com in incognito mode
    cheer() // Hello, World
    cheer("Hi ") // Hi World
    cheer("Hi ", "Learner") // Hi Learner
    // named arguments
    cheer(how = "Hi ") // Hi World
    cheer(who = "Learner") // Hello, Learner
    cheer(how = "Hi ", who = "Learner") // Hi Learner
    cheer(who = "Learner", how = "Hi ") // Hi Learner
    printSurrounded("ABC")
    foo(baz = 1) // The default value bar = 0 is used; the default value can only be used by calling the function
// with named arguments
    fooLambda(1) { println("hello") }     // Uses the default value baz = 1
    fooLambda(qux = { println("hello") }) // Uses both default values bar = 0 and baz = 1
    fooLambda { println("hello") }        // Uses both default values bar = 0 and baz = 1
    fooLambda(bar = 1, baz = 2, qux = { println("hello") })
    foo(strings = *arrayOf("a", "b", "c"))  // * = the spread operator
    var list = asList(1, 2, 3)
    val a = arrayOf(1, 2, 3)
    list = asList(-1, 0, *a, 4)
    val b = intArrayOf(1, 2, 3) // IntArray is a primitive type array
    list = asList(-1, 0, *b.toTypedArray(), 4)

    val c = "abc".lastChar()
    println(c)

    val sum = listOf(1, 2, 3).sum()
    println(sum)    // 6

    println("abc".get(1)) // extension function is ignored as there is no override

    println(B().foo()) // 1
    println(B().foo(2)) // extension(2)
}

fun triangleArea(width: Double, height: Double): Double = width * height / 2

fun biggerOf(a: Int, b: Int): Int = if (a > b) a else b

//fun triangleArea(width: Double, height: Double): Double {
//    return width * height / 2
//}
//
//fun biggerOf(a: Int, b: Int): Int {
//    return if (a > b) a else b
//}

fun factorial(number: Int): Int {
//    var accumulator = 1
//
//    for (i in 1..number) {
//        accumulator = accumulator * i
//    }
//
//    return accumulator
    // recursion
    if (number <= 1) {
        return 1
    }
    return factorial(number - 1) * number
}

fun openBrowser(url: String, incognitoMode: Boolean = false) {
    println("Opening $url" + if (incognitoMode) " in incognito mode" else "")
}

fun cheer(how: String = "Hello, ", who: String = "World") {
    print("$how $who")
}

fun printSurrounded(value: String = "", prefix: String = "<", postfix: String = ">") {
    println("$prefix$value$postfix")
}

fun foo(
    bar: Int = 0,
    baz: Int,
) { /*...*/ }

fun fooLambda(
    bar: Int = 0,
    baz: Int = 1,
    qux: () -> Unit,
) { /*...*/ }

fun foo(vararg strings: String) { /*...*/ }

fun <T> asList(vararg ts: T): List<T> {
    val result = ArrayList<T>()
    for (t in ts) // ts is an Array
        result.add(t)
    return result
}

// fun String.lastChar(): Char = this.get(this.length - 1) // extension function
fun String.lastChar(): Char = get(length - 1) // extension function = static function defined in external class
// from java call it with Functions.lastChar("bcd")

fun List<Int>.sum(): Int { // extension function in List
    var result = 0
    for (i in this) {
        result += i
    }
    return result
}

fun String.get(index: Int) = '*' // extension is ignored

class B {
    fun foo() = 1
}
fun B.foo() = 2 // shadowed extension function
fun B.foo(i: Int) = "extension($i)" // overload





