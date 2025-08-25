package fundamentals//fun main() {
//    for (i in 1..5) {
//        val numberOfSpaces = i - 1;
//        for (j in 1..numberOfSpaces) {
//            print(" ")
//        }
//        val numberOfStars = 6 - i;
//        for (j in 1.. numberOfStars) {
//            print("*")
//        }
//        println()
//    }
//}

//fun main() {
//    for (i in 9 downTo 1 step 2) {
//        var numberOfSpaces = (9 - i)/2;
//        val numberOfStars = i
//        for (j in 1..numberOfSpaces) {
//            print(" ")
//        }
//        for (j in 1.. numberOfStars) {
//            print("*")
//        }
//        for (j in 1..numberOfSpaces) {
//            print(" ")
//        }
//        println()
//    }
//}

//fun main() {
//    for (i in 1..5) {
//        val numberOfSpaces = i - 1
//        for (j in 1..numberOfSpaces) {
//            print(" ")
//        }
//        val numberOfStars = 11 - i * 2
//        for (j in 1..numberOfStars) {
//            print("*")
//        }
//        println()
//    }
//}

fun main() {
    for (i in 1 until 5) {
        val numberOfSpaces = 5 - i
        for (j in 1..numberOfSpaces) {
            print(" ")
        }
        val numberOfStars = i
        for (j in 1..numberOfStars) {
            print("*")
        }
        println()
    }
    for (i in 1..5) {
        val numberOfSpaces = i - 1
        for (j in 1..numberOfSpaces) {
            print(" ")
        }
        val numberOfStars = 6 - i
        for (j in 1..numberOfStars) {
            print("*")
        }
        println()
    }
}