package fundamentals

@Throws(ArithmeticException::class)
fun divide(a: Int, b: Int): Int {
    return a / b
}

@Throws(IllegalArgumentException::class)
fun findClusters1(number: Int) {
    if (number < 1) throw IllegalArgumentException("The number of clusters cannot be smaller than 1, it is $number")
    // ...
}

annotation class MyAnnotation(val someDescription: String)

@MyAnnotation("Class annotation")
class A(
    @MyAnnotation("Constructor property annotation")
    val a: Int
) {
    @MyAnnotation("Method annotation")
    fun b() {
    }
}