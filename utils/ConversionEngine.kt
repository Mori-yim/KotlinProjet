package com.example.myapplication1.utils

object ConversionEngine {

    // Fonction principale appelée par le ViewModel
    fun convert(value: Double, from: String, to: String): Double {

        // --- Température ---
        if (from == "Celsius" && to == "Fahrenheit") return (value * 9/5) + 32
        if (from == "Fahrenheit" && to == "Celsius") return (value - 32) * 5/9

        // --- Distance ---
        if (from == "Kilomètre" && to == "Mile") return value * 0.621371
        if (from == "Mile" && to == "Kilomètre") return value / 0.621371

        // --- Poids ---
        if (from == "Kilogramme" && to == "Livre") return value * 2.20462
        if (from == "Livre" && to == "Kilogramme") return value / 2.20462

        // Si conversion identique
        return value
    }
}
