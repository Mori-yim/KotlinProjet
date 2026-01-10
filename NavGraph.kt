package com.example.scientificcalculatorapp.com.example.scientificcalculatorapp.convertisseur

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.*
//import com.example.unitconverter.screens.*

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") { HomeScreen(navController) }
        composable("length") { LengthScreen() }
        composable("weight") { WeightScreen() }
        composable("time") { TimeScreen() }
        composable("data") { DataScreen() }
        composable("area") { AreaScreen() }
        composable("speed") { SpeedScreen() }
    }
}

@Preview(showBackground = true)
@Composable
fun NavPrev(){
    NavGraph()
}
