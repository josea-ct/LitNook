package com.litnook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.litnook.ui.navigation.NavegacionApp
import com.litnook.ui.theme.LitNookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LitNookTheme {
                NavegacionApp()
            }
        }
    }
}