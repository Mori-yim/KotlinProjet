package com.example.myapplication1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
//import androidx.compose.material.icons.filled.Facebook
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Search // Utilisé comme icône Google/Autres
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.ShoppingCart
import com.example.myapplication1.ui.theme.MyApplication1Theme

// Définitions de couleurs personnalisées pour le visuel
val PrimaryGreen = Color(0xFF1E885B) // Couleur verte foncée pour l'accentuation et le panneau droit
val LightGreyBackground = Color(0xFFF0F0F0) // Couleur gris clair pour le fond général

class Login : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplication1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = LightGreyBackground // Le fond très clair autour du formulaire
                ) {
                    // Centrer le contenu (le formulaire divisé) sur l'écran
                    Box(contentAlignment = Alignment.Center) {
                        SplitLoginScreen()
                    }
                }
            }
        }
    }
}

// Fonction Composable principale
@Composable
fun SplitLoginScreen() {
    // Largeur et hauteur maximales pour le conteneur du formulaire
    val containerWidth = 800.dp
    val containerHeight = 500.dp

    Row(
        modifier = Modifier
            .width(containerWidth)
            .height(containerHeight)
            .background(Color.White) // Fond blanc par défaut, masqué par les deux panneaux
    ) {
        // --- 1. Panneau de Connexion (Gauche) ---
        SignInPanel(
            modifier = Modifier
                .weight(1f) // Prend la moitié de la largeur
                .fillMaxHeight()
                .background(Color.White)
        )

        // --- 2. Panneau de Bienvenue (Droit) ---
        WelcomePanel(
            modifier = Modifier
                .weight(1f) // Prend l'autre moitié de la largeur
                .fillMaxHeight()
                .background(PrimaryGreen)
        )
    }
}

// Composant pour le Panneau de Connexion (Gauche)
@Composable
fun SignInPanel(modifier: Modifier) {
    var username by remember { mutableStateOf("Username") }
    var password by remember { mutableStateOf("••••••") }

    Column(
        modifier = modifier.padding(horizontal = 48.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Titre "Signin"
        Text(
            text = "Signin",
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            color = Color.Black,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Champ Username
        CustomTextField(
            value = username,
            onValueChange = { username = it },
            icon = Icons.Default.AccountCircle
        )
        Spacer(Modifier.height(16.dp))

        // Champ Password
        CustomTextField(
            value = password,
            onValueChange = { password = it },
            icon = Icons.Default.Lock
        )
        Spacer(Modifier.height(32.dp))

        // Bouton Signin
        Button(
            onClick = { /* Action de connexion */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
            shape = RoundedCornerShape(4.dp)
        ) {
            Text("Signin", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
        }

        Spacer(Modifier.height(16.dp))

        // Texte de séparation
        Text(
            text = "or signin with",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // Icônes de connexion sociale
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            SocialIcon(Icons.Default.Face, Color(0xFF3b5998)) // Facebook Blue
            SocialIcon(Icons.Default.MailOutline, Color(0xFFdb4437)) // Google Red
            SocialIcon(Icons.Default.AccountBox, Color(0xFF0e76a8)) // LinkedIn Blue
        }
    }
}

// Composant pour le Panneau de Bienvenue (Droit)
@Composable
fun WelcomePanel(modifier: Modifier) {
    Column(
        modifier = modifier.padding(48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Titre
        Text(
            text = "Welcome back!",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Description
        Text(
            text = "Welcome back! We are so happy to have you here. It's great to see you again. We hope you had a safe and enjoyable time away.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White.copy(alpha = 0.8f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        // Question / Bouton de Sign-up
        Text(
            text = "No account yet? Signup",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = Color.White,
            modifier = Modifier
                .padding(8.dp)
                .background(Color.Transparent) // Pas de couleur de fond pour ce texte
        )
    }
}

// Composant réutilisable pour les champs de texte simples
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTextField(value: String, onValueChange: (String) -> Unit, icon: ImageVector) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(4.dp),
        singleLine = true,
        // Personnalisation des couleurs pour le fond blanc plein
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            disabledContainerColor = Color.White,
            focusedBorderColor = Color.LightGray,
            unfocusedBorderColor = Color.LightGray,
        )
    )
}

// Composant pour les icônes sociales
@Composable
fun SocialIcon(icon: ImageVector, color: Color) {
    Icon(
        imageVector = icon,
        contentDescription = null,
        tint = color,
        modifier = Modifier.size(28.dp) // Taille de l'icône
    )
}

@Preview(showBackground = true, widthDp = 800, heightDp = 500)
@Composable
fun SplitLoginPreview() {
    MyApplication1Theme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = LightGreyBackground
        ) {
            Box(contentAlignment = Alignment.Center) {
                SplitLoginScreen()
            }
        }
    }
}
