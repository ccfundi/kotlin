fun main(){

    add()
    simpleInterest()
    bodyMassIndex()

}

fun add(){
    var num1=80
    var num2=20

    var sum=num1+num2
    println("The sum is $sum")

    var subtract=num1-num2
    println("The difference is $subtract")

    var division=num1/num2
    println("The division is $division")

    var multiplication=num1*num2
    println("The product is $multiplication")

    var modulus=num1%num2
    println("The modulus is $modulus")
}

fun simpleInterest(){
    var principle=1000
    var rate=10
    var years=3

    var interest=principle*rate*years/100
    println("The simple interest is $interest")

}

fun bodyMassIndex(){
    var weight=100
    var height=1.5

    var bodyMassIndex=weight/height*height
    println("The body mass index is $bodyMassIndex")
}