fun main(args: Array<String>) {
//    create a script that checks the largest number in three values

    print("Enter the first number:")
    val num1 = readln().toInt()

    print("Enter the second number:")
    val num2 = readln().toInt()

    print("Enter the third number:")
    val num3 = readln().toInt()

    if (num1 > num2 && num1 > num3) {
        println("$num1 is the greatest number")
    }

    else if (num2 > num1 && num2 > num3)
        println("$num2 is the greatest number")

    else {
        (num3 > num1 && num3 > num2)
        println("$num3 is the greatest number")
    }


}