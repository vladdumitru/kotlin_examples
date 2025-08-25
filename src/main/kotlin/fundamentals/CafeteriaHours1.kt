package fundamentals

fun main() {
    val weekday = "Wednesday"
    println("On $weekday, the opening hours are:")

    val hours = when (weekday) {
        "Monday" -> "8 AM to 12 PM"
        "Tuesday", "Wednesday", "Thursday" -> "8 AM to 6 PM"
        "Friday" -> "8 AM to 9 PM"
        "Saturday" -> "9 AM to 4 PM"
        "Sunday" -> "8 AM to 4 PM"
        else -> "no other day"
    }
    println(hours)
}