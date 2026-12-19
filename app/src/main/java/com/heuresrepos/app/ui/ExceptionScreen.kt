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
import com.heuresrepos.app.FileManager
import com.heuresrepos.app.Periode
import java.util.UUID

@Composable
fun ExceptionScreen(nav: NavController) {
    val ctx = LocalContext.current
    val ds = DataStore(ctx)
    var periodes by remember { mutableStateOf(ds.getPeriodes()) }
    var debut by remember { mutableStateOf("2026-06-01") }
    var fin by remember { mutableStateOf("2026-06-30") }
    var poste by remember { mutableStateOf("Nuit") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Heures exceptionnelles", fontSize = 22.sp, color = Orange)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(debut, { debut = it }, label = { Text("Début (AAAA-MM-JJ)") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(fin, { fin = it }, label = { Text("Fin") },
            modifier = Modifier.fillMaxWidth())
        OutlinedTextField(poste, { poste = it }, label = { Text("Poste") },
            modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            val p = Periode(UUID.randomUUID().toString(), debut, fin, poste)
            val newList = (periodes + p).toMutableList()
            ds.savePeriodes(newList)
            periodes = newList
        }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Orange)) {
            Text("➕ Nouvelle période")
        }

        Spacer(Modifier.height(16.dp))
        Text("Périodes actives :", color = Texte2)
        periodes.forEach { p ->
            Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Text("${p.debut} → ${p.fin} (${p.poste})", Modifier.weight(1f), color = Texte)
                TextButton(onClick = {
                    val newList = (periodes - p).toMutableList()
                    ds.savePeriodes(newList)
                    periodes = newList
                }) { Text("🗑", color = Rouge) }
            }
        }

        Spacer(Modifier.height(16.dp))
        val total = FileManager.totalHeures(ctx)
        Text("Total : $total h / ${total / ds.getConfig().heuresParJour} jours",
            fontSize = 20.sp, color = Vert)

        Spacer(Modifier.weight(1f))
        OutlinedButton(onClick = { nav.popBackStack() }) { Text("← Retour") }
    }
}
