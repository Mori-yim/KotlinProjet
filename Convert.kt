//package com.example.myapplication1
//
//import androidx.compose.animation.animateColorAsState
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowDropDown
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.lifecycle.ViewModel
////import androidx.lifecycle.viewmodel.compose.viewModel
//import java.text.DecimalFormat
//
//// =================================================================================
//// 1. Architecture et Modèles de Données (Chef de Projet / Architecte)
//// =================================================================================
//
///**
// * Représente une unité de mesure.
// * @param name Nom affiché de l'unité (ex: "Mètre").
// * @param symbol Symbole de l'unité (ex: "m").
// * @param category Catégorie à laquelle appartient l'unité (ex: Distance, Température).
// * @param conversionFactor Facteur de conversion vers l'unité de base (ex: 1 mètre = 1.0 m).
// */
//data class Unit(
//    val name: String,
//    val symbol: String,
//    val category: UnitCategory,
//    val conversionFactor: Double
//)
//
///**
// * Catégories de conversion.
// */
//enum class UnitCategory {
//    DISTANCE,
//    TEMPERATURE
//}
//
///**
// * Liste statique des unités supportées (Définition des paires de conversion).
// */
//object UnitData {
//    val units = listOf(
//        // Catégorie DISTANCE (Base: Mètre)
//        Unit("Mètre", "m", UnitCategory.DISTANCE, 1.0),
//        Unit("Kilomètre", "km", UnitCategory.DISTANCE, 1000.0),
//        Unit("Mile", "mi", UnitCategory.DISTANCE, 1609.34),
//        Unit("Pied", "ft", UnitCategory.DISTANCE, 0.3048),
//
//        // Catégorie TEMPÉRATURE (Base: Celsius)
//        Unit("Celsius", "°C", UnitCategory.TEMPERATURE, 1.0),
//        Unit("Fahrenheit", "°F", UnitCategory.TEMPERATURE, 1.0) // Facteur 1.0 car la conversion est non linéaire
//    )
//
//    fun getUnitsByCategory(category: UnitCategory) = units.filter { it.category == category }
//}
//
//// =================================================================================
//// 2. ViewModel (Logique Métier)
//// =================================================================================
//
///**
// * Gère l'état de l'interface utilisateur et exécute la logique de conversion.
// */
//class ConverterViewModel : ViewModel() {
//
//    // État du champ de saisie de la valeur.
//    var inputValue by mutableStateOf("")
//        private set
//
//    // État de l'unité sélectionnée pour la saisie. Initialisé sur "Celsius" par défaut (pour le visuel).
//    var selectedUnitFrom by mutableStateOf(UnitData.getUnitsByCategory(UnitCategory.TEMPERATURE).first())
//        private set
//
//    // État de l'unité sélectionnée pour le résultat. Initialisé sur "Fahrenheit" par défaut.
//    var selectedUnitTo by mutableStateOf(UnitData.getUnitsByCategory(UnitCategory.TEMPERATURE).last())
//        private set
//
//    // État du résultat de la conversion.
//    var resultValue by mutableStateOf("0.0")
//        private set
//
//    // État de la catégorie actuellement utilisée. Démarre avec TEMPERATURE pour coller au visuel.
//    var currentCategory by mutableStateOf(UnitCategory.TEMPERATURE)
//        private set
//
//    // Gestion de l'affichage des menus déroulants (pour l'interaction)
//    var isDropdownFromExpanded by mutableStateOf(false)
//        private set
//    var isDropdownToExpanded by mutableStateOf(false)
//        private set
//
//    /**
//     * Met à jour la valeur de saisie et filtre pour n'accepter que des nombres.
//     */
//    fun onInputValueChange(newValue: String) {
//        // N'autorise que les chiffres et au plus un point décimal
//        val filteredValue = newValue.filter { it.isDigit() || it == '.' }
//        if (filteredValue.count { it == '.' } <= 1) {
//            inputValue = filteredValue
//        }
//    }
//
//    /**
//     * Met à jour l'unité de départ et réinitialise les unités si la catégorie change.
//     */
//    fun onUnitFromSelected(unit: Unit) {
//        // Si la nouvelle unité appartient à une autre catégorie, réinitialiser la catégorie et les deux unités
//        if (unit.category != currentCategory) {
//            currentCategory = unit.category
//            // Réinitialise l'unité 'To' par défaut dans la nouvelle catégorie
//            val newUnits = UnitData.getUnitsByCategory(currentCategory)
//            selectedUnitTo = newUnits.firstOrNull { it != unit } ?: unit
//        }
//        selectedUnitFrom = unit
//        isDropdownFromExpanded = false
//    }
//
//    /**
//     * Met à jour l'unité d'arrivée.
//     */
//    fun onUnitToSelected(unit: Unit) {
//        selectedUnitTo = unit
//        isDropdownToExpanded = false
//    }
//
//    /**
//     * Active/Désactive l'affichage du menu déroulant 'From'.
//     */
//    fun toggleDropdownFrom(expand: Boolean) {
//        isDropdownFromExpanded = expand
//    }
//
//    /**
//     * Active/Désactive l'affichage du menu déroulant 'To'.
//     */
//    fun toggleDropdownTo(expand: Boolean) {
//        isDropdownToExpanded = expand
//    }
//
//    /**
//     * Exécute la logique de conversion pour la catégorie sélectionnée.
//     * (Développeur Logique Métier 1 & 2)
//     */
//    fun convert() {
//        val value = inputValue.toDoubleOrNull() ?: run {
//            resultValue = "Erreur de saisie"; return // Gère la saisie vide ou invalide
//        }
//
//        if (selectedUnitFrom.category != selectedUnitTo.category) {
//            resultValue = "Catégories incompatibles"; return
//        }
//
//        val result = when (currentCategory) {
//            UnitCategory.DISTANCE -> convertDistance(value)
//            UnitCategory.TEMPERATURE -> convertTemperature(value)
//        }
//
//        // Formate le résultat pour afficher au plus 3 décimales
//        val df = DecimalFormat("#.###")
//        resultValue = df.format(result) + " ${selectedUnitTo.symbol}"
//    }
//
//    /**
//     * Conversion de Distance : utilise un facteur de base (Mètre).
//     */
//    private fun convertDistance(value: Double): Double {
//        // 1. Convertit la valeur initiale en unité de base (Mètres)
//        val valueInBase = value * selectedUnitFrom.conversionFactor
//        // 2. Convertit l'unité de base (Mètres) en unité cible
//        return valueInBase / selectedUnitTo.conversionFactor
//    }
//
//    /**
//     * Conversion de Température : utilise les formules spécifiques.
//     */
//    private fun convertTemperature(value: Double): Double {
//        return when {
//            // C -> F : (C * 9/5) + 32
//            selectedUnitFrom.name == "Celsius" && selectedUnitTo.name == "Fahrenheit" -> (value * 9.0 / 5.0) + 32
//            // F -> C : (F - 32) * 5/9
//            selectedUnitFrom.name == "Fahrenheit" && selectedUnitTo.name == "Celsius" -> (value - 32) * 5.0 / 9.0
//            // Conversions identiques (C->C, F->F)
//            selectedUnitFrom.name == selectedUnitTo.name -> value
//            // Autres conversions (non implémentées ici, ex: Kelvin)
//            else -> {
//                // Pour l'exemple, si C->C ou F->F
//                if (selectedUnitFrom.category == selectedUnitTo.category) value else 0.0
//            }
//        }
//    }
//}
//
//// =================================================================================
//// 3. Composables UI (Développeur UI/UX)
//// =================================================================================
//
///**
// * Thème personnalisé pour reproduire l'esthétique du visuel (Dark Mode + Cyan).
// */
//private val DarkColorScheme = darkColorScheme(
//    primary = Color(0xFF00ADB5), // Couleur principale : Cyan (pour le bouton)
//    onPrimary = Color.Black,
//    surface = Color(0xFF222831), // Fond de la carte (sombre, mais pas noir)
//    onSurface = Color.White,
//    background = Color(0xFF1B1F24), // Fond de l'écran (Darker)
//    onBackground = Color.White
//)
//
///**
// * Application complète du convertisseur d'unités.
// */
//@Composable
//fun UnitConverterApp(viewModel: ConverterViewModel /*= viewModel()*/) {
//    // Utilisation du thème sombre personnalisé
//    MaterialTheme(colorScheme = DarkColorScheme) {
//        // Surface d'arrière-plan
//        Surface(
//            modifier = Modifier.fillMaxSize(),
//            color = MaterialTheme.colorScheme.background
//        ) {
//            // Conteneur centré pour la carte de conversion
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(16.dp),
//                horizontalAlignment = Alignment.CenterHorizontally,
//                verticalArrangement = Arrangement.Center
//            ) {
//                // La carte de conversion elle-même
//                ConverterCard(viewModel)
//            }
//        }
//    }
//}
//
///**
// * Carte principale contenant tous les éléments de l'UI.
// */
//@Composable
//fun ConverterCard(viewModel: ConverterViewModel) {
//    Surface(
//        // Utilise la couleur surface du thème (gris foncé)
//        color = MaterialTheme.colorScheme.surface,
//        shape = RoundedCornerShape(16.dp),
//        shadowElevation = 8.dp,
//        modifier = Modifier
//            .fillMaxWidth(0.9f) // Prend 90% de la largeur
//            .wrapContentHeight()
//    ) {
//        Column(
//            modifier = Modifier
//                .padding(24.dp)
//                .fillMaxWidth(),
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            // Titre de l'application
//            Text(
//                text = "Convertisseur\nd'Unités Simple",
//                fontSize = 28.sp,
//                fontWeight = FontWeight.Bold,
//                color = MaterialTheme.colorScheme.onSurface,
//                modifier = Modifier.padding(bottom = 32.dp)
//            )
//
//            // Champ de saisie de la valeur
//            InputTextField(
//                value = viewModel.inputValue,
//                onValueChange = viewModel::onInputValueChange{},
//                label = "Entrez une valeur"
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // Menu déroulant de l'unité de départ
//            UnitDropdown(
//                label = viewModel.selectedUnitFrom.name,
//                isExpanded = viewModel.isDropdownFromExpanded,
//                onToggleExpand = viewModel::toggleDropdownFrom,
//                onUnitSelected = viewModel::onUnitFromSelected,
//                units = UnitData.getUnitsByCategory(viewModel.currentCategory)
//            )
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // Résultat / Unité d'arrivée
//            ResultField(
//                label = "Résultat",
//                result = viewModel.resultValue,
//                isExpanded = viewModel.isDropdownToExpanded,
//                onToggleExpand = viewModel::toggleDropdownTo,
//                onUnitSelected = viewModel::onUnitToSelected,
//                units = UnitData.getUnitsByCategory(viewModel.currentCategory)
//            )
//
//            Spacer(modifier = Modifier.height(32.dp))
//
//            // Bouton de conversion
//            ConvertButton(onClick = viewModel::convert)
//        }
//    }
//}
//
///**
// * Champ de texte pour la saisie de la valeur.
// */
//@Composable
//fun InputTextField(
//    value: String,
//    onValueChange: (String) -> Unit,
//    label: String
//) {
//    OutlinedTextField(
//        value = value,
//        onValueChange = onValueChange,
//        label = { Text(label) },
//        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//        singleLine = true,
//        colors = OutlinedTextFieldDefaults.colors(
//            unfocusedBorderColor = Color.LightGray.copy(alpha = 0.5f),
//            focusedBorderColor = MaterialTheme.colorScheme.primary,
//            focusedLabelColor = MaterialTheme.colorScheme.primary,
//            cursorColor = MaterialTheme.colorScheme.primary,
//            unfocusedLabelColor = Color.LightGray,
//            // Arrière-plan sombre pour correspondre au visuel
//            focusedContainerColor = Color.Black.copy(alpha = 0.3f),
//            unfocusedContainerColor = Color.Black.copy(alpha = 0.3f)
//        ),
//        shape = RoundedCornerShape(12.dp),
//        modifier = Modifier.fillMaxWidth()
//    )
//}
//
///**
// * Menu déroulant réutilisable pour la sélection de l'unité (From ou To).
// */
//@Composable
//fun UnitDropdown(
//    label: String,
//    isExpanded: Boolean,
//    onToggleExpand: (Boolean) -> Unit,
//    onUnitSelected: (Unit) -> Unit,
//    units: List<Unit>
//) {
//    // La Row agit comme le champ de texte cliquable
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(56.dp)
//            .background(
//                Color.Black.copy(alpha = 0.3f),
//                RoundedCornerShape(12.dp)
//            )
//            .clickable { onToggleExpand(true) } // Interaction: ouvre le menu
//            .padding(horizontal = 16.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.SpaceBetween
//    ) {
//        Text(
//            text = label,
//            color = MaterialTheme.colorScheme.onSurface,
//            fontSize = 16.sp
//        )
//        Icon(
//            imageVector = Icons.Default.ArrowDropDown,
//            contentDescription = "Sélectionner l'unité",
//            tint = Color.White
//        )
//
//        // Menu déroulant lui-même
//        DropdownMenu(
//            expanded = isExpanded,
//            onDismissRequest = { onToggleExpand(false) }, // Interaction: ferme le menu
//            // Personnalisation du fond du menu
//            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
//        ) {
//            units.forEach { unit ->
//                DropdownMenuItem(
//                    text = { Text(unit.name, color = MaterialTheme.colorScheme.onSurface) },
//                    onClick = { onUnitSelected(unit) } // Interaction: sélectionne l'unité
//                )
//            }
//        }
//    }
//}
//
///**
// * Champ de texte/Affichage du résultat.
// * Le label est "Résultat", mais la valeur affichée est le résultat réel ou l'unité cible.
// */
//@Composable
//fun ResultField(
//    label: String,
//    result: String, // Le résultat calculé (ou le label si le menu est cliqué)
//    isExpanded: Boolean,
//    onToggleExpand: (Boolean) -> Unit,
//    onUnitSelected: (Unit) -> Unit,
//    units: List<Unit>
//) {
//    val displayResult = if (isExpanded) label else result // Affiche le résultat calculé
//    val color = MaterialTheme.colorScheme.onSurface
//
//    // La Row agit comme le champ de texte cliquable
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(56.dp)
//            .background(
//                Color.Black.copy(alpha = 0.3f),
//                RoundedCornerShape(12.dp)
//            )
//            // Pour le résultat, nous cliquons sur le Dropdown pour changer l'unité cible,
//            // si la valeur affichée est le résultat calculé, elle n'est pas cliquable pour le changement d'unité.
//            .clickable(enabled = !isExpanded) { /* onToggleExpand(true) */ }
//            .padding(horizontal = 16.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.SpaceBetween
//    ) {
//        Text(
//            text = displayResult,
//            color = color,
//            fontSize = 16.sp,
//            fontWeight = FontWeight.Normal // Reste Normal pour les résultats
//        )
//
//        // Pour la sélection de l'unité cible (affichage "Résultat" du visuel)
//        Icon(
//            imageVector = Icons.Default.ArrowDropDown,
//            contentDescription = "Sélectionner l'unité cible",
//            tint = Color.White,
//            modifier = Modifier.clickable { onToggleExpand(true) } // Interaction: ouvre le menu
//        )
//
//        // Menu déroulant
//        DropdownMenu(
//            expanded = isExpanded,
//            onDismissRequest = { onToggleExpand(false) },
//            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
//        ) {
//            units.forEach { unit ->
//                DropdownMenuItem(
//                    text = { Text(unit.name, color = MaterialTheme.colorScheme.onSurface) },
//                    onClick = { onUnitSelected(unit) } // Interaction: sélectionne l'unité cible
//                )
//            }
//        }
//    }
//}
//
///**
// * Bouton de conversion avec animation de couleur pour l'effet de clic.
// */
//@Composable
//fun ConvertButton(onClick: () -> Unit) {
//    // Utilisation d'animateColorAsState pour un effet visuel de Material Design 3
//    val primaryColor = MaterialTheme.colorScheme.primary
//    val buttonColor by animateColorAsState(
//        targetValue = primaryColor,
//        label = "ButtonColorAnimation"
//    )
//
//    Button(
//        onClick = onClick, // Interaction: appelle la fonction de conversion
//        colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
//        shape = RoundedCornerShape(12.dp),
//        modifier = Modifier
//            .fillMaxWidth()
//            .height(56.dp),
//        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
//    ) {
//        Text(
//            text = "Convertir",
//            fontSize = 18.sp,
//            fontWeight = FontWeight.Bold,
//            color = MaterialTheme.colorScheme.onPrimary
//        )
//    }
//}
//
//// =================================================================================
//// Preview pour le rendu visuel
//// =================================================================================
//
//@Preview(showBackground = true)
//@Composable
//fun UnitConverterPreview() {
//    // Utilise le ViewModel par défaut pour la prévisualisation
//    UnitConverterApp(
//        viewModel = TODO()
//    )
//}