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
fun ImportScreen(nav: NavController) {
    val ctx = LocalContext.current
    var texte by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Anciennes heures", fontSize = 22.sp, color = Cyan)
        Text("Collez vos lignes (une par ligne)", color = Texte2, fontSize = 14.sp)
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            texte,
            { texte = it; message = "" },
            modifier = Modifier.fillMaxWidth().height(200.dp),
            placeholder = { Text("samedi 06/06/26 de 04h00 a 06h00\n...") }
        )

        val lignes = texte.lines().map { it.trim() }.filter { it.isNotBlank() }
        Text("${lignes.size} ligne(s) détectée(s)",
            color = Texte2, modifier = Modifier.padding(top = 8.dp))

        Button(onClick = {
            if (lignes.isNotEmpty()) {
                lignes.forEach { FileManager.ajouter(ctx, it) }
                message = "✅ ${lignes.size} ligne(s) importée(s)"
                texte = ""
            } else {
                message = "❌ Aucune ligne à importer"
            }
        }, modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Vert)) {
            Text("📥 Importer")
        }

        if (message.isNotEmpty()) Text(message, color = Vert, modifier = Modifier.padding(top = 8.dp))

        Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = { nav.popBackStack() },
            modifier = Modifier.fillMaxWidth()) { Text("← Retour") }
    }
}
