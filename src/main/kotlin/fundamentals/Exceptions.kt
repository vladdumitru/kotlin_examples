package fundamentals

class MyError: Throwable("Some message")

fun someFunction() {
    throw MyError()
    println("Will not be printed")
}

fun findClusters(number: Int) {
    if (number < 1) throw IllegalArgumentException("The number of clusters cannot be smaller than 1, it is $number")
    // ...
}

var userName = ""

fun printUserName() {
    if (userName == "") throw IllegalStateException("User name must not be empty")
    // ...
}

fun main() {
    try {
        someFunction()
        println("Will not be printed")
    } catch (e: Throwable) {
        println("Caught $e") // Caught MyError: Some message
    } finally {
        println("Finally block was called") // Finally block was called
    }
    println("After finally")

    println(extractNumber("123"))
    println(extractNumber("1a2"))

    println(getPercentage(89))
    //  println(getPercentage(200)) // IllegalArgumentException: A percentage value must be between 0 and 100: 200

    getAnswer() eq 42
    getAnswer() eq 43
}

fun getPercentage(number: Int): Int {
    val percentage =
        if (number in 0..100)
            number
        else
            throw IllegalArgumentException("A percentage value must be between 0 and 100: $number")
    return percentage
}

@Throws(NumberFormatException::class)
fun extractNumber(string: String): Int {
    val number = try {
        Integer.parseInt(string)
    } catch (e: NumberFormatException) {
        // throws e
        null
    }
    return number ?: 0
}

infix fun <T> T.eq(other: T) {
    if (this == other) println("OK")
    else println("ERROR: $this != $other")
}

fun getAnswer() = 42