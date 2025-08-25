package fundamentals

abstract class Animalu
class Dogu : Animalu()
class Catu : Animalu()

sealed class Result //  You do not want to allow anyone to define any other subclasses.
class Success(val data: String) : Result()
class Failure(val exception: Throwable) : Result()

// Officially subclasses of a sealed class need to be defined in the same package.
// sealed - it informs the developers that this class has a limited number of subclasses known in advance during
// compilation

sealed class Role1
class CeoRole1(): Role1()
class ManagerRole1(val name: String): Role1()
class WorkerRole1(val name: String): Role1()

fun constructLabel(role: Role1): String {
    return when (role) {
        is CeoRole1 -> "The boss"
        is ManagerRole1 -> "Manager ${role.name}"
        is WorkerRole1 -> role.name
        // no need for an else block when you cover all subtypes of a sealed class
    }
}

fun main() {
    val label = constructLabel("manager", "Leonard")
    println(label) // Manager Leonard
}


