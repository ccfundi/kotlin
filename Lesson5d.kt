fun main(){

    var catObject=Cat()
    catObject.sleep()
    catObject.meow()

    var rabbitObject=Rabbit()
    rabbitObject.sleep()
    rabbitObject.eat()

}

open class Animal{
    fun sleep(){
        println("The animal can sleep")
    }

}

class Cat:Animal(){
    fun meow(){
        println("The cat can meow")
    }

}

class Rabbit:Animal(){
    fun eat(){
        println("The rabbit can eat")
    }

}