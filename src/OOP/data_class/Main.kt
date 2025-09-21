package OOP.data_class

fun main() {
    var address1 = Adress("Novosib", "Bluhera", "32/1")
    var address2 = address1.copy()
    println(address1)
    println(address2)
    println(address1.hashCode())
    println(address2.hashCode())
    println(address1 == address2)
    val(city,street,house) = address1

}