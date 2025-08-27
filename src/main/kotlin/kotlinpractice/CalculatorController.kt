package com.example.kotlinpractice.kotlinpractice

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/calc")
class CalculatorController {

    @GetMapping("/add/{a}/{b}")
    fun add(@PathVariable a: Int, @PathVariable b: Int): String {
        return "Resultat: ${a + b}"
    }

    @GetMapping("/subtract/{a}/{b}")
    fun subtract(@PathVariable a: Int, @PathVariable b: Int): String {
        return "Resultat: ${a - b}"
    }

    @GetMapping("/multiply/{a}/{b}")
    fun multiply(@PathVariable a: Int, @PathVariable b: Int): String {
        return "Resultat: ${a * b}"
    }

    @GetMapping("/divide/{a}/{b}")
    fun divide(@PathVariable a: Int, @PathVariable b: Int): String {
        return if (b != 0) {
            "Resultat: ${a / b}"
        } else {
            "Fel: Division med noll!"
        }
    }
}
