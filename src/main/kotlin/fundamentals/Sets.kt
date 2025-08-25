package fundamentals

fun main() {
    val set0: Set<Char> = setOf('A', 'B', 'C')
    println(set0) // [A, B, C]
    val ints: Set<Long> = setOf(1L, 2L, 3L)
    println(ints) // [1, 2, 3]

    val set1 = setOf('A', 'B')
    println(set1 + 'C') // [A, B, C]
    println(set1 + setOf('C', 'D')) // [A, B, C, D]
    println(setOf('Z') + set1) // [Z, A, B]
    println(set1.size) // 3
    println(set1.size == 0) // false
    println(set1.isEmpty()) // false

    val empty: Set<Int> = setOf()
    println(empty.size == 0) // true
    println(empty.isEmpty()) // true

    val set = setOf('A', 'B', 'C')
    println(set + 'B') // [A, B, C]
    println(set + setOf('B', 'D')) // [A, B, C, D]

    val list = listOf('A', 'B', 'C')
    println(list + 'B') // [A, B, C, B]
    println(list + listOf('B', 'D')) // [A, B, C, B, D]

    val set2 = setOf('A', 'B', 'A')
    println(set2) // [A, B]

    val set3 = setOf(fundamentals.User0("A"), fundamentals.User0("A"))
    println(set3 + fundamentals.User0("A")) // [User0@5b6f7412, User@27973e9b, User0@312b1dae]

    val set4 = setOf(fundamentals.User1("A"), fundamentals.User1("A"))
    println(set4 + fundamentals.User1("A")) // [User1(name=A)]

    val letters = setOf('A', 'B', 'C')
    println(letters.contains('A')) // true
    println(letters.contains('Z')) // false
    println('A' in letters) // true
    println('Z' in letters) // false
    println('A' !in letters) // false
    println('Z' !in letters) // true

    for (letter in letters) {
        print(letter)
    }

    val set5 = mutableSetOf('A', 'B')
    set5.add('C')
    println(set5) // [A, B, C]
    set5.remove('B')
    println(set5) // [A, C]
}

class User0(val name: String)

data class User1(val name: String)