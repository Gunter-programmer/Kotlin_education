package function_programming.control

fun main() {
    val data = mapOf(
        "Январь" to listOf(100,100,100,100),
        "Февраль" to listOf(200, 200, -190, 200),
        "Март" to listOf(300,180,300,100),
        "Апрель" to listOf(250,-250,100,300),
        "Май" to listOf(200,100,400,300),
        "Июнь" to listOf(200,100,300,300)
    )
    printInfo(data)
}
fun printInfo(data: Map<String, List<Int>>){
    val filterData = data.filter { it.value.all { it >= 0 } }
    val averageForWeek = data.filter { it.value.all { it >= 0 }}.flatMap { it.value }.average()
    println("Средняя выручка в неделю $averageForWeek")
    val averageForMonth = data.filter { it.value.all { it >= 0 }}.mapValues { it.value.sum() }.values.average()
    println("Средняя выручка в месяц $averageForMonth")
    val maxMonth = filterData.mapValues { it.value.sum() }.values.max()
    println("Максимальная выручка в месяц: $maxMonth")
    val maxMonthDate = filterData.mapValues { it.value.sum() }.maxBy { it.value }.key
    println("Была в следующем месяце: $maxMonthDate")
    val minMonth = filterData.mapValues { it.value.sum() }.values.min()
    println("Минимальная выручка в месяц: $minMonth")
    val minMonthDate = filterData.mapValues { it.value.sum() }.minBy { it.value }.key
    println("Была в следующем месяце: $minMonthDate")
    val mistakeMonth = data.filter { it.value.any { it <=0 } }.keys
    println("Ошибки произошли в следующих месяц: $mistakeMonth")
}