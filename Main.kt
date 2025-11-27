package com.example.myapplication1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.*

// ---------------------------
// ACTIVITÉ PRINCIPALE
// ---------------------------
class Main : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // setContent permet d'afficher l'interface Compose
        setContent {
            ScientificCalculatorApp()
        }
    }
}

// ---------------------------
// THEME + MAIN SCREEN
// ---------------------------
@Composable
fun ScientificCalculatorApp() {
    // MaterialTheme = thème moderne M3
    MaterialTheme(
        colorScheme = darkColorScheme() // mode sombre très professionnel
    ) {
        CalculatorScreen()
    }
}

// ---------------------------
// ÉCRAN PRINCIPAL DE LA CALCULATRICE
// ---------------------------
@Composable
fun CalculatorScreen() {

    // "expression" = ce que l'utilisateur tape
    var expression by remember { mutableStateOf("") }

    // "result" = réponse finale
    var result by remember { mutableStateOf("") }

    // Fonction de calcul
    fun calculate() {
        try {
            // Remplacement des opérateurs symboliques en Kotlin math
            val exp = expression
                .replace("×", "*")
                .replace("÷", "/")
                .replace("√", "sqrt")

            // Utilisation de l'interpréteur Kotlin intégré
            val value = evalExpression(exp)
            result = value.toString()
        } catch (e: Exception) {
            result = "Erreur"
        }
    }

    // ---------------------------
    // LAYOUT PRINCIPAL
    // ---------------------------
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101010))
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        // AFFICHAGE DU TEXTE
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = expression,
                color = Color.White,
                fontSize = 32.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.padding(vertical = 8.dp)
            )
            Text(
                text = result,
                color = Color(0xFF4CAF50),
                fontSize = 40.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        // ---------------------------
        // LES BOUTONS
        // ---------------------------
        val buttons = listOf(
            listOf("sin", "cos", "tan", "log", "ln"),
            listOf("(", ")", "√", "^", "%"),
            listOf("7", "8", "9", "÷"),
            listOf("4", "5", "6", "×"),
            listOf("1", "2", "3", "-"),
            listOf("0", ".", "=", "+")
        )

        Column {
            buttons.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    row.forEach { label ->
                        CalcButton(
                            text = label,
                            modifier = Modifier.weight(1f).padding(6.dp)
                        ) {
                            when (label) {
                                "=" -> calculate()
                                else -> expression += label
                            }
                        }
                    }
                }
            }
        }
    }
}

// ---------------------------
// STYLE DU BOUTON
// ---------------------------
@Composable
fun CalcButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2C)),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.height(70.dp)
    ) {
        Text(text, fontSize = 22.sp, color = Color.White)
    }
}

// ---------------------------
// MOTEUR DE CALCUL INTERNE
// ---------------------------
fun evalExpression(expression: String): Double {
    return try {
        when {
            expression.startsWith("sin") -> sin(expression.drop(3).toDouble())
            expression.startsWith("cos") -> cos(expression.drop(3).toDouble())
            expression.startsWith("tan") -> tan(expression.drop(3).toDouble())
            expression.startsWith("log") -> log10(expression.drop(3).toDouble())
            expression.startsWith("ln")  -> ln(expression.drop(2).toDouble())
            expression.startsWith("sqrt") -> sqrt(expression.drop(4).toDouble())
            "^" in expression -> {
                val (a, b) = expression.split("^")
                a.toDouble().pow(b.toDouble())
            }
            "%" in expression -> {
                val (a, b) = expression.split("%")
                (a.toDouble() / 100) * b.toDouble()
            }
            else -> expression.toDouble()
        }
    } catch (e: Exception) {
        Double.NaN
    }
}


@Preview(showSystemUi = true, device = "spec:width=411dp,height=891dp,dpi=420,isRound=false,chinSize=0dp,orientation=portrait,cutout=none,navigation=gesture")
@Composable
fun ComposanPreview(){
    ScientificCalculatorApp()
}




