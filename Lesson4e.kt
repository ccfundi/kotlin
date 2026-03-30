fun main(){
    // A function that takes in letter n and prints letter n downwards ising a while 
    
    number(20)

    println("..............................................")
    
    numbers(20)

}
fun number(N:Int){

    var number=N
    while (number>=0){
        println("The number is $number")

        number--
    }
}



fun numbers(N:Int){

    for (numbers in N downTo 0){
        println("The numbers are $numbers")
    }
}
