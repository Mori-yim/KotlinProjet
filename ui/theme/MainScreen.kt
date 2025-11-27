package com.example.myapplication1.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication1.ScientificCalculatorApp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewmodel.compose.
import com.example.myapplication1.viewmodel.ConverterViewModel
import androidx.lifecycle.ViewModel
@Composable
fun MainScreen(vm: ConverterViewModel /*= viewModel()*/) {

    // Arrière-plan foncé
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1E1E)),
        contentAlignment = Alignment.Center
    ) {

        // Carte noire arrondie
        Column(
            modifier = Modifier
                .background(Color(0xFF2A2A2A), RoundedCornerShape(20.dp))
                .padding(25.dp)
                .width(320.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // TITRE
            Text(
                text = "Convertisseur\n d'Unités Simple",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(Modifier.height(25.dp))

            //-------------------------
            // Champ texte entrée
            //-------------------------
            TextField(
                value = vm.inputValue.value,
                onValueChange = { vm.inputValue.value = it },
                placeholder = { Text("Entrez une valeur") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF1F1F1F),
                    unfocusedContainerColor = Color(0xFF1F1F1F),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Color.White
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(15.dp))

            //-------------------------
            // Dropdown From
            //-------------------------
            UnitDropdown(
                label = vm.selectedFrom.value,
                items = vm.units,
                onSelect = { vm.selectedFrom.value = it }
            )

            Spacer(Modifier.height(15.dp))

            //-------------------------
            // Dropdown To
            //-------------------------
            UnitDropdown(
                label = vm.selectedTo.value,
                items = vm.units,
                onSelect = { vm.selectedTo.value = it }
            )

            Spacer(Modifier.height(25.dp))

            //-------------------------
            // Bouton Convertir
            //-------------------------
            Button(
                onClick = { vm.convert() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2BBEC3)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ) {
                Text("Convertir", fontSize = 18.sp, color = Color.White)
            }

            Spacer(Modifier.height(15.dp))

            //-------------------------
            // Affichage résultat
            //-------------------------
            Text(
                text = "Résultat : ${vm.resultValue.value}",
                fontSize = 22.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun UnitDropdown(label: String, items: List<String>, onSelect: (String) -> Unit) {

    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color(0xFF1F1F1F),
                contentColor = Color.White
            )
        ) {
            Text(label)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = Color(0xFF2A2A2A)
        ) {
            items.forEach { opt ->
                DropdownMenuItem(
                    text = { Text(opt, color = Color.White) },
                    onClick = {
                        expanded = false
                        onSelect(opt)
                    }
                )
            }
        }
    }
}

@Preview(showSystemUi = true, device = "spec:width=411dp,height=891dp,dpi=420,isRound=false,chinSize=0dp,orientation=portrait,cutout=none,navigation=gesture",
    showBackground = true
)
@Composable
fun ComposanPreview(){
    MainScreen(
        vm = ConverterViewModel()/*TODO()*/
    )
}
