package com.heuresrepos.app.ui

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
    var lignes by remember { mutableStateOf(FileManager.lire(ctx)) }
    var selection by remember { mutableStateOf(setOf<Int>()) }
    var modeSelection by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Historique", fontSize = 22.sp, color = Cyan)
        Spacer(Modifier.height(12.dp))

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
