package com.example.guessthecountry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text(
            text = "🌍 Guess the Country",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ApercuApplication() {
    GuessTheCountryApp()
}
