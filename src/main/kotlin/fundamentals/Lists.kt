package fundamentals

import fundamentals.Gender.FEMALE
import fundamentals.Gender.MALE

fun main() {
    val list = listOf("A", "B", "C")
//    val list: List<String> = listOf("A", "B", "C")
    println(list) // [A, B, C]
    val ints: List<Int> = listOf(1, 2, 3)
    println(ints) // [1, 2, 3]
    println(list + "C") // [A, B, C]
    println(list + listOf("C", "D")) // [A, B, C, D]
    println(listOf("Z") + list) // [Z, A, B]
    println(list.size) // 3
    println(list.size == 0) // False
    println(list.isEmpty()) // False
    val empty: Set<Int> = setOf()
    println(empty.size == 0) // True
    println(empty.isEmpty()) // True
    println(list[0]) // A
    println(list[1]) // B
    println(list[2]) // C
    println(list.contains("A")) // true
    println(list.contains("Z")) // false
    println("A" in list) // true
    println("Z" in list) // false
    println("A" !in list) // false
    println("Z" !in list) // true
    for (letter in list) {
        print(letter)
    }

    val list1 = mutableListOf("A", "B")
    list1.add("C")
    println(list1) // [A, B, C]
    list1.remove("B")
    println(list1) // [A, C]

    val list2 = mutableListOf("A", "B", "C")
    list2[1] = "Z"
    println(list2) // [A, Z, C]

    println(listOf("a", "b", "c").joinToString(separator = "", prefix = "(", postfix = ")")) // (abc)
    val list3 = listOf("abc")
    println(list3.getOrNull(0)) // abc
    println(list3.getOrNull(1)) // null

    val employees: List<Employee> = listOf(Employee(City.BUCHAREST, 20), Employee(City.PRAGUE, 30))

    val ageFromPrague = employees.filter { it.city == City.PRAGUE }
        .map{ it.age }
        .average()
    println(ageFromPrague)

    val heroes = listOf(
        Hero("The Captain", 60, MALE),
        Hero("Frenchy", 42, MALE),
        Hero("The Kid", 9, null),
        Hero("Lady Lauren", 29, FEMALE),
        Hero("First Mate", 29, MALE),
        Hero("Sir Stephen", 37, MALE))

    println(heroes.last().name) // Sir Stephen
    println(heroes.lastOrNull()?.name) // Sir Stephen
    println(heroes.firstOrNull { it.age == 30 }?.name) // null
    println(heroes.firstOrNull { it.age == 60 }?.name) // The Captain
    //println(heroes.first { it.age == 30 }.name) // NoSuchElementException
    println(heroes.map { it.age }.distinct().size) // 5
    println(heroes.filter { it.age < 30 }.size) // 3

    val (youngest, oldest) = heroes.partition { it.age < 30 }
    println(oldest.size) // 3
    println(heroes.maxBy { it.age }?.name) // The Captain
    println(heroes.all { it.age < 50 }) // false
    println(heroes.any { it.gender == FEMALE }) // true

    val mapByAge: Map<Int, List<Hero>> =
        heroes.groupBy { it.age }
    val (age, group) = mapByAge.maxBy { (_, group) ->
        group.size
    }!!
    println(age)  // 29

    val mapByName: Map<String, Hero> =
        heroes.associateBy { it.name }
    mapByName["Frenchy"]?.age // 42
    mapByName.getValue("Frenchy").age // 42
    mapByName["unknown"]?.age // null
    //mapByName.getValue("unknown").age // NullPointerException

    val mapByName2 = heroes.associateBy { it.name }
    val unknownHero = Hero("Unknown", 0, null)
    mapByName2.getOrElse("unknown") { unknownHero }.age // 0

    val (first, second) = heroes
        .flatMap { heroes.map { hero -> it to hero } }
        .maxBy { it.first.age - it.second.age }!!
    println(first.name)

    val list4 = listOf(1, 2, 3, 4)
    fun isEven(i: Int) = i % 2 == 0
    println(list4.filter(::isEven)) // [2, 4]
    println(list4.any(::isEven)) // true
}

data class Employee(
    val city: City, val age: Int
)

enum class City {
    PRAGUE,
    BUCHAREST,
    SOFIA
}

enum class Gender { MALE, FEMALE }

data class Hero(
    val name: String,
    val age: Int,
    val gender: Gender?
)