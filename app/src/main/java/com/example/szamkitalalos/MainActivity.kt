package com.example.szamkitalalos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.szamkitalalos.ui.theme.SzamkitalalosTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SzamkitalalosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    (

                        Szamok( modifier = Modifier.padding(innerPadding))
                    )
                }
            }
        }
    }
}
@Composable
fun Szamok(modifier: Modifier){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        var tippSzoveg by remember { mutableStateOf(TextFieldValue("")) }
        var visszajelzes by remember { mutableStateOf("") }
        var elet by remember { mutableIntStateOf(5) }
        var jatekVege by remember { mutableStateOf(false) }
        var gondoltSzam by remember { mutableIntStateOf(Random.nextInt(1, 101)) }

        Text("Számkitaláló játék")
        Text("Életek: $elet")

        TextField(
            value = tippSzoveg,
            onValueChange = { tippSzoveg = it },

            label = { Text("Írd be a tipped (1-100)") },
            enabled = !jatekVege
        )


        Button(
            onClick = {
                var tipp = tippSzoveg.text.toIntOrNull()
                if (tipp == null || tipp !in 1..100) {
                    visszajelzes = "Kérlek, 1 és 100 közötti számot írj be!"
                }
                else if (tipp == gondoltSzam) {
                    visszajelzes = "Eltaláltad, nyertél!"
                    jatekVege = true
                }
                else {
                    elet--
                    if (elet <= 0) {
                        visszajelzes = "Vesztettél! A szám: $gondoltSzam"
                        jatekVege = true
                    } else {
                        visszajelzes = if (tipp < gondoltSzam) {
                            "Nagyobb számra gondoltam!"
                        } else {
                            "Kisebb számra gondoltam!"
                        }
                    }
                }
            },
            enabled = !jatekVege
        ) {
            Text("Tipp")
        }

        Text(visszajelzes)

        Button(onClick = {
            gondoltSzam = Random.nextInt(1, 101)
            elet = 5
            jatekVege = false
            visszajelzes = ""
            tippSzoveg = TextFieldValue("")
        }) {
            Text("Újrakezdés")
        }
    }
}





