fun main(){
    // OOP - Object Oriented Programming
    // Object Oriented Programming is a programming paradigm based on the concept of objects which contain data or code

    var myObject=Person()
    myObject.eat()
    myObject.speak()
    myObject.walk()


}

class Person{
    // State of class person
    var name="Joe"
    var age=20

    // Behaviours or functions or methods
    fun speak(){
        println("The person $name can speak")
    }

    fun eat(){
        println("The person $name can eat and is $age years old")
    }

    fun walk(){
        println("The person $name can walk")
    }
}