package com.example.myapplication1

import kotlin.math.*

// Petit parser shunting-yard + RPN evaluator pour sécurité et puissance.
// Supporte : + - * / ^, fonctions: sin, cos, tan, asin, acos, atan, ln, log, sqrt, exp,
// factorial (!), percent (% as suffix or operator), mod, deg/rad conversion via functions deg() rad()
object ExpressionEvaluator {

    private val functions = setOf(
        "sin","cos","tan","asin","acos","atan",
        "sinh","cosh","tanh","ln","log","sqrt","exp","abs","fact","deg","rad"
    )

    // PUBLIC : evaluate expression string -> Double
    fun evaluate(input: String): Double {
        val tokens = tokenize(input)
        val rpn = toRPN(tokens)
        return evalRPN(rpn)
    }

    // Tokenization : sépare nombres, opérateurs, fonctions et parenthèses
    private fun tokenize(s: String): List<String> {
        val tokens = mutableListOf<String>()
        var i = 0
        while (i < s.length) {
            val c = s[i]
            when {
                c.isWhitespace() -> i++
                c.isDigit() || c == '.' -> {
                    val start = i
                    while (i < s.length && (s[i].isDigit() || s[i] == '.')) i++
                    tokens.add(s.substring(start, i))
                }
                c.isLetter() -> {
                    val start = i
                    while (i < s.length && s[i].isLetter()) i++
                    tokens.add(s.substring(start, i))
                }
                c == ',' -> { tokens.add(","); i++ } // pour fonctions multi-arg (si implementé)
                else -> {
                    // opérateurs ou parenthèses
                    tokens.add(c.toString()); i++
                }
            }
        }
        return tokens
    }

    // Conversion infix -> RPN (shunting-yard)
    private fun toRPN(tokens: List<String>): List<String> {
        val output = mutableListOf<String>()
        val ops = ArrayDeque<String>()

        fun prec(op: String) = when(op) {
            "+", "-" -> 1
            "*", "/", "mod" -> 2
            "^" -> 3
            else -> 0
        }

        fun isLeftAssoc(op: String) = op != "^"

        for (token in tokens) {
            when {
                token.toDoubleOrNull() != null -> output.add(token)
                functions.contains(token.lowercase()) -> ops.addFirst(token.lowercase())
                token == "," -> {
                    while (ops.isNotEmpty() && ops.first() != "(") {
                        output.add(ops.removeFirst())
                    }
                }
                token == "(" -> ops.addFirst(token)
                token == ")" -> {
                    while (ops.isNotEmpty() && ops.first() != "(") {
                        output.add(ops.removeFirst())
                    }
                    if (ops.isNotEmpty() && ops.first() == "(") ops.removeFirst()
                    if (ops.isNotEmpty() && functions.contains(ops.first())) {
                        output.add(ops.removeFirst())
                    }
                }
                else -> { // opérateur
                    var o1 = token
                    while (ops.isNotEmpty()) {
                        val o2 = ops.first()
                        if ((functions.contains(o2)) ||
                            (prec(o2) > prec(o1)) ||
                            (prec(o2) == prec(o1) && isLeftAssoc(o1))
                        ) {
                            output.add(ops.removeFirst())
                        } else break
                    }
                    ops.addFirst(o1)
                }
            }
        }

        while (ops.isNotEmpty()) output.add(ops.removeFirst())
        return output
    }

    // Évaluation du RPN
    private fun evalRPN(rpn: List<String>): Double {
        val stack = ArrayDeque<Double>()
        for (token in rpn) {
            when {
                token.toDoubleOrNull() != null -> stack.addFirst(token.toDouble())
                functions.contains(token) -> {
                    val a = stack.removeFirstOrNull() ?: throw IllegalArgumentException("Arg manquant")
                    val res = applyFunction(token, a)
                    stack.addFirst(res)
                }
                token == "!" -> {
                    val a = stack.removeFirstOrNull() ?: throw IllegalArgumentException("Arg manquant")
                    val res = factorial(a.toInt())
                    stack.addFirst(res.toDouble())
                }
                token == "%" -> {
                    val a = stack.removeFirstOrNull() ?: throw IllegalArgumentException("Arg manquant")
                    stack.addFirst(a / 100.0)
                }
                token == "mod" -> {
                    val b = stack.removeFirst()
                    val a = stack.removeFirst()
                    stack.addFirst(a % b)
                }
                else -> {
                    // opérateurs binaires
                    val b = stack.removeFirstOrNull() ?: throw IllegalArgumentException("Arg manquant")
                    val a = stack.removeFirstOrNull() ?: throw IllegalArgumentException("Arg manquant")
                    val res = when (token) {
                        "+" -> a + b
                        "-" -> a - b
                        "*" -> a * b
                        "/" -> a / b
                        "^" -> a.pow(b)
                        else -> throw IllegalArgumentException("Op inconnu $token")
                    }
                    stack.addFirst(res)
                }
            }
        }
        return stack.firstOrNull() ?: Double.NaN
    }

    // applique une fonction uniaire
    private fun applyFunction(name: String, a: Double): Double {
        return when (name) {
            "sin" -> sin(a)
            "cos" -> cos(a)
            "tan" -> tan(a)
            "asin" -> asin(a)
            "acos" -> acos(a)
            "atan" -> atan(a)
            "sinh" -> sinh(a)
            "cosh" -> cosh(a)
            "tanh" -> tanh(a)
            "ln" -> ln(a)
            "log" -> log10(a)
            "sqrt" -> sqrt(a)
            "exp" -> exp(a)
            "abs" -> abs(a)
            "deg" -> Math.toDegrees(a)
            "rad" -> Math.toRadians(a)
            "fact" -> factorial(a.toInt()).toDouble()
            else -> throw IllegalArgumentException("Fonction inconnue $name")
        }
    }

    // factorial simple (pour n >= 0)
    private fun factorial(n: Int): Long {
        if (n < 0) throw IllegalArgumentException("factorial négatif")
        var res = 1L
        for (i in 2..n) res *= i
        return res
    }
}
