package fundamentals

data class Student(
    val fullName: String,
    val grade: Double,
    val id: Int,
)

val student = listOf(Student("John",140.0, 223), Student("Mark", 120.0,548),
    Student("Natali", 150.0, 342), Student("Sara", 130.0,781))

val listOfInt = listOf<Int>(1,2,4)


fun main() {
//    val myInt= listOfInt.find{it==5} !! // here we use the null assertion operator
//    println(myInt) // NullPointerException
    val myInt1= listOfInt.find{it==5}  // here we use the null assertion operator
    println(myInt1) // null

    println("Please, Enter the student's ID")
    val id = readln().toInt()
    println(getStudentById(id))
    println("Please, Enter the student's name")
    val name= readln()
    println(searchInStudents(name)?:"The student is not found")
}

fun searchInStudents(name: String): Student? {
    return student.find { it.fullName.lowercase() == name.lowercase() }
}

fun getStudentById(id: Int): Student {
    return student.find{it.id == id} !!
}
