package OOP.companion_Object

class MyRandom {
    companion object {
        private const val MONDAY = "Понедельник"
        private const val TUESDAY = "Вторник"
        private const val WEDNESDAY = "Среда"
        private const val THURSDAY = "Четверг"
        private const val FRIDAY = "Пятница"
        private const val SATURDAY = "Суббота"
        private const val SUNDAY = "Воскресенье"
        fun randomDiapason(a: Int, b:Int):Int{
            return (a..b).random()
        }
        fun randomBolean():Boolean{
            return (0..1).random() == 1
        }
        fun randomDayOfWeek():Week{
            return Week.values().random()
        }
        fun betterRandomDayOfWeek():String = arrayOf(
            MONDAY, TUESDAY, WEDNESDAY, THURSDAY,
            FRIDAY, SATURDAY, SUNDAY
        ).random()
    }
}