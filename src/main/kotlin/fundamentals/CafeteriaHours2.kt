package fundamentals

fun main() {
    val weekday = "Monday"
    val hour = 13
    println("Current day and time: $weekday $hour")

    val isOpen = when (weekday) {
        "Monday" -> hour in 8..12
        "Tuesday", "Wednesday", "Thursday" -> hour > 8 && hour < 18
        "Friday" -> hour in 8..21
        "Saturday" -> hour > 9 && hour < 16
        "Sunday" -> hour > 8 && hour < 16
        else -> false
    }
    val openedOrClosed = when(isOpen) {
        true -> "opened"
        false -> "closed"
    }
    println("Little Lemon cafeteria is $openedOrClosed now")
}