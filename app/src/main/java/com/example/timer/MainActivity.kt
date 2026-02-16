package com.example.timer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

//Jetpack Compose framework für kotlin
//Werkzeugkasten ComponentActivity, AppCompatActivity, Activity
//Moderne App (Jetpack Compose)	ComponentActivity
//Klassische App (XML Layouts)	AppCompatActivity
//Ganz spezielle Spiele / Vollbild	Activity (Sehr selten)

//MainActivity erbt von ComponentActivity (doppelpunkt bedeutet erbt von)
//fun = void oder function
//onCreate startknopf
//savedInstanceState wird verwendet, um vom hochformat ins querformat zu wechseln (app ansicht wird zerstört und neu aufgebaut beim drehen)
//bundle ist container z.b. wert 1: "name" = "fiona"
//bundle? bedeutet es könnte auch null sein
//a) falls null -> nichts gespeichert
//b) handy wird gedreht es wird im bundle gespeichert, app wird zerstört onCreate startet erneut und öffnet bundle für alte daten im neuen format
class MainActivity : ComponentActivity() {
    //nach "class" bedeutet doppelpunkt immer vererbung
    override fun onCreate(savedInstanceState: Bundle?) {//doppelpunkt bedeutet hier ist vom datentyp bundle, hier wird ein parameter "savedInstanceState" deklariert vom datentyp bundle
        super.onCreate(savedInstanceState)//app start, es wird geprüft, ob etwas gespeichert wurde
        setContent {//ist dasselbe wie setContent( { TimerScreen() } ) //methode setconent in design methode materialtheme übergibt design auf die methoden in materialtheme
            MaterialTheme {//vorgefertigte methode mit design wird übergeben an timerscreen
                Column {//ordnet alle elemente in der app von oben nach unten
                    TimerScreen()//programm selbst
                }
            }
        }
    }
}

@Composable
fun HauptApp() {
    // 1. Das Gedächtnis: Welcher Tab ist gerade offen?
    var aktuellerScreen by remember { mutableStateOf("Stoppuhr") }

    // 2. Das Baugerüst
    Scaffold(
        bottomBar = {
            // Die eigentliche Navigationsleiste
            NavigationBar(containerColor = Color.DarkGray) {

                // Button 1: Wecker
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Notifications, contentDescription = "Wecker") },
                    label = { Text("Wecker", color = Color.White) },
                    selected = aktuellerScreen == "Wecker",
                    onClick = { aktuellerScreen = "Wecker" }
                )

                // Button 2: Stoppuhr
                NavigationBarItem(
                    icon = { Icon(Icons.Default.PlayArrow, contentDescription = "Stoppuhr") },
                    label = { Text("Stoppuhr", color = Color.White) },
                    selected = aktuellerScreen == "Stoppuhr",
                    onClick = { aktuellerScreen = "Stoppuhr" }
                )
            }
        }
    ) { paddingValues ->
        // 3. Der Hauptinhalt (Das Zimmer)
        // Das Padding verhindert, dass Ihr Text hinter der Leiste verschwindet
        Column(modifier = Modifier.padding(paddingValues)) {

            // Hier schalten wir die Bildschirme um!
            if (aktuellerScreen == "Stoppuhr") {
                TimerScreen() // Hier rufen wir Ihren fertigen Timer-Code von vorhin auf!
            } else if (aktuellerScreen == "Wecker") {
                Text("Hier kommt später der Wecker hin!", color = Color.White)
            }

        }
    }
}

@Composable//annotation um timerscreen visuell darzustellen
fun TimerScreen() {
    var sekunden by remember { mutableStateOf(0) }//mutable(0) statt 0 damit es visuell ändert, remember ist der zwischenspeicher
    //bei der nächsten sekunde 1 wird { mutableStateOf(0) } nicht aufgerufen, sondern nur remember da dort 0 gespeichert wurde
    //mutable wird nur einmal beim start aufgerufen
    //remember dient nur als container
    var laeuft by remember { mutableStateOf(false) }

    //war laeuft true? und ist es jetzt noch true? dann wird launchedeffect übersprungen
    LaunchedEffect(key1 = laeuft) {//launchedeffect = läuft im hintergrund und code läuft weiter
        while (laeuft) {//key1 ist der sensor der schaut das launchedeffect nicht öfter aufgerufen wird und mehrmals im hintergrund läuft
            delay(1000)
            sekunden++
        }
    }

    // 3. Das Aussehen (UI)
    Column(//spalte, alles was hier drin steht, wird von oben nach unten angeordnet
        modifier = Modifier.fillMaxSize(), //fülle den ganzen Bildschirm
        verticalArrangement = Arrangement.Center, //alles mittig platzieren
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Die Zeitanzeige
        Text(
            text = "$sekunden s",//mit $ wird variable dargestellt und nicht das wort sekunden
            fontSize = 64.sp // Riesige Schrift
        )

        Spacer(modifier = Modifier.height(32.dp)) // Etwas Platz lassen
        // Die Buttons in einer Reihe nebeneinander
        Row {
            // Start / Stop Button
            Button(
                onClick = { laeuft = !laeuft },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (laeuft) Color.Red else Color.Green,
                    contentColor = Color.White
                )
            ) {
                Text(if (laeuft) "Stop" else "Start")
            }

            Spacer(modifier = Modifier.width(16.dp)) // Platz dazwischen

            // Reset Button
            Button(
                onClick = {
                    laeuft = false
                    sekunden = 0
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                )
            ) {
                Text("Reset")
            }
        }
    }
}