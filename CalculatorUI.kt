package com.example.myapplication1

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
//import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Composable principal (app) : applique le thème en fonction du ViewModel
@Composable
fun ScientificCalculatorApp(viewModel: CalculatorViewModel) {
    val dark = viewModel.darkMode
    val colors = if (dark) darkColorScheme() else lightColorScheme()

    MaterialTheme(colorScheme = colors) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = colors.background
        ) {
            CalculatorScreen(viewModel = viewModel)
        }
    }
}

// Main Screen : layout général
@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel) {

    // Observes du ViewModel
    val expression by remember { derivedStateOf { viewModel.expression } }
    val result by remember { derivedStateOf { viewModel.result } }
    val history = viewModel.history

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        // Header : titre + toggle theme + erase/backspace rapide
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Calculatrice Scientifique",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Row {
                IconButton(onClick = { viewModel.toggleTheme() }) {
                    Icon(
                        imageVector = if (viewModel.darkMode) Icons.Default.DateRange else Icons.Default.Settings,
                        contentDescription = "Toggle Theme"
                    )
                }
                IconButton(onClick = { viewModel.clearAll() }) {
                    Text("C")
                }
                IconButton(onClick = { viewModel.backspace() }) {
                    Text("⌫")
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Affichage expression + résultat
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.28f)
                .background(MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.medium)
                .padding(12.dp),
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = expression,
                fontSize = 28.sp,
                maxLines = 3
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = result,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4CAF50)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Zone boutons + historique côte à côte
        Row(modifier = Modifier.weight(0.72f)) {
            // Grille bouton
            Column(modifier = Modifier.weight(0.65f)) {
                val rows = listOf(
                    listOf("sin", "cos", "tan", "ln", "log"),
                    listOf("asin","acos","atan","sqrt","^"),
                    listOf("7","8","9","÷","%"),
                    listOf("4","5","6","×","mod"),
                    listOf("1","2","3","-","!"),
                    listOf("0",".","(",")","+"),
                    listOf("deg","rad","ans","C","=")
                )

                rows.forEach { row ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        row.forEach { label ->
                            CalculatorKey(label = label, onClick = {
                                when (label) {
                                    "=" -> viewModel.calculate()
                                    "C" -> viewModel.clearAll()
                                    "ans" -> viewModel.append(viewModel.result)
                                    "!" -> viewModel.append("!")
                                    "mod" -> viewModel.append("mod")
                                    "%" -> viewModel.append("%")
                                    "deg","rad" -> viewModel.append("$label(")
                                    else -> viewModel.append(label)
                                }
                            })
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Historique
            Column(modifier = Modifier.weight(0.35f)) {
                Text("Historique", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                LazyColumn {
                    items(history) { line ->
                        HistoryItem(line = line, onClick = { viewModel.loadFromHistory(line) })
                    }
                }
            }
        }
    }
}

// Bouton stylé + petite animation scale sur tap
@Composable
fun CalculatorKey(label: String, onClick: () -> Unit) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (pressed) 0.92f else 1f, animationSpec = tween(120))
    Button(
        onClick = {
            pressed = true
            onClick()
            // release animation courte
            pressed = false
        },
        modifier = Modifier
            //.weight(1f)
            .height(64.dp)
            .scale(scale),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Text(text = label, fontSize = 18.sp)
    }
}

// Item d'historique (cliquable pour recharger)
@Composable
fun HistoryItem(line: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
            .clickable { onClick() }
            .animateContentSize()
    ) {
        Text(text = line, modifier = Modifier.weight(1f))
    }
}

@Preview(showSystemUi = true, device = "spec:width=411dp,height=891dp,dpi=420,isRound=false,chinSize=0dp,orientation=portrait,cutout=none,navigation=gesture")
@Composable
fun ComposPreview(){
    ScientificCalculatorApp()
}
