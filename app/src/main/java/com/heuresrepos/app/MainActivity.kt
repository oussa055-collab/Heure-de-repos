package com.heuresrepos.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.heuresrepos.app.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        NotificationWorker.planifier(this)
        setContent {
            HeuresReposTheme {
                val nav = rememberNavController()
                NavHost(nav, startDestination = "home") {
                    composable("home") { HomeScreen(nav) }
                    composable("exception") { ExceptionScreen(nav) }
                    composable("history") { HistoryScreen(nav) }
                    composable("import") { ImportScreen(nav) }
                    composable("settings") { SettingsScreen(nav) }
                    composable("matin") { ManualMatinScreen(nav) }
                }
            }
        }
    }
}
