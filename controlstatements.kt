fun main(args: Array<String>) {

    print("Enter a number: ")
    val num= readln().toInt()
    if(num%2==0){
        println("even number")
    }
    else {
        println("odd number")
    }
    print("Enter age: ")
    val age = readln().toInt()
    if (age>=18){
        println("Eligible")
    }
    else{
        println(" not eligible")
    }

}