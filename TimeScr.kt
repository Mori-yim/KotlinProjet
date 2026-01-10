package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur



import androidx.compose.runtime.*
//mport com.example.unitconverter.utils.*

@Composable
fun TimeScreen() {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    ConverterLayout(
        title = "Time Converter",
        inputLabel = "Hours",
        resultLabel = "Minutes",
        onConvert = { /*result = convertHoursToMinutes(it)*/ },
        input = input,
        onInputChange = { input = it },
        result = result
    )
}
