package com.example.myapplication1.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication1.model.Conversion
import com.example.myapplication1.utils.ConversionEngine

class ConverterViewModel : ViewModel() {

    // Valeur entrée par l’utilisateur
    var inputValue = mutableStateOf("")

    // Menu 1 → type source
    var selectedFrom = mutableStateOf("Celsius")

    // Menu 2 → type destination
    var selectedTo = mutableStateOf("Fahrenheit")

    // Résultat final
    var resultValue = mutableStateOf("")

    // Liste des options
    val units = listOf(
        "Celsius", "Fahrenheit",
        "Kilomètre", "Mile",
        "Kilogramme", "Livre"
    )

    // Fonction appelée par le bouton
    fun convert() {
        if (inputValue.value.isEmpty()) return

        val v = inputValue.value.toDoubleOrNull() ?: return

        val converted =
            ConversionEngine.convert(v, selectedFrom.value, selectedTo.value)

        resultValue.value = converted.toString()
    }
}
