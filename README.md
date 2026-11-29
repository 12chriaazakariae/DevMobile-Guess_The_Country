# 🌍 Guess the Country

Application mobile Android de quiz de reconnaissance des drapeaux développée en **Kotlin** et **Jetpack Compose** dans une seule `MainActivity`.

## 📋 Présentation du projet

Le joueur saisit son nom, choisit un niveau de difficulté (`Easy`, `Medium` ou `Hard`) qui détermine le temps imparti par question, puis identifie **5 pays** à partir de leurs drapeaux (emojis Unicode uniquement).  
Chaque bonne réponse rapporte **2 points**, pour un score final sur **10 points**.

## ✨ Fonctionnalités prévues

- **Écran de démarrage :** saisie du `Player Name` avec validation, choix exclusif de la difficulté (`Easy` : 15 s, `Medium` : 10 s, `Hard` : 5 s) et bouton `Start Quiz`.
- **Mode Sombre (`🌙 Dark Mode`) :** interrupteur `Switch` actif avant et pendant la partie sans interrompre le quiz.
- **Déroulement du quiz :** affichage d'une question à la fois (numéro, score, compte à rebours, drapeau Unicode et 3 choix de pays).
- **Correction & Résultat final :** boîtes de dialogue `AlertDialog` (`Correct!`, `Not quite`, `Time's Up!`, puis `Quiz Results` avec `Play Again` et `New Profile`) et bouton `Restart Quiz`.

## 🛠️ Technologies utilisées

- **Langage :** Kotlin
- **Interface utilisateur :** Jetpack Compose (Material 3)
- **IDE :** Android Studio
- **Minimum SDK :** API 26 (Android 8.0)

## 📁 Structure principale

```text
.
├── app/src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/example/guessthecountry/
│   │   └── MainActivity.kt        # Code principal de l'application
│   └── res/values/strings.xml
├── build.gradle.kts
└── settings.gradle.kts
```

## 🚀 Lancer le projet dans Android Studio

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/12chriaazakariae/DevMobile-Guess_The_Country.git
   ```
2. Ouvrir le dossier dans **Android Studio** (**File → Open...**).
3. Attendre la fin de **Gradle Sync**.
4. Choisir un émulateur Android (**API 26+**) et cliquer sur **Run ▶**.

## 👥 Équipe & Répartition des rôles

| Membre | Tour 1 (Fondations & Interfaces) | Tour 2 (Logique, Temps & Validation) |
| :--- | :--- | :--- |
| **Zakariae** | Initialisation projet Android/Git, listes des 5 drapeaux, barème temps (`tempsPourDifficulte`) | Vérification des réponses, calcul du score (`+2` / `0`), blocage des choix et `AlertDialog` de correction (`Next Question` / `See Results`) |
| **Safouane** | En-tête permanent (`🌍 Guess the Country`), `Switch 🌙 Dark Mode`, palette de 7 couleurs dynamiques | Fonction locale `redemarrerPartie()`, bouton `Restart Quiz`, `AlertDialog` final `🏆 Quiz Results` (`Play Again` / `New Profile`) |
| **Doha** | Écran de démarrage (`TextField` Player Name, validation `trim().isEmpty()`, `OptionDifficulte`, 3 `Checkbox` exclusives) | Compte à rebours temps réel (`LaunchedEffect`, `delay(1000L)`), arrêt à la réponse et gestion `⏱️ Time's Up!` |
| **Mohamed Reda** | Écran du quiz (`Question / Score`, carte drapeau Unicode, composant `BoutonReponse`, boucle `for` des 3 choix) | Validation des 12 tests officiels (`Q01–S06`), relecture `@Preview` et mise à jour de `README.md` |

## ✅ Cahier de tests officiels (`Q01–Q06` & `S01–S06`)

| ID | Scénario testé | Résultat attendu | Statut |
| :---: | :--- | :--- | :---: |
| **Q01** | Saisie d'un nom vide ou uniquement d'espaces (`"   "`) puis clic sur `Start Quiz` | Affiche `"Enter your name."` en rouge et bloque le démarrage | OK |
| **Q02** | Saisie d'un nom valide et démarrage du quiz | Affiche l'écran du quiz (`Question 1 / 5`, `Score: 0 / 10`, carte drapeau, 3 choix) | OK |
| **Q03** | Sélection des difficultés (`Easy`, `Medium`, `Hard`) | Une seule `Checkbox` reste cochée à la fois | OK |
| **Q04** | Activation/désactivation du `Switch 🌙 Dark Mode` avant ou pendant le quiz | Les 7 couleurs s'adaptent immédiatement sans réinitialiser la progression ni couper le chrono | OK |
| **Q05** | Laisser le compte à rebours atteindre `0 s` sans répondre | Bloque les choix et ouvre `⏱️ Time's Up!` avec `0` point gagné | OK |
| **Q06** | Cliquer sur un choix (bonne ou mauvaise réponse) | Arrête le chrono, bloque les boutons et ouvre `✅ Correct!` (`+2` pts) ou `❌ Not quite` (`0` pt) | OK |
| **S01** | Enchaînement des questions 1 à 4 via `Next Question` | Incrémente l'index de question, réinitialise le chrono et débloque les choix | OK |
| **S02** | Clic sur `Restart Quiz` pendant la question 1 | Réinitialise le score à `0`, remet la question à `1 / 5` et relance un chrono complet | OK |
| **S03** | Réponse à la 5e question | Le bouton de la boîte de correction affiche `See Results` puis ouvre `🏆 Quiz Results` | OK |
| **S04** | Affichage du dialogue final `🏆 Quiz Results` | Affiche le nom du joueur nettoyé (`.trim()`) et le score final sur 10 | OK |
| **S05** | Clic sur `Play Again` dans `🏆 Quiz Results` | Relance une nouvelle partie à la question 1 avec le même joueur et score `0 / 10` | OK |
| **S06** | Clic sur `New Profile` dans `🏆 Quiz Results` | Retourne à l'écran de démarrage et vide le champ `Player Name` | OK |
