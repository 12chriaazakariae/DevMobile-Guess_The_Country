package com.example.guessthecountry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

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

    //etats de l'écran de démarrage
    val nomJoueur = remember { mutableStateOf("") }
    val messageErreur = remember { mutableStateOf("") }
    val difficulte = remember { mutableStateOf("Medium") }
    val partieDemarree = remember { mutableStateOf(false) }

    // etats du deroulement du quiz
    val indexQuestion = remember { mutableStateOf(0) }
    val score = remember { mutableStateOf(0) }
    val tempsRestant = remember { mutableStateOf(tempsPourDifficulte("Medium")) }
    val questionTerminee = remember { mutableStateOf(false) }

    // Etats pour gerer la fenetre de correction et le passage au resultat final
    //la boite de correction apres la reponse
    val afficherCorrection = remember { mutableStateOf(false) }
    //memoriser le titre correct/not quite
    val titreCorrection = remember { mutableStateOf("") }
    // stocker les ponts ganges (2 ou 0)
    val pointsGagnes = remember { mutableStateOf(0) }
    //passe à true quand le joueur clique sur See Results
    val afficherResultat = remember { mutableStateOf(false) }
    val compteurRelance = remember { mutableStateOf(0) }

    val couleurFond = if (darkMode.value) Color(0xFF121815) else Color(0xFFF5F6F2)
    val couleurCarte = if (darkMode.value) Color(0xFF1E2924) else Color(0xFFE5ECE8)
    val couleurTexte = if (darkMode.value) Color(0xFFECF3EE) else Color(0xFF1B2420)
    val couleurTexteSecondaire = if (darkMode.value) Color(0xFFA8B8AF) else Color(0xFF4A5952)
    val couleurBouton = if (darkMode.value) Color(0xFFA8DFC1) else Color(0xFF2D6A4F)
    val couleurTexteBouton = if (darkMode.value) Color(0xFF12231B) else Color.White
    val couleurAccent = if (darkMode.value) Color(0xFFA8DFC1) else Color(0xFF2D6A4F)

    // [7] Réinitialisation complète d'une partie
    fun redemarrerPartie() {
        indexQuestion.value = 0
        score.value = 0
        tempsRestant.value = tempsPourDifficulte(difficulte.value)
        questionTerminee.value = false
        afficherCorrection.value = false
        afficherResultat.value = false
        compteurRelance.value += 1
    }

    // [8] Étape 7 (Doha) : compte à rebours en temps réel
    // Le chrono redémarre quand une de ces 4 clés change.
    // darkMode n'est pas une clé : changer de thème ne coupe pas le chrono (Q04).
    LaunchedEffect(
        partieDemarree.value,
        indexQuestion.value,
        questionTerminee.value,
        compteurRelance.value
    ) {
        if (partieDemarree.value && !questionTerminee.value) {
            while (tempsRestant.value > 0) {
                delay(1000L)
                tempsRestant.value -= 1
            }
            // Temps écoulé : choix bloqués, 0 point, dialogue "Time's Up!" (Q05)
            questionTerminee.value = true
            pointsGagnes.value = 0
            titreCorrection.value = "⏱️ Time's Up!"
            afficherCorrection.value = true
        }
    }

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

        // ecran de demarrage
        if (!partieDemarree.value) {
            Text(
                text = "Choose a level and name the country from its flag. Each correct answer gives 2 points.",
                fontSize = 15.sp,
                color = couleurTexteSecondaire
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Champ du nom du joueur
            TextField(
                value = nomJoueur.value,
                onValueChange = {
                    nomJoueur.value = it
                    messageErreur.value = ""
                },
                label = { Text("Player Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Message d'erreur affiché en rouge si le nom est vide
            if (messageErreur.value.isNotEmpty()) {
                Text(
                    text = messageErreur.value,
                    color = Color.Red,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Difficulty",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = couleurTexte
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 3 Checkbox exclusives : une seule variable "difficulte" pour les 3 niveaux
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(couleurCarte, RoundedCornerShape(16.dp))
                    .padding(vertical = 8.dp)
            ) {
                OptionDifficulte(
                    texte = "Easy",
                    selectionne = difficulte.value == "Easy",
                    couleurTexte = couleurTexte,
                    couleurAccent = couleurAccent,
                    modifier = Modifier.weight(1f),
                    action = { difficulte.value = "Easy" }
                )
                OptionDifficulte(
                    texte = "Medium",
                    selectionne = difficulte.value == "Medium",
                    couleurTexte = couleurTexte,
                    couleurAccent = couleurAccent,
                    modifier = Modifier.weight(1f),
                    action = { difficulte.value = "Medium" }
                )
                OptionDifficulte(
                    texte = "Hard",
                    selectionne = difficulte.value == "Hard",
                    couleurTexte = couleurTexte,
                    couleurAccent = couleurAccent,
                    modifier = Modifier.weight(1f),
                    action = { difficulte.value = "Hard" }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Bouton Start Quiz avec validation du nom (trim pour refuser "   ")
            Button(
                onClick = {
                    if (nomJoueur.value.trim().isEmpty()) {
                        messageErreur.value = "Enter your name."
                    } else {
                        redemarrerPartie()
                        partieDemarree.value = true
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = couleurBouton,
                    contentColor = couleurTexteBouton
                )
            ) {
                Text(text = "Start Quiz", fontSize = 16.sp)
            }
        } else {
            // Ecran du quiz
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Question ${indexQuestion.value + 1} / ${drapeaux.size}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurTexte
                )
                Text(
                    text = "Score: ${score.value} / 10",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurAccent
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "⏱️ Time left: ${tempsRestant.value} s",
                fontSize = 15.sp,
                color = couleurTexteSecondaire
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Carte d'affichage du drapeau
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(couleurCarte, RoundedCornerShape(16.dp))
                    .padding(vertical = 24.dp, horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Which country is this?",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = couleurTexte
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = drapeaux[indexQuestion.value],
                    fontSize = 68.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))


            for (pays in choixPays[indexQuestion.value]) {
                BoutonReponse(
                    texte = pays,
                    actif = !questionTerminee.value,
                    couleurFond = couleurBouton,
                    couleurTexte = couleurTexteBouton,
                    action = {
                        if (!questionTerminee.value) {
                            questionTerminee.value = true
                            // compare le pays cliqué avec la bonne réponse à l'indice courant.
                            if (pays == bonnesReponses[indexQuestion.value]) {
                                score.value += 2
                                pointsGagnes.value = 2
                                titreCorrection.value = "✅ Correct!"
                            } else {
                                pointsGagnes.value = 0
                                titreCorrection.value = "❌ Not quite"
                            }
                            //ouvre la boîte de dialogue de correction
                            afficherCorrection.value = true
                        }
                    }
                )
                Spacer(modifier = Modifier.height(10.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                TextButton(onClick = { redemarrerPartie() }) {
                    Text(
                        text = "Restart Quiz",
                        fontSize = 15.sp,
                        color = couleurAccent
                    )
                }
            }

            // Boite de correction apres chaque reponse "Next Question"/"See Results"
            if (afficherCorrection.value) {
                val estDerniereQuestion = indexQuestion.value == drapeaux.size - 1
                AlertDialog(
                    onDismissRequest = {},
                    containerColor = couleurCarte,
                    titleContentColor = couleurTexte,
                    textContentColor = couleurTexteSecondaire,
                    title = {
                        Text(
                            text = titreCorrection.value,
                            fontWeight = FontWeight.Bold
                        )
                    },
                    text = {
                        Text(
                            text = "The answer is ${bonnesReponses[indexQuestion.value]} ${drapeaux[indexQuestion.value]}\nPoints earned: ${pointsGagnes.value}"
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                afficherCorrection.value = false
                                if (estDerniereQuestion) {
                                    afficherResultat.value = true
                                } else {
                                    indexQuestion.value += 1
                                    tempsRestant.value = tempsPourDifficulte(difficulte.value)
                                    questionTerminee.value = false
                                }
                            }
                        ) {
                            Text(
                                text = if (estDerniereQuestion) "See Results" else "Next Question",
                                color = couleurAccent
                            )
                        }
                    }
                )
            }

            // [12] Boîte de dialogue du résultat final
            if (afficherResultat.value) {
                AlertDialog(
                    onDismissRequest = {},
                    containerColor = couleurCarte,
                    titleContentColor = couleurTexte,
                    textContentColor = couleurTexteSecondaire,
                    title = {
                        Text(
                            text = "🏆 Quiz Results",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    text = {
                        Text(
                            text = "${nomJoueur.value.trim()}, you scored ${score.value}/10!"
                        )
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                afficherCorrection.value = false
                                afficherResultat.value = false
                                partieDemarree.value = false
                                nomJoueur.value = ""
                                messageErreur.value = ""
                                indexQuestion.value = 0
                                score.value = 0
                                questionTerminee.value = false
                            }
                        ) {
                            Text(text = "New Profile", color = couleurTexteSecondaire)
                        }
                    },
                    confirmButton = {
                        TextButton(
                            onClick = { redemarrerPartie() }
                        ) {
                            Text(text = "Play Again", color = couleurAccent)
                        }
                    }
                )
            }
        }
    }
}

// Composant pour une case de difficulte
@Composable
fun OptionDifficulte(
    texte: String,
    selectionne: Boolean,
    couleurTexte: Color,
    couleurAccent: Color,
    modifier: Modifier = Modifier,
    action: () -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Checkbox(
            checked = selectionne,
            onCheckedChange = { action() },
            colors = CheckboxDefaults.colors(
                checkedColor = couleurAccent,
                uncheckedColor = couleurTexte
            )
        )
        Text(text = texte, fontSize = 14.sp, color = couleurTexte)
    }
}

// Composant pour un bouton de pays
@Composable
fun BoutonReponse(
    texte: String,
    actif: Boolean,
    couleurFond: Color,
    couleurTexte: Color,
    action: () -> Unit
) {
    Button(
        onClick = action,
        enabled = actif,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = couleurFond,
            contentColor = couleurTexte
        )
    ) {
        Text(
            text = texte,
            fontSize = 16.sp,
            modifier = Modifier.padding(vertical = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ApercuApplication() {
    GuessTheCountryApp()
    val afficherCorrection = remember { mutableStateOf(false) }
    val titreCorrection = remember { mutableStateOf("") }
    val pointsGagnes = remember { mutableStateOf(0) }
    val afficherResultat = remember { mutableStateOf(false) }
}