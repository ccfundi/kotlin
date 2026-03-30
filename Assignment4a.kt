fun main(){
    letters()
    fizzBuzz()
}

fun letters(){
    for (letters in 'A'..'Z'){
        println(letters)
    }
}

fun fizzBuzz(){
    var number=15
    

    if (number%5==0 && number%3==0){
        println("fizzbuzz")
    }

    else if (number%3==0){
        println("fizz")
    }

    else if (number%5==0){
        println("buzz")
    }

    else{
        println("Invalid number")
    }
}