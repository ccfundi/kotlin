fun main(){
    // When statement - used when you don't want too many if.....else if......else statements
    var marks=80

    when (marks){
        // Ranges

        in 1..30-> println("Below average")
        in 31..50->println("Average")
        in 51..70->println("Above average")
        in 70..100->println("You passed")

        else->println("Invalid marks")
    }

    val day = 1

    val result =when (day) {

        1 -> "Monday"
        2 -> "Teusday"
        3 -> "Wednesday"
        4 -> "Thursday"
        5 -> "Friday"
        6 -> "Saturday"
        7 -> "Sunday"

        else -> "Invalid day."

    }

    println(result)
}