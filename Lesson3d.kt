fun main(){
    var planets=arrayOf("Mercury","Venus","Earth","Mars","Jupiter","Saturn","Uranus","Neptune")

    println(planets[7])
    println(planets.joinToString())
    
    for (planet in planets)

    println(planet)

    println("................................")

    var cars=arrayOf("Toyota","Mercedes","BMW","Audi","Nissan","Subaru")

    for(car in cars)
    println(car)

    println("................................")

    var name="CHRIS"

    for (characters in name){
        println(characters)
    }
    
}