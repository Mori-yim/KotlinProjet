package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.runtime.*
//import com.example.unitconverter.utils.*

@Composable
fun SpeedScreen() {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    ConverterLayout(
        title = "Speed Converter",
        inputLabel = "km/h",
        resultLabel = "m/s",
        onConvert = { result = convertKmhToMs(it) },
        input = input,
        onInputChange = { input = it },
        result = result
    )
}
