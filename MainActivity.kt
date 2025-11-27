package com.example.myapplication1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication1.ui.theme.AppTheme
import com.example.myapplication1.ui.theme.MainScreen
import com.example.myapplication1.ui.theme.MyApplication1Theme
import com.example.myapplication1.viewmodel.ConverterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication1Theme {
                //Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Morino bienvenue sur Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    //Composant()
                    //SplitLoginScreen()
                    //CalculatorScreen()
                    //RegistrationFormScreen2()
                   /* AppTheme {
                        MainScreen(
                            vm = ConverterViewModel()
                        )
                    }*/
                Greeting(
                        name = "Morino bienvenue sur Android"
                        //modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }

//}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplication1Theme {
        Greeting("Android")
    }
}

//creation d'un composant
@Composable
fun Composant(typeExecice: String){
    Column {
        Text("Bonjour Jetpack, Entrer votre nom")
        Text("Bonjour $typeExecice")
        TextField(value = "", onValueChange = {

        }, modifier = Modifier.padding(20.dp)
        )
        OutlinedTextField(value = typeExecice, onValueChange = {})
        Button(onClick = {}) {
            Text("Button exemple")
        }
    }
}

//@Preview(showSystemUi = true, device = "spec:width=411dp,height=891dp,dpi=420,isRound=false,chinSize=0dp,orientation=portrait,cutout=none,navigation=gesture")
//@Composable
//fun ComposantPreview(){
//    Composant(typeExecice = "Bonjour Jetpack")
//}

//realisation page de login
@Composable
fun Composantt(){
    //
    Column(
        modifier = Modifier.padding(all = 16.dp)
        ) {
        Text("Login", fontWeight = FontWeight.Bold, fontSize = 32.sp)
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {Text("Email")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = {Text("Password")},
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {},
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) { Text("Login")}
    }
}

@Preview(showSystemUi = true, device = "spec:width=411dp,height=891dp,dpi=420,isRound=false,chinSize=0dp,orientation=portrait,cutout=none,navigation=gesture",
    showBackground = true
)
@Composable
fun ComposantPreview(){
    Composantt()
}