package com.example.murdermysterytimerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.murdermysterytimerapp.ui.navigation.NavGraph
import com.example.murdermysterytimerapp.ui.theme.MurderMysteryTimerAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val app = application as MurderMysteryApp
        setContent {
            MurderMysteryTimerAppTheme {
                val navController = rememberNavController()
                NavGraph(
                    navController = navController,
                    repository = app.repository
                )
            }
        }
    }
}