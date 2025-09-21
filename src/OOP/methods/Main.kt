package OOP.methods

fun main() {
    var cat = Cat("Люся", 15, 4)
    println(cat.catOld())
    println(cat.isOld)
    var worker = Worker("Aa", "UUU", 2020)
    worker.work()
    println(worker.stage)
    worker.toInfo()
}
fun Worker.toInfo(){
    println("${name}, ${job}, ${year}, ${stage}")
}