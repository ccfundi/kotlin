fun main(){
    val points=-200

    if (points>0 && points<=100){
        println("You do not qualify")
    }

    else if (points>100 && points<=400){
        println("You Win a Smartphone")
    }

    else if (points>400 && points<=1000){
        println("You win a Laptop")
    }

    else if (points>1000){
        println("You win a Trip to Canada")
    }

    else{
        println("Invalid points")
    }
}