package com.example.myapplication1

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.*

// ViewModel : contient la logique métier et l'état de la calculatrice.
// Il sépare la logique de la vue, facilite les tests et la persistance entre rotations.
class CalculatorViewModel : ViewModel() {

    // expression affichée (entrée utilisateur)
    var expression by mutableStateOf("")
        private set

    // résultat calculé
    var result by mutableStateOf("")
        private set

    // historique des opérations durant la session
    val history = mutableStateListOf<String>()

    // mode: true = dark, false = light (toggle local)
    var darkMode by mutableStateOf(true)
        private set

    // ajoute un texte à l'expression
    fun append(text: String) {
        // protège contre plusieurs opérateurs consécutifs si souhaité
        expression += text
    }

    // supprime le dernier caractère
    fun backspace() {
        if (expression.isNotEmpty()) {
            expression = expression.dropLast(1)
        }
    }

    // clear tout
    fun clearAll() {
        expression = ""
        result = ""
    }

    // toggle theme
    fun toggleTheme() {
        darkMode = !darkMode
    }

    // ajoute une ligne dans l'historique (au début)
    private fun addHistoryLine(line: String) {
        history.add(0, line)
        // limite l'historique à 50 entrées pour éviter d'accumuler trop
        if (history.size > 50) history.removeLast()
    }

    // Calcule l'expression courante : utilise eval avancé
    fun calculate() {
        try {
            val expr = expression
                .replace("×", "*")
                .replace("÷", "/")
                .replace("××", "*")
                .replace(" ", "")

            val value = ExpressionEvaluator.evaluate(expr)
            // format propre : si entier, affiche sans .0
            result = if (value.isFinite()) {
                if (value % 1.0 == 0.0) value.toLong().toString() else value.toString()
            } else {
                "Erreur"
            }
            addHistoryLine("$expression = $result")
        } catch (e: Exception) {
            result = "Erreur"
        }
    }

    // calcul direct d'une fonction (ex : sin())
    fun applyFunction(func: String) {
        // ajoute "func(" au texte pour que l'utilisateur continue l'entrée
        expression += "$func("
    }

    // charge une entrée de l'historique dans l'expression
    fun loadFromHistory(line: String) {
        // on récupère la partie avant le '='
        expression = line.substringBefore("=").trim()
        result = line.substringAfter("=").trim()
    }
}
