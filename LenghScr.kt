package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
//import com.example.unitconverter.utils.convertLength

@Composable
fun LengthScreen() {

    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0") }

//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(20.dp)
//    ) {
//
//        Text("Length Converter", style = MaterialTheme.typography.headlineMedium)
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        OutlinedTextField(
//            value = input,
//            onValueChange = { input = it },
//            label = { Text("Meters") }
//        )
//
//        Spacer(modifier = Modifier.height(10.dp))
//
//        Button(
//            onClick = {
//                result = convertLength(input)
//            }
//        ) {
//            Text("Convert to Kilometers")
//        }
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Text("Result: $result km")
//    }

    ConverterLayout(
        title = "Length Converter",
        inputLabel = "Meters",
        resultLabel = "Kilometers",
        onConvert = { result = convertMetersToKm(it) },
        input = input,
        onInputChange = { input = it },
        result = result
    )

}

private fun ColumnScope.convertLength(input: String): String {
    return("Provide the return value")
}


//fun convertLength(value: String): String {
//    return try {
//        val meters = value.toDouble()
//        (meters / 1000).toString()
//    } catch (e: Exception) {
//        "Invalid input"
//    }
//}



@Preview(showBackground = true)
@Composable
fun LengPre(){
    LengthScreen()
}