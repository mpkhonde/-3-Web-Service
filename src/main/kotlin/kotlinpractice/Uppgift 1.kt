package com.example.kotlinpractice.kotlinpractice

class Uppgift1 {
    fun run() {
        // Skapa variabler med olika datatyper
        var heltal: Int = 10
        var text: String = "Hej"
        var decimaltal: Double = 3.14
        var långtTal: Long = 123456789L
        var ärSant: Boolean = true

        // Skriv ut dem
        println("Int: $heltal")
        println("String: $text")
        println("Double: $decimaltal")
        println("Long: $långtTal")
        println("Boolean: $ärSant")

        // Gör om till konstanter
        val konstantHeltal = 10
        val konstantText = "Hej"
        val konstantDecimal = 3.14
        val konstantLångtTal = 123456789L
        val konstantBoolean = true

        // Skriv ut konstanterna också
        println("Konstant Int: $konstantHeltal")
        println("Konstant String: $konstantText")
        println("Konstant Double: $konstantDecimal")
        println("Konstant Long: $konstantLångtTal")
        println("Konstant Boolean: $konstantBoolean")
    }
}
