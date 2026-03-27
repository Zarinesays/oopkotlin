class Person(val name: String, var age: Int){
    fun Introduce() {
        println("Hi, my name is $name and I am $age years old")
    }
}

fun main(args: Array<String>) {
    val myobject = Person("John", 18)
    myobject.Introduce()
    val myobject2 = Person("Alec", 21)
}