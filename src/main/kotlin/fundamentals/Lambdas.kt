package fundamentals

fun main() {
//    val sum = { x: Int, y: Int -> x + y }
    val sum: (Int, Int) -> Int = { x, y -> x + y }
//    val isEven: (Int) -> Boolean = { it % 2 == 0 }
    val isEven = { i: Int -> i % 2 == 0 }
    val list = listOf(1, 2, 3, 4)
    val runnable = Runnable { println(43) }

    println(sum(1, 2))
    println(isEven(42))
    println(list.any(isEven))
    println(list.filter(isEven))
    postComputation(20, runnable);
}

fun postComputation (delay: Int, computation: Runnable) {
    computation.run();
}