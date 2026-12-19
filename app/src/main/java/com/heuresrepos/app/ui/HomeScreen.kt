package com.heuresrepos.app.ui

import androidx.compose.foundation.layout.*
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

    LaunchedEffect(Unit) {
        config = ds.getConfig()
        totalHeures = FileManager.totalHeures(ctx)
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Heures Repos", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Texte)
        Spacer(Modifier.height(24.dp))

        Text("Poste actuel", color = Texte2, fontSize = 14.sp)
        Text(config.posteActuel, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Cyan)
        Spacer(Modifier.height(16.dp))

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Column {
                Text("Total heures", color = Texte2)
                Text("$totalHeures h", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Vert)
            }
            Column {
                Text("Équivalent jours", color = Texte2)
                Text("${totalHeures / config.heuresParJour} jours",
                    fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Vert)
            }
        }

        Spacer(Modifier.height(32.dp))

        BoutonMenu("📋 Historique") { nav.navigate("history") }
        BoutonMenu("⏱ Exceptionnel", Orange) { nav.navigate("exception") }
        BoutonMenu("📥 Anciennes heures") { nav.navigate("import") }
        BoutonMenu("⚙ Paramètres") { nav.navigate("settings") }
        BoutonMenu("✍ Saisie manuelle Matin") { nav.navigate("matin") }

        Spacer(Modifier.height(24.dp))
        Text("Prochain samedi : ${config.prochainSamedi}", color = Texte2, fontSize = 14.sp)
    }
}

@Composable
fun BoutonMenu(texte: String, couleur: Color = Surface, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(56.dp),
        colors = ButtonDefaults.buttonColors(containerColor = couleur, contentColor = Texte)
    ) { Text(texte, fontSize = 16.sp) }
}
