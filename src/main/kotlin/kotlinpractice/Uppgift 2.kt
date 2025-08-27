package com.example.kotlinpractice.kotlinpractice

class Uppgift2 {
    fun run() {
        // Skapa konstanter med olika datatyper
        val heltal: Int = 42
        val text: String = "Kotlin är kul"
        val decimaltal: Double = 2.718
        val långtTal: Long = 9876543210L
        val sant: Boolean = false

        // Skriv ut alla konstanter
        println("Int: $heltal")
        println("String: $text")
        println("Double: $decimaltal")
        println("Long: $långtTal")
        println("Boolean: $sant")

        // Kombinera variabler i en utskrift
        println("Sammanfattning: $text, heltal: $heltal, decimal: $decimaltal")
    }
}
