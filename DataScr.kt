package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.runtime.*
//import com.example.unitconverter.utils.*

@Composable
fun DataScreen() {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    ConverterLayout(
        title = "Data Converter",
        inputLabel = "MB",
        resultLabel = "GB",
        onConvert = { /*(result = convertMbToGb(it))*/ },
        input = input,
        onInputChange = { input = it },
        result = result
    )
}

