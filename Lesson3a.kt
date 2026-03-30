fun main(){
    // For loops - This is where the computer runs a specific block of code for a given number of times until a condition is met

    for (number in 1..10){
        println(number)
    }

    println("...................................")

    for (number in 20..50){
        println(number)
    }

    println("..................................")

    for (counter in 30..40){
        println("The counter is $counter")
    }

    println("...................................")

    for (value in 1..10 step 2){
        println("The number is $value")
    }

    println("..................................")

    for (num in 10..100 step 10){
        println("The number is $num")
    }

    println(".................................")

    for (y in 10 downTo 1){
        println("The unknown number is $y")
    }

    println(".................................")

    for (x in 20 downTo 5){
        println("The number is $x")
    }
}