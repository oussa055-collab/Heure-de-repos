package com.heuresrepos.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.heuresrepos.app.DataStore
import com.heuresrepos.app.FileManager
import com.heuresrepos.app.Logic
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

@Composable
fun HomeScreen(nav: NavController) {
    val ctx = LocalContext.current
    val ds = DataStore(ctx)
    var config by remember { mutableStateOf(ds.getConfig()) }
    var totalHeures by remember { mutableStateOf(FileManager.totalHeures(ctx)) }
    var lignes by remember { mutableStateOf(FileManager.lire(ctx)) }
    var message by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        val today = LocalDate.now()
        val nextSaturday = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY))
        val newConfig = ds.getConfig().copy(prochainSamedi = nextSaturday.toString())
        ds.saveConfig(newConfig)
        config = newConfig
        totalHeures = FileManager.totalHeures(ctx)
        lignes = FileManager.lire(ctx)
    }

    Column(
        Modifier.fillMaxSize().padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Heures Repos", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Texte)
        Spacer(Modifier.height(16.dp))

        Text("Poste actuel", color = Texte2, fontSize = 14.sp)
        Text(config.posteActuel, fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Cyan)
        Spacer(Modifier.height(12.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Column {
                Text("Total heures", color = Texte2)
                Text("$totalHeures h", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Vert)
            }
            Column {
                Text("Équivalent jours", color = Texte2)
                Text("${totalHeures / config.heuresParJour} jours",
                    fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Vert)
            }
        }

        Spacer(Modifier.height(16.dp))

        Text("Cette semaine :", color = Cyan, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                val samedi = LocalDate.parse(config.prochainSamedi)
                val ligne = Logic.ligne2hHebdo(config.posteActuel, true, samedi)
                if (ligne != null) {
                    FileManager.ajouter(ctx, ligne)
                    message = "✅ Enregistré : $ligne"
                } else {
                    message = "ℹ Semaine Matin : à faire manuellement"
                }
                val nouveauPoste = Logic.posteSuivant(config.posteActuel)
                val nouveauSamedi = samedi.plusWeeks(1)
                val newConfig = config.copy(
                    posteActuel = nouveauPoste,
                    prochainSamedi = nouveauSamedi.toString()
                )
                ds.saveConfig(newConfig)
                config = newConfig
                totalHeures = FileManager.totalHeures(ctx)
                lignes = FileManager.lire(ctx)
            }, modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Vert)) {
                Text("Samedi travaillé", fontSize = 13.sp)
            }

            Button(onClick = {
                val samedi = LocalDate.parse(config.prochainSamedi)
                val ligne = Logic.ligne2hHebdo(config.posteActuel, false, samedi)
                if (ligne != null) {
                    FileManager.ajouter(ctx, ligne)
                    message = "✅ Enregistré : $ligne"
                } else {
                    message = "ℹ Semaine Matin : à faire manuellement"
                }
                val nouveauPoste = Logic.posteSuivant(config.posteActuel)
                val nouveauSamedi = samedi.plusWeeks(1)
                val newConfig = config.copy(
                    posteActuel = nouveauPoste,
                    prochainSamedi = nouveauSamedi.toString()
                )
                ds.saveConfig(newConfig)
                config = newConfig
                totalHeures = FileManager.totalHeures(ctx)
                lignes = FileManager.lire(ctx)
            }, modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = Orange)) {
                Text("Samedi repos", fontSize = 13.sp)
            }
        }

        if (message.isNotEmpty()) {
            Text(message, color = Vert, modifier = Modifier.padding(top = 8.dp), fontSize = 13.sp)
        }

        Spacer(Modifier.height(20.dp))

        Text("Dernières heures enregistrées", color = Cyan, fontSize = 16.sp,
            fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        if (lignes.isEmpty()) {
            Text("Aucune heure enregistrée pour l'instant", color = Texte2, fontSize = 13.sp)
        } else {
            lignes.takeLast(10).reversed().forEach { ligne ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
                    colors = CardDefaults.cardColors(containerColor = Surface)
                ) {
                    Text(ligne, Modifier.padding(10.dp), color = Texte, fontSize = 13.sp)
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(onClick = { nav.navigate("history") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Surface, contentColor = Texte)
        ) { Text("📋 Historique", fontSize = 15.sp) }

        Button(onClick = { nav.navigate("exception") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Orange, contentColor = Texte)
        ) { Text("⏱ Exceptionnel", fontSize = 15.sp) }

        Button(onClick = { nav.navigate("import") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Surface, contentColor = Texte)
        ) { Text("📥 Anciennes heures", fontSize = 15.sp) }

        Button(onClick = { nav.navigate("settings") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Surface, contentColor = Texte)
        ) { Text("⚙ Paramètres", fontSize = 15.sp) }

        Button(onClick = { nav.navigate("matin") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Surface, contentColor = Texte)
        ) { Text("✍ Saisie manuelle Matin", fontSize = 15.sp) }

        Spacer(Modifier.height(16.dp))
        Text("Prochain samedi : ${config.prochainSamedi}", color = Texte2, fontSize = 13.sp)
    }
}
