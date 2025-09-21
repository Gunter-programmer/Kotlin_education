package OOP.Generic

fun main() {
    var list:MyList<String> = MyArrayList()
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