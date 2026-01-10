package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ConverterLayout(
    title: String,
    inputLabel: String,
    resultLabel: String,
    onConvert: (String) -> Unit,
    input: String,
    onInputChange: (String) -> Unit,
    result: String
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(title, style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = input,
            onValueChange = onInputChange,
            label = { Text(inputLabel) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { onConvert(input) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Convert")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Result: $result $resultLabel")
    }
}

@Preview(showBackground = true)
@Composable
fun LayoutPrev(){
    ConverterLayout(
        title = "Weig",
        inputLabel = TODO(),
        resultLabel = TODO(),
        onConvert = TODO(),
        input = TODO(),
        onInputChange = TODO(),
        result = TODO()
    )
}
