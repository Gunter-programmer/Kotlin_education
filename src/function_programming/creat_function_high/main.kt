package function_programming.creat_function_high

fun main() {
    val a = (0..100).toList()
    val result = sum_value(a){it.sum()}
    println(result)
}
inline fun sum_value(a:List<Int>, b: (List<Int>) -> Int):Int {
    return b(a)
}