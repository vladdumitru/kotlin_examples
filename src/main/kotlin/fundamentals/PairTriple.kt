package fundamentals

class PairTriple {

    fun main() {
        val pair1 = Pair(1.0, 'A')
        println(pair1.first) // 1.0
        println(pair1.second) // A
        val (number1, letter1) = pair1
        // the type of number is Double
        // the type of letter is Char
        println(number1) // 1.0
        println(letter1) // A

        val pair2 = 1.0 to 'A'
        println(pair2.first) // 1.0
        println(pair2.second) // A
        val (number2, letter2) = pair2
        println(number2) // 1.0
        println(letter2) // A

        val pair3 = Triple(1F, "ABC", true)
        println(pair3.first) // 1.0
        println(pair3.second) // ABC
        println(pair3.third) // true
        val (number, letters, boolean) = pair3
        // the type of number is Double
         // the type of letters is Char
         // the type of boolean is Boolean
        println(number) // 1.0
        println(letters) // ABC
        println(boolean) // true
    }
}