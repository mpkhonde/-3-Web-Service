package com.example.kotlinpractice.kotlinpractice

class Uppgift4 {
    fun run() {
        // 1. Räkna upp från 0 till 25
        for (i in 0..25) {
            println("Upp: $i")
        }

        // 2. Räkna ner från 20 till 5
        for (i in 20 downTo 5) {
            println("Ner: $i")
        }

        // 3. Räkna upp vartannat värde till 50
        for (i in 0..50 step 2) {
            println("Vartannat: $i")
        }

        // 4. Skriv ut varje element i array
        val myArray = arrayOf("äpple", "banan", "päron")
        for (fruit in myArray) {
            println("Frukt: $fruit")
        }
    }
}
