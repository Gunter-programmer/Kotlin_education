package function_programming.extention

fun main(){
    val a = 6
    println(7.isSimpleValue())
}
fun Int.isSimpleValue(): Boolean { for (i in 2 until this) {
    if (this % i == 0) {
        return false
    }
}
return true
}