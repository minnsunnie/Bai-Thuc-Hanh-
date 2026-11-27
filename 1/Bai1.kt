fun main(){
    println("Hello world")
    println("This is the second line")

    //gan 1 lan, ko the thay doi
    val age= "5"
    val name="Rover"

    //gan va co the thay doi nhieu lan
    val roll=6
    var rollValue:Int=4

    println("You are already ${age} year olds! Your name is ${name}!")
    printHello()
    printBorder("moi",2)
    println(roll())
    printBorder()
    printCakeBottom(1,2)

    val num = 4
    if (num > 4) {
        println("The variable is greater than 4")
    } else if (num == 4) {
        println("The variable is equal to 4")
    } else {
        println("The variable is less than 4")
    }

    when (roll()) {
        7 -> println("You won!")
        1 -> println("So sorry! You rolled a 1. Try again!")
        2 -> println("Sadly, you rolled a 2. Try again!")
        3 -> println("Unfortunately, you rolled a 3. Try again!")
        4 -> println("No luck! You rolled a 4. Try again!")
        5 -> println("Don't cry! You rolled a 5. Try again!")
        6 -> println("Apologies! you rolled a 6. Try again!")
    }

    val myFirstDice = Dices(6)
    println(myFirstDice.roll())

}
fun printHello(){
    println("Hi!")
}
fun printBorder(border: String, timesToRepeat: Int) {
    repeat(timesToRepeat) {
        println(border)
    }
}
fun roll(): Int {
    val randomNumber = (1..7).random()
    return randomNumber
}
fun printBorder() {
    repeat(23) {
        print("=")
    }
}
fun printCakeBottom(age: Int, layers: Int) {
    repeat(layers) {
        repeat(age + 2) {
            print("@")
        }
        println()
    }
}
class Dice {
    var sides = 6

    fun roll() {
        val randomNumber = (1..6).random()
        println(randomNumber)
    }
}
class Dices (val numSides: Int) {

    fun roll(): Int {
        val randomNumber = (1..numSides).random()
        return randomNumber
    }
}
