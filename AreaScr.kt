package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

//import com.example.unitconverter.utils.*

@Composable
fun AreaScreen() {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    ConverterLayout(
        title = "Area Converter",
        inputLabel = "m²",
        resultLabel = "km²",
        onConvert = { result = convertM2ToKm2(it) },
        input = input,
        onInputChange = { input = it },
        result = result
    )
}

@Preview(showBackground = true)
@Composable
fun AraPrvi(){
    AreaScreen()
}
