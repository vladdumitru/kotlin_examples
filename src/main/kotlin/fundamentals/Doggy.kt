package fundamentals//open class Doggy(val name: String)
//
//class Labrador(name: String) : Doggy(name)
//
//fun main() {
//    val lab = Labrador("Coco")
//    println(lab.name) // Coco
//}

open class Doggy(val breed: String)

class Labrador(val name: String) : Doggy("Labrador Retriever") // Here we call animals' constructor

fun main() {
    val lab = Labrador("Coco")
    println(lab.name) // Coco
    println(lab.breed) // Labrador Retriever
}