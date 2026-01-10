package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
//import kotlin.collections.listOf

@Composable
fun HomeScreen(navController: NavController) {

    // Fond sombre radial
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF0F2027), Color(0xFF203A43), Color(0xFF2C5364))
                )
            )
    ) {

        // Carte centrale
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(30.dp))
                .background(Color(0xFF1C2B38))
                .padding(20.dp)
        ) {

            Text(
                text = "Unit Converter",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Text(
                text = "Choose a category",
                color = Color.LightGray
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Grille 2 colonnes
            GridItem("Length") { navController.navigate("length") }
            GridItem("Weight & Mass") { navController.navigate("weight") }
            GridItem("Time / Volume") { navController.navigate("time") }
            GridItem("Data") { navController.navigate("data") }
            GridItem("Area") { navController.navigate("area") }
            GridItem("Speed") { navController.navigate("speed") }

            Spacer(modifier = Modifier.height(30.dp))

            // Bouton +
            FloatingActionButton(
                onClick = {},
                containerColor = Color(0xFF1DA1F2),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    }
}

@Composable
fun GridItem(title: String, onClick: () -> Unit) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth()
            .height(90.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Green)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text = title, color = Color.Black, modifier = Modifier.padding(start = 100.dp, top = 30.dp), fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun homPrev(){
    val navController = rememberNavController()
    //navController = navController
  HomeScreen(navController = navController)
}
