package OOP.anonim_class

fun main() {
    val bike = bike()
    val car = Carr()

    val sportman = Sportman()
    sportman.callWaterman(object:waterman{
        override fun water_bring() {
            println("Вода принесена")
        }
    } )
}