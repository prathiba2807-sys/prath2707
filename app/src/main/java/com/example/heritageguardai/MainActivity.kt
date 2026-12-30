package com.example.heritageguardai

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.heritageguardai.navigation.HeritageGuardApp
import com.example.heritageguardai.ui.theme.HeritageGuardAITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        setContent {
            var darkTheme by remember { mutableStateOf(false) }
            HeritageGuardAITheme(darkTheme = darkTheme) {
                HeritageGuardApp(
                    darkTheme = darkTheme,
                    onToggleDarkTheme = { darkTheme = it }
                )
            }
        }
    }
}
