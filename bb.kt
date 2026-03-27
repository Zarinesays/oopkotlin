fun main(args: Array<String>) {
    print("Enter marks:")
    val marks = readln().toInt()
    if (marks in 80..100) {
        println("Excellent")
    }
    else if(marks in 50..79 )
        println("Good work")

    else{
        println("Fail. Do better next time")
    }


}