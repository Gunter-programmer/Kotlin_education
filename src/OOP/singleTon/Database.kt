package OOP.singleTon

object Database {
    val name = "main.db"
    val data = mutableListOf<String>()
    fun insertData(str:String){
        data.add(str)
    }
// Ручной написанный синглтон, создание объекта
//    companion object{
//        var db: Database? = null
//        fun getInstance():Database {
//            db?.let { return it }
//            val instance = Database()
//            db = instance
//            return instance
//        }
//    }
}