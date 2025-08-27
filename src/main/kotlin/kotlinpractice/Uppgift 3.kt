package com.example.kotlinpractice.kotlinpractice

class Uppgift3 {
    fun run() {
        // Vanlig array
        val fruktArray = arrayOf("Äpple", "Banan", "Päron", "Apelsin")

        // ArrayList
        val fruktLista = arrayListOf("Mango", "Kiwi", "Vindruva")

        // Skriv ut sista elementet från båda
        println("Sista i array: ${fruktArray[fruktArray.size - 1]}")
        println("Sista i ArrayList: ${fruktLista[fruktLista.size - 1]}")
    }
}
