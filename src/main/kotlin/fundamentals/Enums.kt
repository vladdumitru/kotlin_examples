package fundamentals

enum class PizzaSizes {
    SMALL,
    MEDIUM,
    LARGE,
    EXTRALARGE
}

enum class PizzaSize(
    val sizeInCm: Int
) {
    SMALL(15),
    MEDIUM(20),
    LARGE(25),
    EXTRALARGE(30)
}

enum class Letter(val smallLetter: Char) {
    A('a'),
    B('b'),
    C('c'),
}

fun printSize(pizzaSize: PizzaSize) {
    println("$pizzaSize is ${pizzaSize.sizeInCm} cm")
}

fun constructLabel(role: String, name: String): String {
    return when (role) {
        "ceo" -> "The boss"
        "manager" -> "Manager $name"
        "worker" -> name
        else -> "Unknown role"
    }
}

enum class Role0 {
    CEO,
    MANAGER,
    WORKER
}

fun constructLabelEnum(role: Role0, name: String): String {
    return when (role) {
        Role0.CEO -> "The boss"
        Role0.MANAGER -> "Manager $name"
        Role0.WORKER -> name
    }
}

sealed class Role
class CeoRole(): Role()
class ManagerRole(val name: String): Role()
class WorkerRole(val name: String): Role()

fun constructLabel(role: Role): String {
    return when (role) {
        is CeoRole -> "The boss"
        is ManagerRole -> "Manager ${role.name}"
        is WorkerRole -> role.name
        // no need for an else block when you cover all subtypes of a sealed class
    }
}

fun main() {
    printSize(PizzaSize.MEDIUM) // MEDIUM is 20 cm
    printSize(PizzaSize.EXTRALARGE) // EXTRALARGE is 30 cm
    println(PizzaSizes.SMALL) // SMALL
    println(PizzaSizes.SMALL.ordinal) // 0
    for (p in PizzaSizes.values()) { // SMALLMEDIUMLARGEEXTRALARGE
        print(p)
    }
    println()
    println(Letter.A.smallLetter) // a

    val label = constructLabel("manager", "Leonard")
    println(label) // Manager Leonard

    val labelEnum = constructLabelEnum(Role0.MANAGER, "Leonard")
    println(labelEnum) // Manager Leonard

    val labelSealed = constructLabel(ManagerRole("Leonard"))
    println(labelSealed) // Manager Leonard
}

