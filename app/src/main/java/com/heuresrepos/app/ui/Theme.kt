package com.heuresrepos.app.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Fond = Color(0xFF1A1F2E)
val Surface = Color(0xFF252B3D)
val Cyan = Color(0xFF00D9FF)
val Vert = Color(0xFF4ADE80)
val Orange = Color(0xFFFB923C)
val Texte = Color(0xFFF1F5F9)
val Texte2 = Color(0xFF94A3B8)
val Rouge = Color(0xFFF87171)

@Composable
fun HeuresReposTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Fond,
            surface = Surface,
            primary = Cyan,
            secondary = Vert,
            tertiary = Orange,
            onBackground = Texte,
            onSurface = Texte
        ),
        content = content
    )
}
