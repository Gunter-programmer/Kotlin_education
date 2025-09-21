package OOP.data_class

class Adress(var city: String, var street: String, var house: String) {
    operator fun component1() = city
    operator fun component2() = street
    operator fun component3() = house
    override fun toString(): String {
        return "Adress(city='$city', street='$street', house='$house')"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Adress

        if (city != other.city) return false
        if (street != other.street) return false
        if (house != other.house) return false

        return true
    }

    override fun hashCode(): Int {
        var result = city.hashCode()
        result = 31 * result + street.hashCode()
        result = 31 * result + house.hashCode()
        return result
    }
    fun copy(city: String = this.city, street: String  = this.street, house: String =  this.house):Adress{
        return Adress(city, street, house)
    }
}