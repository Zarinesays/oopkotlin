fun main() {
    println("Enter first number:")
    // read the first number from the user and convert to a Double
    val num1 = readLine()!!.toDouble()

    println("Enter operator (+, -, *, /):")
    // read the operator from the user
    val operator = readLine()!!

    println("Enter second number:")
    // read the second number from the user and convert to a Double
    val num2 = readLine()!!.toDouble()

    val result = when (operator) {
        "+" -> num1 + num2
        "-" -> num1 - num2
        "*" -> num1 * num2
        // handle division by zero
        "/" -> if (num2 != 0.0) num1 / num2 else "Cannot divide by zero"
        // handle invalid operators
        else -> "Invalid operator"
    }

    println("Result: $result")
}
