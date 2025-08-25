package fundamentals

interface Animal

class Dog(val name: String) : Animal {
    fun retrieve(item: String) {
        println("Retrieving $item")
    }
}

class Cat(val name: String) : Animal {
    fun pet() {
        println("Mrr")
    }
}

//fun play(animal: Animal) {
//    val dog: Dog =
//        animal as Dog // Do that ONLY when you know an object is of the type you are casting to
//    dog.retrieve("stick")
//}
//fun play(animal: Animal) {
//    if (animal is Dog) {
//        animal.retrieve("stick")
//    } else {
//        println("I do not know how to play with this animal")
//    }
//}
fun play(animal: Animal) {
    when (animal) {
        is Dog -> animal.retrieve("stick")
        is Cat -> animal.pet()
    }
}

fun main() {
//    play(Dog("Rex")) // Retrieving stick
//    play(Cat("Garfield")) // ERROR!
//    play(Dog("Rex")) // Retrieving stick
//    play(Cat("Garfield")) // I do not know how to play with this ani
    play(Dog("Rex")) // Retrieving stick
    play(Cat("Garfield")) // Mrr
}