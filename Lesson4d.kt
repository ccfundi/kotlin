fun main(){

    add(num1=80,num2=20)
    subtract(num1=80,num2=20)
    divide(num1=90,num2=2)
    multiply(num1=60,num2=2)
    modulus(num1=90,num2=4)
    bodyMassIndex(weight=100,height=1.5)

}
fun add(num1:Int,num2:Int){

    var sum=num1+num2
    println("The sum is $sum")

}

fun subtract(num1:Int,num2:Int){

    var difference=num1-num2
    println("The difference is $difference")

}

fun divide(num1:Int,num2:Int){

    var division=num1/num2
    println("The division is $division")

}

fun multiply(num1:Int,num2:Int){

    var product=num1*num2
    println("The product is $product")

}

fun modulus(num1:Int,num2:Int){

    var modulus=num1%num2
    println("The modulus is $modulus")

}


fun bodyMassIndex(weight:Int,height:Double){

    var bodyMassIndex=weight/height*height
    println("The Body Mass Index is $bodyMassIndex")

}

fun simpleInterest(principle:Int,rate:Int,years:Int){

    var interest=principle*rate*years/100
    println("The simple interest is $interest")

}