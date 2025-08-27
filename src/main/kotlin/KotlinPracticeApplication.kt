import com.example.kotlinpractice.kotlinpractice.*

fun main() {
    while (true) {
        println("\n==============================")
        println("        Välj en uppgift")
        println("==============================")
        println("1. Uppgift 1 - Variabler")
        println("2. Uppgift 2 - Konstanter")
        println("3. Uppgift 3 - Arrays")
        println("4. Uppgift 4 - Loopar")
        println("5. Uppgift 5 - Init Array")
        println("0. Avsluta")
        print("Ange ditt val (0-5): ")

        val input = readLine()

        when (input) {
            "1" -> Uppgift1().run()
            "2" -> Uppgift2().run()
            "3" -> Uppgift3().run()
            "4" -> Uppgift4().run()
            "5" -> Uppgift5().run()
            "0" -> {
                println("Avslutar programmet. Hej då!")
                break
            }
            else -> println(" Ogiltigt val, försök igen.")
        }
    }
}
