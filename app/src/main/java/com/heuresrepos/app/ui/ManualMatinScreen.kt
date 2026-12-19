package com.heuresrepos.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.heuresrepos.app.FileManager

@Composable
fun ManualMatinScreen(nav: NavController) {
    val ctx = LocalContext.current
    var date by remember { mutableStateOf("") }
    var debut by remember { mutableStateOf("") }
    var fin by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Saisie manuelle Matin", fontSize = 22.sp, color = Cyan)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(date, { date = it },
            label = { Text("Date (jj/mm/aa)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(debut, { debut = it },
            label = { Text("Heure début (ex 04h00)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(fin, { fin = it },
            label = { Text("Heure fin (ex 06h00)") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            if (date.isNotBlank() && debut.isNotBlank() && fin.isNotBlank()) {
                val ligne = "samedi $date de $debut a $fin"
                FileManager.ajouter(ctx, ligne)
                message = "✅ Ajouté : $ligne"
                date = ""; debut = ""; fin = ""
            } else {
                message = "❌ Remplis tous les champs"
            }
        }, modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Vert)) {
            Text("➕ Ajouter")
        }
        if (message.isNotEmpty()) Text(message, color = Vert, modifier = Modifier.padding(top = 8.dp))

        Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = { nav.popBackStack() },
            modifier = Modifier.fillMaxWidth()) { Text("← Retour") }
    }
}
