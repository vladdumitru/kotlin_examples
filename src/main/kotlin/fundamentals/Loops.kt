package fundamentals//fun main(args: Array<String>) {
//    val num = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10 )
//    println("The Numbers in the list are as follows:")
//    for(item in num)
//    {
//        println(item)
//    }
//}

//fun main(args: Array<String>) {
//    println("Program to print number from 1 to 10")
//    var num = 1
//    while(num <= 10)
//    {
//        println(num)
//        num++
//    }
//}

//fun main(args: Array<String>) {
//    println("Program to print number from 1 to 15")
//    var num = 1
//    do
//    {
//        println(num)
//        num++
//    }
//    while(num <= 15);
//}


//fun main(args: Array<String>) {
//    var number = 6
//    var factorial = 1
//    do {
//        factorial *= number
//        number--
//    }while(number > 0)
//    println("Factorial of 6 is $factorial")
//}

fun main() {
    val array = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
//    for (i in array.indices) {
//        println(array[i])
//    }
    for ((index, value) in array.withIndex()) {
        println("the element at $index is $value")
    }

    val list = listOf("a", "b", "c")
    for (s in list) {
        print(s)  // abc
    }
    println()
    for ((index, element) in list.withIndex()) {
        println("$index: $element")  // 0:a
    }
    for (i in 1..9) {
        print(i) // 123456789
    }
    println()
    for (i in 1 until 9) {
        print(i) // 12345678
    }
    println()
    for (i in 9 downTo 1 step 2) {
        print(i) // 97531
    }
    println()
    for (ch in "abc") {
        print(ch + 1) // bcd
    }
    println()
    for (c in '0' until '9') {
        print(c)  // 012345678
    }
    println()
    val map = mapOf(1 to "one", 2 to "two", 3 to "three")
    for ((key, value) in map) {
        println("$key = $value") // 1 = one
    }
    println(isLetter('z'))
    println(isLetter('*'))
    println(isNotDigit('c')) // true
    println(recognize('$'))

    val intRange: IntRange = 1..10
    val anotherIntRange: IntRange = 1 until 10
    val charRange: CharRange = 'a'..'z'
    val stringRange: ClosedRange<String> = "ab".."az"
    // val dateRange: ClosedRange<MyDate> = startDate..endDate
    println("Kotlin" in setOf("Java", "Scala")) // false
    println("Kotlin" in "Java".."Scala") // true

    println("isValidIdentifier")
    println(isValidIdentifier("name"))   // true
    println(isValidIdentifier("_name"))  // true
    println(isValidIdentifier("_12"))    // true
    println(isValidIdentifier(""))       // false
    println(isValidIdentifier(" "))      // false
    println(isValidIdentifier(" a1"))    // false
    println(isValidIdentifier("012"))    // false
    println(isValidIdentifier("no$"))    // false
    println("isValidIdentifier1")
    println(isValidIdentifier1("name"))   // true
    println(isValidIdentifier1("_name"))  // true
    println(isValidIdentifier1("_12"))    // true
    println(isValidIdentifier1(""))       // false
    println(isValidIdentifier1(" "))      // false
    println(isValidIdentifier1(" a1"))    // false
    println(isValidIdentifier1("012"))    // false
    println(isValidIdentifier1("no$"))    // false
}

fun isLetter(c: Char): Boolean = c in 'a'..'z' || c in 'A'..'Z'
fun isNotDigit(c: Char): Boolean = c !in '0'..'9' // c.isDigit()
fun recognize(c: Char) = when (c) {
    in '0'..'9' -> "It's a digit!"
    in 'a'..'z', in 'A'..'Z' -> "It's a letter!"
    else -> "I don't know"
}

fun isValidIdentifier(s: String): Boolean {
    var result = true
    if (s.isEmpty()) return false
    for ((index,value) in s.withIndex()) {
        if (index == 0 && (!value.isLetter() && value != '_')) {
            result = false
        }
        if (!value.isLetter() && !value.isDigit() && value != '_') {
            result = false
        }
    }
    return result
}

fun isValidIdentifier1(s: String): Boolean {
    fun isValidCharacter(c: Char) = c == '_' || c.isLetterOrDigit()
    if (s.isEmpty() || s[0].isDigit()) return false
    for (c in s) {
        if (!isValidCharacter(c)) return false
    }
    return true
}