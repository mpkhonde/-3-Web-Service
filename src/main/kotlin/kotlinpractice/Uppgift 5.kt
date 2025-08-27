package com.example.kotlinpractice.kotlinpractice

class Uppgift5 {
    fun run() {
        // Skapa en array med storlek 5, där alla värden initialt är 0
        val intArray = Array(5) { 0 }

        // Tilldela nya värden
        for (i in intArray.indices) {
            intArray[i] = (i + 1) * 10
        }

        // Skriv ut alla värden i arrayen
        println("Innehåll i arrayen:")
        for (value in intArray) {
            println(value)
        }
    }
}
