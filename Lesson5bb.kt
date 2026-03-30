fun main(){
    var myObject=Circle()
    myObject.area()

}
class Circle{
    var radius=14
    
    fun area(){
        var area=22/7*radius*radius
        println("The area of the circle is $area")
    }
}