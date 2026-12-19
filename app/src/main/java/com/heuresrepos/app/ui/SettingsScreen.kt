package com.heuresrepos.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.heuresrepos.app.DataStore

@Composable
fun SettingsScreen(nav: NavController) {
    val ctx = LocalContext.current
    val ds = DataStore(ctx)
    var config by remember { mutableStateOf(ds.getConfig()) }
    var message by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Paramètres", fontSize = 22.sp, color = Cyan)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(config.posteActuel,
            { config = config.copy(posteActuel = it) },
            label = { Text("Poste actuel (Matin/Nuit/ApresMidi)") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(config.heureNotifVendredi,
            { config = config.copy(heureNotifVendredi = it) },
            label = { Text("Heure notif vendredi (HH:mm)") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(config.heureRappelSamedi,
            { config = config.copy(heureRappelSamedi = it) },
            label = { Text("Heure rappel samedi") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(config.heuresParJour.toString(),
            { config = config.copy(heuresParJour = it.toIntOrNull() ?: 8) },
            label = { Text("Heures par jour de repos") },
            modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            ds.saveConfig(config)
            message = "✅ Sauvegardé"
        }, modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Vert)) {
            Text("💾 Sauvegarder")
        }
        if (message.isNotEmpty()) Text(message, color = Vert, modifier = Modifier.padding(top = 8.dp))

        Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = { nav.popBackStack() },
            modifier = Modifier.fillMaxWidth()) { Text("← Retour") }
    }
}
