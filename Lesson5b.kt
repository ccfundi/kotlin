fun main(){

    var myObject=Square()
    myObject.area()
    myObject.perimeter()

}

class Square{
    var length=5
    var width=5

    fun area(){
        var area=length*width

        println("The area of the square is $area")
    }

    fun perimeter(){
        var perimeter=(length+width)*2

        println("The perimeter of the square is $perimeter")
    }
}