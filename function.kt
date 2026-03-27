fun Save(){
    println("This is my function")
    fun main(args:Array<String>){
        Save()
        Save()
        emobstud(name="Jack", age=23, course="fullstack")
    }
    fun emobstud(name: String, age: Int, course:String){
        println("Student name is $name and age is $age. Student course is $course")
    }
}