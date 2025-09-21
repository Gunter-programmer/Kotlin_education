package OOP.inheritance

fun main() {
    val workers = listOf(Worker("Bob",24), Programmer("Bill",14,"Java"), Worker("Pavel",22))
    for (i in workers){
        i.work()
    }
}