package OOP.anonim_class

class Carr(override var name:String = "Машина"):transport(name) {
    override fun drive() {
        println("Машина едет")
    }
    fun startEngine():Boolean{
        println("Запускаю двигатель")
        return true
    }
}