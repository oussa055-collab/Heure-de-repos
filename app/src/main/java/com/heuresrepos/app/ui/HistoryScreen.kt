package com.heuresrepos.app.ui

import android.content.Intent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.heuresrepos.app.FileManager

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HistoryScreen(nav: NavController) {
    val ctx = LocalContext.current
    var lignes by remember { mutableStateOf(listOf<String>()) }
    var selection by remember { mutableStateOf(setOf<Int>()) }
    var modeSelection by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        lignes = FileManager.lire(ctx)
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Historique (${lignes.size})", fontSize = 22.sp, color = Cyan)
            TextButton(onClick = {
                val texte = lignes.joinToString("\n")
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, texte)
                }
                ctx.startActivity(Intent.createChooser(intent, "Partager les heures"))
            }) { Text("📤 Partager", color = Vert) }
        }
        Spacer(Modifier.height(8.dp))

        if (lignes.isEmpty()) {
            Text("Aucune heure enregistrée", color = Texte2)
        }

        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            lignes.forEachIndexed { index, ligne ->
                val selected = index in selection
                Row(
                    Modifier.fillMaxWidth()
                        .combinedClickable(
                            onClick = {
                                if (modeSelection) {
                                    selection = if (selected) selection - index else selection + index
                                }
                            },
                            onLongClick = {
                                modeSelection = true
                                selection = setOf(index)
                            }
                        )
                        .padding(8.dp)
                ) {
                    if (modeSelection) {
                        Checkbox(checked = selected, onCheckedChange = {
                            selection = if (selected) selection - index else selection + index
                        })
                    }
                    Text(ligne, Modifier.weight(1f), color = Texte, fontSize = 14.sp)
                }
            }
        }

        if (modeSelection) {
            Button(onClick = {
                FileManager.supprimer(ctx, selection)
                lignes = FileManager.lire(ctx)
                selection = emptySet()
                modeSelection = false
            }, modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Rouge)) {
                Text("🗑 Supprimer (${selection.size})")
            }
        }

        OutlinedButton(onClick = { nav.popBackStack() },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
            Text("← Retour")
        }
    }
}
