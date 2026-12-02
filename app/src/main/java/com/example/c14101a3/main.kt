package com.example.c14101a3

fun main () {
    println("===== LIST EXAMPLE =====")
    val fruits = listOf("Banana", "Apple", "Orange", "Banana")

    println(fruits)
    println("First fruit: ${fruits[0]}")
    println("Second fruit: ${fruits[1]}")

    println("===== SET EXAMPLE =====")
    val subjects = setOf("Kotlin", "Django", "Databases", "UX/UI", "Kotlin")
    println(subjects)

    val colors = setOf("Red", "Orange", "Yellow", "Green", "Blue", "Red", "Blue")
    println(colors)
    println("Size: ${colors.size}")

    // CHALLENGE 1 SESSION 3
    // A SET IS USEFUL HERE BECAUSE IT AUTOMATICALLY REMOVES DUPLICATE VALUES.
    /*
    * this
    * is
    * a
    * comment
    * */

    println("=======CHALLENGE 1=======")
    val hobbies1 = setOf(
        "Reading",
        "Gaming",
        "Cooking",
        "Gaming",
        "Traveling",
        "Reading"
    )

    println("Hobbies: $hobbies1")
    println("Total unique hobbies: ${hobbies1.size}")

    println("=======MAP EXAMPLE=======")
    val student = mapOf(
        "name" to "Claudia",
        "school" to "SDGKU",
        "program" to "MDI2"
    )

    println(student)
    println("Name: ${student["name"]}")
    println("Program: ${student["program"]}")

    // CHALLENGE 2 SESSION 3
    println("=======CHALLENGE 2=======")
    // CREATE A MAP WITH COUNTRIES AND THEIR CAPITALS
    val countries = mapOf(
        "Mexico" to "Mexico City",
        "USA" to "Washington D.C.",
        "Korea" to "Seoul",
        "Japan" to "Tokyo"
    )

    // PRINT THE WHOLE MAP
    println("Countries and Capitals: $countries")

    // PRINT COUNTRY AND ITS CAPITAL
    println("Capital of USA: ${countries["USA"]}")

    // LOOP THROUGH THE MAP
    println("List of countries and capitals:")
    for ((country, capital) in countries) {
        println("$country -> $capital")
    }

    // CHALLENGE 3 SESSION 3
    println("=======CHALLENGE 3=======")
    // 1. LIST OF 5 FAVORITE MOBILE APPS
    val favoriteApps = listOf("Instagram", "Spotify", "WhatsApp", "YouTube", "Netflix")

    // 2. SET OF 6 MOVIES (WITH DUPLICATES)
    val movies = setOf("101 Dalmatians", "Wall-E", "Mean Girls", "Titanic", "The Notebook", "Wall-E")

    // 3. MAP WITH PERSONAL INFO
    val profile = mapOf(
        "name" to "Claudia",
        "age" to "32",
        "city" to "Tijuana",
        "program" to "MDI2"
    )

    // PRINT EVERYTHING
    println("=======FAVORITE MOBILE APPS=======")
    for (app in favoriteApps) {
        println(app)
    }

    println("\n=======FAVORITE MOVIES=======")
    for (movie in movies) {
        println(movie)
    }
    println("Total of unique movies: ${movies.size}")

    println("\n=======PERSONAL INFO=======")
    for ((key, value) in profile) {
        println("$key: $value")
    }

    println("\n=======IMMUTABLE LIST EXAMPLE=======")
    val cars = listOf("Honda", "Mazda", "Kia", "Chevrolet", "BMW", "Toyota")

    println(cars)
    println("First car: ${cars[0]}")
    println("Third car: ${cars[2]}")

    // CHALLENGE 4 SESSION 3
    println("\n=======CHALLENGE 4=======")
    val videoGames = listOf(
        "Mario Party",
        "Overcooked",
        "Super smash bros",
        "Mario Kart",
        "It takes two"
    )

    // PRINT THE LIST
    println("\nAll video games: $videoGames")

    // PRINT THE FIRST VIDEO GAME
    println("First video game: ${videoGames[0]}")

    // PRINT THE LAST VIDEO GAME
    println("Last video game: ${videoGames[videoGames.size - 1]}")

    // LOOP THROUGH THE LIST
    println("Video Games list:")
    for (videoGame in videoGames) {
        println(videoGame)
    }

    println("\n=======MUTABLE LIST EXAMPLE=======")
    val vegetables = mutableListOf("Carrot", "Tomato", "Broccoli", "Celery", "Onion")

    println("=======ORIGINAL LIST=======")
    println(vegetables)
    // ADD A VALUE
    println("=======ADD A VALUE=======")
    vegetables.add("Cucumber")
    println(vegetables)
    // REMOVE A VALUE
    println("=======REMOVE A VALUE=======")
    vegetables.remove("Tomato")
    println(vegetables)
    println("=======UPDATE A VALUE=======")
    vegetables[0] = "Corn"
    println(vegetables)

    // CHALLENGE 5 SESSION 3
    println("\n=======CHALLENGE 5 SESSION 3=======")
    val foods = mutableListOf("Pizza", "Tacos", "Sushi")

    // PRINT INITIAL LIST
    println("Initial list: $foods")

    // ADDING ANOTHER VALUE
    foods.add("Pasta")
    println("After adding: $foods")

    // REMOVING A VALUE
    foods.remove("Tacos")
    println("After removing: $foods")

    // UPDATING A VALUE
    foods[0] = "Burgers"
    println("After updating: $foods")

    println("\n=======FUNCTIONS=======")

    sayHello()
    sayHello()

    greetUser("Jay")
    greetUser("Lyn")
    greetUser("Carlos")

    val result = addNumbers(7, 8)
    println(result)

    println(addNumbers(9, 18))

    println("\n=======CHALLENGE 6 SESSION 3=======")
    printFavoriteMovie()

    val result1 = multiplyNumbers(4, 5, 2)
    println("Multiplication Result: $result1")
}

// BASIC FUNCTION SYNTAX
fun sayHello () {
    println("Hello from a basic function!")
}

// FUNCTION WITH PARAMETERS
fun greetUser(name: String) {
    println("Hello, $name!")
}

// FUNCTION WITH RETURN VALUE
fun addNumbers(number1: Int, number2: Int): Int {
    return number1 + number2
}

// CHALLENGE 6 SESSION 3
// FUNCTION 1: PRINT MY FAVORITE MOVIE
fun printFavoriteMovie() {
    println("My favorite movie is 101 Dalmatians")
}

// function 3: MULTIPLY 3 NUMBERS
fun multiplyNumbers(number1: Int, number2: Int, number3: Int): Int {
    return number1 * number2 * number3
}