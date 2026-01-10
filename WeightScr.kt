package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.runtime.*
//import com.example.unitconverter.utils.*

@Composable
fun WeightScreen() {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    ConverterLayout(
        title = "Weight & Mass",
        inputLabel = "Kilograms",
        resultLabel = "Grams",
        onConvert = { result = convertKgToG(it) },
        input = input,
        onInputChange = { input = it },
        result = result
    )
}


