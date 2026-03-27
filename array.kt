fun main(args: Array<String>) {
    var myarray = arrayOf("Mali", "Uganda", "Egypt", "Niger", "Ethiopia")
    println("I was born in ${myarray[0]}")

    var mynum = arrayOf(8, 1,34, 45, 5, 23, 3, 4, 9)
    println(mynum)

//    range in kotlin
    println("Number range")
    for (num in 1..5 ){
        println(num)
    }
    println("Character range:")
    for (character in 'a'..'j') {
        print(character)
    }
}