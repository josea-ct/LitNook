package com.litnook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.litnook.ui.navigation.NavegacionApp
import com.litnook.ui.theme.LitNookTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val temaSistema = isSystemInDarkTheme() //Detecta de que tema está el movil al inciar
            var modoOscuro by rememberSaveable { mutableStateOf(temaSistema) }

            LitNookTheme (darkTheme = modoOscuro){
                NavegacionApp(
                    modoOscuro = modoOscuro,
                    alCambiarTema = { modoOscuro = !modoOscuro}
                )
            }
        }
    }
}