package OOP.singleTon

fun main() {

    Database.insertData("1")
    Database.insertData("4")
    val test = Test()
    test.insertData("6")
    test.insertData("7")
    for(i in Database.data){
        println(i)
    }
}