package fundamentals//var message: String = "Hello World"
//// message = null // compilation error
//var length = message.length // This always works

fun testNull() {
    var message: String? = "Hello World"
    message = null //Assign null to the variable
//    var length = message.length // Will cause a Null Pointer Exception
    try {
        message!! // NPE
    } catch (e: NullPointerException) {
        println("NullPointerException")
    }

    if (message != null) {
        var length =
            message.length // Will not cause an error because you have checked that the value is not null
        print(length)
    } else {
        print(null)
    }

    var message1: String? = "Hello World"
    print(message1?.length) //Will print 11
    message1 = null //Assign null to the variable
    print(message1?.length) //Will print null

    var message2: String? = "Hello World"
//    print(message2?.uppercase()) //Will print HELLO WORLD
    message2 = null //Assign null to the variable
    //print(message2?.uppercase()) //Will print null

    val s: String? = null
    val length: Int = s?.length ?: 0
}


fun main(args: Array<String>) {
    testNull()

    val s1: String? = null
    val s2: String? = ""
    s1.isEmptyOrNull() eq true
    s2.isEmptyOrNull() eq true

    val s3 = "   "
    s3.isEmptyOrNull() eq false
    s3.isNullOrEmpty() eq false
}

//private fun String?.isEmptyOrNull(): Boolean {
//    return when {
//        this == null -> true
//        this == "" -> true
//        else -> false
//    }
//}

    fun String?.isEmptyOrNull() = this == null || this.isEmpty()