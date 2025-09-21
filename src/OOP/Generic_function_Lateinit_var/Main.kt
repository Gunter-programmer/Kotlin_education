package OOP.Generic_function_Lateinit_var

import OOP.Generic.MyArrayList
import OOP.Generic.MyList

fun main() {
    var list:MyList1<String> = MyArrayList1.myListOf()
    for (i in 0..3){
        list.add("$i")
    }
    for (i in 0 until list.size()){
        println(list.get(i))
    }
    println()
    list.remove("2")
    for (i in 0 until list.size()){
        println(list.get(i))
    }
    println()
    list.removeAt(0)
    for (i in 0 until list.size()){
        println(list.get(i))
    }
}