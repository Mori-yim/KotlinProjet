package com.example.myapplication1

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LogFace(){
    Column (modifier = Modifier.padding(20.dp)){
        Text("<", fontWeight = FontWeight.Bold, fontSize = 32.sp)
        Spacer(modifier = Modifier.padding(50.dp))

//        Image(
//            painter = painterResource(id=R.drawable),
//            contentDescription = "logoorg",
//            modifier = Modifier.size(35.dp)
//        )
        Box(modifier = Modifier.border(width = 80.dp, color = Color.Black, shape = RoundedCornerShape(16.dp))){
           //Text("F")
        }
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {Text("numero mobile ou email")},

        )
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {Text("Mot de passe")}
            //modifier = Modifier.cl
            )
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {Text("Se connecter", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.padding(10.dp))},
            //modifier = Modifier.padding( 20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.Blue,
                disabledContainerColor = Color.Blue,
            )


            )
    }
}
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun FacebookPreview(){
    LogFace()
}

@Composable
fun Logscreen(){
    var text by remember { mutableStateOf("") }
    Column {
        TextField(
            value = "text",
            onValueChange = {text=it}

        )
        Text("text=$text")
    }

}
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun FacebooPreview(){
    Logscreen()
}