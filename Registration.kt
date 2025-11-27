package com.example.myapplication1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.PopupProperties
import com.example.myapplication1.ui.theme.MyApplication1Theme

// Définition des couleurs personnalisées pour le dégradé de fond
val PurpleGradientStartt = Color(0xFFE91E63) // Une nuance de magenta/rose foncé
val PurpleGradientEndd = Color(0xFF673AB7)   // Une nuance de violet

class Registration : ComponentActivity() {
    override fun onCreate(savedInstanceState2: Bundle?) {
        super.onCreate(savedInstanceState2)
        setContent {
            MyApplication1Theme {
                // Un fond dégradé pour toute l'application
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(PurpleGradientStartt, PurpleGradientEndd)
                            )
                        ),
                    contentAlignment = Alignment.Center // Centrer le contenu du formulaire
                ) {
                    RegistrationFormScreen2()
                    //MyApplication1FormS
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationFormScreen2() {
    // États pour gérer les valeurs des champs de texte et les sélections
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var birthday by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf("Male") } // "Male" ou "Female"

    // État pour le DropdownMenu
    val options = listOf("Choose option", "Option 1", "Option 2", "Option 3")
    var expanded by remember { mutableStateOf(false) }
    var selectedOptionText by remember { mutableStateOf(options[0]) }

    Card(
        modifier = Modifier
            .fillMaxWidth(0.8f) // Occupe 80% de la largeur de l'écran
            .wrapContentHeight(), // Ajuste la hauteur au contenu
        shape = RoundedCornerShape(8.dp), // Coins légèrement arrondis
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface) // Fond blanc pour la carte
    ) {
        Column(
            modifier = Modifier.padding(24.dp) // Padding intérieur de la carte
        ) {
            // Titre du formulaire
            Text(
                text = "Registration form",
                style = MaterialTheme.typography.headlineSmall, // Taille de texte plus grande
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Ligne pour Nom et Prénom
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedTextField(
                    value = firstName,
                    onValueChange = { firstName = it },
                    label = { Text("First Name") },
                modifier = Modifier.weight(1f).padding( start = 8.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    )
                )
                OutlinedTextField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    label = { Text("Last Name") },
                    modifier = Modifier.weight(1f).padding(start = 8.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    )
                )
            }

            Spacer(Modifier.height(16.dp))
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = {Text("Email")},
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,

            )
            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedTextField(
                value = "",
                onValueChange = {},
                label = {Text("Password")},
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                )
            )

            // Ligne pour Date de Naissance et Genre
            /*Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Champ Date de Naissance
                OutlinedTextField(
                    value = birthday,
                    onValueChange = { birthday = it },
                    label = { Text("Birthday") },
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    trailingIcon = { Icon(Icons.Default.ArrowDropDown, contentDescription = "Select Date") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    )
                )*/

                // Groupe de Radio Buttons pour le Genre
               /* Row(
                    modifier = Modifier.weight(1f).padding(start = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Gender", style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.width(8.dp))
                    Row(Modifier.selectable(
                        selected = (selectedGender == "Male"),
                        onClick = { selectedGender = "Male" }
                    ), verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedGender == "Male"),
                            onClick = { selectedGender = "Male" }
                        )
                        Text("Male")
                    }
                    Spacer(Modifier.width(8.dp))
                    Row(Modifier.selectable(
                        selected = (selectedGender == "Female"),
                        onClick = { selectedGender = "Female" }
                    ), verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = (selectedGender == "Female"),
                            onClick = { selectedGender = "Female" }
                        )
                        Text("Female")
                    }
                }
            }*/

            Spacer(Modifier.height(16.dp))

            // Ligne pour Email et Téléphone
            /*Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.weight(1f).padding(end = 8.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    )
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("Phone Number") },
                    modifier = Modifier.weight(1f).padding(start = 8.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        disabledContainerColor = Color.White,
                    )
                )
            }*/

            Spacer(Modifier.height(16.dp))

            // Dropdown Menu pour "Subject"
            /*Column {
                Text(text = "Subject", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(bottom = 4.dp))
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !it },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedOptionText,
                        onValueChange = {},
                        readOnly = true,
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor().fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            disabledContainerColor = Color.White,
                        )
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        //properties = PopupProperties(focusable = false) // Permet de ne pas perdre le focus sur le TextField
                    ) {
                        options.forEach { selectionOption ->
                            DropdownMenuItem(
                                text = { Text(selectionOption) },
                                onClick = {
                                    selectedOptionText = selectionOption
                                    expanded = false
                                },
                                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                            )
                        }
                    }
                }
            }*/

            Spacer(Modifier.height(24.dp))

            // Bouton de soumission
            Button(
                onClick = {
                    // Logique de soumission du formulaire ici
                    println("Form Submitted:")
                    println("First Name: $firstName")
                    println("Last Name: $lastName")
                    println("Birthday: $birthday")
                    println("Gender: $selectedGender")
                    println("Email: $email")
                    println("Phone: $phone")
                    println("Subject: $selectedOptionText")
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(4.dp) // Coins légèrement arrondis pour le bouton
            ) {
                Text("Submit")
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640, showSystemUi = true)
@Composable
fun RegistrationFormPreview2() {
    MyApplication1Theme {
        // Appliquer le dégradé de fond au Preview également
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(PurpleGradientStart, PurpleGradientEnd)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            RegistrationFormScreen2()
        }
    }
}
