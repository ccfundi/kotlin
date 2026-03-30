fun main(){
    // Arithmetic Operators- addition, subtraction, multiplication, modulus, division

    val num1=80
    val num2=20

    val addition:Int=num1+num2
    println("The sum is : $addition")

    val subtraction:Int=num1-num2
    println("The difference is : $subtraction")

    val multiplication:Int=num1*num2
    println("The product is : $multiplication")

    val division:Int=num1/num2
    println("The division is : $division")

    val modulus:Int=num1%num2
    println("The modulus is : $modulus")

    // Simple Interest
    val principle=100
    val rate=10
    val years=2

    val simpleinterest:Int=principle*rate*years/100
    println("The simple interest is : $simpleinterest")

    // BMI
    val weight=70.5
    val height=1.75

    val BMI:Double=weight/(height*height)
    println("The Body Mass Index is : $BMI")
}