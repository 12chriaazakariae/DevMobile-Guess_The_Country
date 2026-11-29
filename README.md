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

## 👥 Équipe

- **Zakariae**
- **Safouan**
- **Doha**
- **Reda**
