fun main(){
    var dogObject=Dog()
    dogObject.eat()
    dogObject.bark()
    println(dogObject.name)

}

// Inheritance - childclass inheriting parentclass

// Animal is the superclass(parentclass)
open class Animal{

    var name="Lex"

    fun eat(){
        println("The animal can eat")
    }

}

// Dog is the subclass(childclass)
class Dog:Animal(){

    fun bark(){
        println("The dog can bark")
    }

}