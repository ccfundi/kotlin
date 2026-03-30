fun main(){
    // Using if statement, create a program to find if a given year is leap or not

    val year=2012

    if (year%4==0){
        println("Leap year")
    }

    else{
        println("Not a leap year")
    }

    // Using when statement, create a program to find if a given year is leap or not

    val year=2012
    
    when (year%4){      
        
        0 -> println("$year is leap")      
        else -> println("$year is not leap")
    }
    

    // Use if statement to check if a given number is ODD or Even
    number=9

    if (number%2==0){
        println("Even number")
    }

    else{
        println("ODD number")
    }

}
