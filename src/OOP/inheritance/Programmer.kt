package OOP.inheritance

class Programmer(name:String, age:Int, var language:String) : Worker(name,age) {
    override fun work() {
        println("Пишу код на $language")
    }
}