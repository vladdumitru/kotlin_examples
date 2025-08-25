package fundamentals

fun main() {
    val capitals = mapOf("USA" to "Washington", "Poland" to "Warsaw", "Ukraine" to "Kyiv")
    //    val capitals = mapOf(
    //        Pair("USA", "Washington"),
    //        Pair("Poland", "Warsaw"),
    //        Pair("Ukraine", "Kyiv")
    //    )
    println(capitals) // {USA=Washington, Poland=Warsaw, Ukraine=Kyiv}

    val alphabet: Map<Char, Int> = mapOf('A' to 1, 'B' to 2, 'C' to 3)
    println(alphabet) // {A=1, B=2, C=3}
    val number: Int? = alphabet['A']
    println(number) // 1
    println(alphabet['B']) // 2
    println(alphabet['&']) // null

    val map1 = mapOf('A' to "Alex", 'B' to "Bob")
    val map2 = map1 + ('C' to "Celina")
    println(map1) // {A=Alex, B=Bob}
    println(map2) // {A=Alex, B=Bob, C=Celina}
    val map3 = mapOf('D' to "Daniel", 'E' to "Ellen")
    val map4 = map2 + map3
    println(map3) // {D=Daniel, E=Ellen}
    println(map4) // {A=Alex, B=Bob, C=Celina, D=Daniel, E=Ellen}

    val map5 = mapOf('A' to "Alex", 'B' to "Bob")
    val map6 = map5 + ('B' to "Barbara")
    println(map5) // {A=Alex, B=Bob}
    println(map6) // {A=Alex, B=Barbara}

    val map7 = mapOf('A' to "Alex", 'B' to "Bob")
    val map8 = map7 - 'B'
    println(map7) // {A=Alex, B=Bob}
    println(map8) // {A=Alex}

    println('A' in map7) // true
    println('Z' in map7) // false
    println(map7.size) // 2

    for (entry in map7) {
        println("${entry.key} is for ${entry.value}")
        // A is for Alex
        // B is for Bob
    }

    val map: MutableMap<Char, String> = mutableMapOf('A' to "Alex", 'B' to "Bob")
    map.put('C', "Celina")
    map['D'] = "Daria"
    println(map) // {A=Alex, B=Bob, C=Celina, D=Daria}
    map.remove('B')
    println(map) // {A=Alex, C=Celina, D=Daria}
}