package com.example.guessthecountry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Les 3 listes de données | Les drapeaux , les choix des payes , et les bonnes reponses
val drapeaux = listOf("🇲🇦", "🇯🇵", "🇧🇷", "🇨🇦", "🇨🇭")

val choixPays = listOf(
    listOf("Portugal", "Morocco", "Tunisia"),
    listOf("Japan", "South Korea", "Bangladesh"),
    listOf("Argentina", "Mexico", "Brazil"),
    listOf("Peru", "Canada", "Austria"),
    listOf("Denmark", "Sweden", "Switzerland")
)

val bonnesReponses = listOf("Morocco", "Japan", "Brazil", "Canada", "Switzerland")
// difinit un nombre de minutes pour chaque difficulte choisit par l'utilisateur
//easy -> 15sec | Meduim 10 sec | Hard -> 5sec
fun tempsPourDifficulte(difficulte: String): Int {
    return when (difficulte) {
        "Easy" -> 15
        "Medium" -> 10
        else -> 5
    }
}
// point d'entree de l'APP
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GuessTheCountryApp()
        }
    }
}


@Composable
fun GuessTheCountryApp() {
    val darkMode = remember { mutableStateOf(false) }

    val couleurFond = if (darkMode.value) Color(0xFF121815) else Color(0xFFF5F6F2)
    val couleurCarte = if (darkMode.value) Color(0xFF1E2924) else Color(0xFFE5ECE8)
    val couleurTexte = if (darkMode.value) Color(0xFFECF3EE) else Color(0xFF1B2420)
    val couleurTexteSecondaire = if (darkMode.value) Color(0xFFA8B8AF) else Color(0xFF4A5952)
    val couleurBouton = if (darkMode.value) Color(0xFFA8DFC1) else Color(0xFF2D6A4F)
    val couleurTexteBouton = if (darkMode.value) Color(0xFF12231B) else Color.White
    val couleurAccent = if (darkMode.value) Color(0xFFA8DFC1) else Color(0xFF2D6A4F)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(couleurFond)
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text(
            text = "🌍 Guess the Country",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = couleurTexte
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "🌙 Dark Mode", fontSize = 15.sp, color = couleurTexteSecondaire)
            Switch(
                checked = darkMode.value,
                onCheckedChange = { darkMode.value = it },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFF2D6A4F)
                )
            )
        }
        // [Emplacement pour l'Étape 3 de Doha]
    }
}

@Preview(showBackground = true)
@Composable
fun ApercuApplication() {
    GuessTheCountryApp()
}
