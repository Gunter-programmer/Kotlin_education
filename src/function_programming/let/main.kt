package function_programming.let
val a:MutableList<Int>? = mutableListOf()
fun main() {
    val list = mutableListOf<Int>()
    for (i in 0 until 1000){
        list.add((Math.random() *100).toInt())
    }
    val sum_Value = list.sum()
    val average = list.average()
    val max_Value = list.max()
    val min_Value = list.min()
    val first_Value = list.first()
    val last_Value = list.last()
    println("$sum_Value, $average, $max_Value, $min_Value, $first_Value, $last_Value")

    with(list){
        add((Math.random() *100).toInt())
        println(sum())
        println(average())
        println(max())
        println(min())
        println(first())
        println(last())
    }
        a?.let {
        with(it) {
            for (i in 0 until 1000) {
                add((Math.random() * 100).toInt())
            }
            val filter_a = filter { it % 2 == 0 }.take(100)
            for (i in filter_a) {
                println(i)
            }
        }
    }
}