package OOP.methods

import java.util.Calendar

class Worker(var name:String, var job:String, var year:Int) {
    fun work(){
        println("Работать!")
    }
    val stage:Int
        get(){
            return Calendar.getInstance().get(Calendar.YEAR) - year
        }

}