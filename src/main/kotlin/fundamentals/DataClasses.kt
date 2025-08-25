package fundamentals

data class Dog1(
    val name: String,
    val age: Int
)

fun main() {
    val pluto1 = Dog1("Pluto",4)
    val pluto2 = Dog1("Pluto",4)
    val rex = Dog1("Rex", 4)
    // Using () brackets, we destructure data class into variables
    val (puc) = Dog1("Puc", 4)

    println(pluto1 == pluto2) // true
    println(pluto1 == pluto1) // true
    println(pluto1 == rex) // false

    println(pluto1) // Dog(name=Pluto, age=4)
    println(puc) // Puc

    var dog = Dog1("Pluto", 7)
    val (name, age) = dog
    println(name) // Pluto
    println(age) // 7
//    // destructuring in Kotlin is based on position
//    val (age, name) = dog
//    println(age) // Pluto
//    println(name) // 7

    println(dog.copy()) // Dog(name=Pluto, age=7)
    println(dog.copy(age = 8)) // Dog(name=Pluto, age=8)
    println(dog.copy(name = "Neptune")) // Dog(name=Neptune, age=7)
}