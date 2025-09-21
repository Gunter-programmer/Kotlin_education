package OOP.methods

class Cat(val name:String, val age:Int, val weight:Int) {
    fun catOld() = age >= 10
    val isOld:Boolean
        get() = age >=12
}