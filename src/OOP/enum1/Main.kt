package OOP.enum1
import OOP.enum1.Month.*

fun main() {
    val month = "Декабрь"
    val weather = when (month) {
        "Декабрь", "Январь", "Февраль" -> "Зима"
        "Март", "Апрель", "Май" -> "Весна"
        "Июнь", "Июль", "Август" -> "Лето"
        "Сентябрь", "Октябрь", "Ноябрь" -> "Осень"
        else -> "Неизвестный месяц"
    }
    println(weather)
    //Замена
    val month1 = SEPTEMBER
    val season = when(month1) {
        DECEMBER, JANUARY, FEBRUARY -> "Зима"
        MARCH, APRIL, MAY -> "Весна"
        JUNE, JULY, AUGUST -> "Лето"
        SEPTEMBER, OCTOBER, NOVEMBER -> "Осень"
    }
    println(season)
}