package com.example.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.template.ui.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        splashScreen.setOnExitAnimationListener { splash ->
            fullyDrawnReporter.addOnReportDrawnListener { splash.post { splash.remove() } }
        }
        enableEdgeToEdge()
        setContent { AppTheme { App() } }
    }
}
