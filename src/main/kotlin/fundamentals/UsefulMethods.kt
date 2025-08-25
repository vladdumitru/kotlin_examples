package fundamentals

fun main() {

    val text = "Some Text"

    println(text.uppercase()) // SOME TEXT

    println(text.lowercase()) // some text

    println(text.replace("Text", "NewText")) // Some NewText

    println("A B A C".replace("A", "G")) // // G B G C

    val i: Int = 10

    val l: Long = i.toLong()

    val f1: Float = i.toFloat()

    val f2: Float = l.toFloat()

    println(f1) // 10.0

    println(f2) // 10.0

    val q = """To code,
        #or not to code?..""".trimMargin(marginPrefix = "#")
    //        | or not to code?..""${'"'}.trimMargin()
    println(q)
    val a = """Keep calm
        and learn Kotlin""".trimIndent()
    println(a)

    val regex = """\d{2}\.\d{2}\.\d{4}""".toRegex()
    println(regex.matches("15.02.2016")) // true
    println(regex.matches("15.02.20")) // false
    println("123".toInt())
    println("1e-10".toDouble())
    //    println("xx".toInt()) // NumberFormatException
    println("xx".toIntOrNull())
}
