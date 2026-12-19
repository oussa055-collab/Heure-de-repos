package com.heuresrepos.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.heuresrepos.app.DataStore
import com.heuresrepos.app.FileManager

@Composable
fun HomeScreen(nav: NavController) {
    val ctx = LocalContext.current
    val ds = DataStore(ctx)
    var config by remember { mutableStateOf(ds.getConfig()) }
    var totalHeures by remember { mutableStateOf(FileManager.totalHeures(ctx)) }
    var lignes by remember { mutableStateOf(FileManager.lire(ctx)) }

    LaunchedEffect(Unit) {
        config = ds.getConfig()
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

        Spacer(Modifier.height(20.dp))

        // 📋 Aperçu des heures enregistrées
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

        BoutonMenu("📋 Historique") { nav.navigate("history") }
        BoutonMenu("⏱ Exceptionnel", Orange) { nav.navigate("exception") }
        BoutonMenu("📥 Anciennes heures") { nav.navigate("import") }
        BoutonMenu("⚙ Paramètres") { nav.navigate("settings") }
        BoutonMenu("✍ Saisie manuelle Matin") { nav.navigate("matin") }

        Spacer(Modifier.height(16.dp))
        Text("Prochain samedi : ${config.prochainSamedi}", color = Texte2, fontSize = 13.sp)
    }
}

@Composable
fun BoutonMenu(texte: String, couleur: Color = Surface, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp).height(52.dp),
        colors = ButtonDefaults.buttonColors(containerColor = couleur, contentColor = Texte)
    ) { Text(texte, fontSize = 15.sp) }
}
