package com.litnook.ui.pantallas

import android.R
import android.content.res.Configuration
import android.graphics.drawable.Icon
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.window.embedding.EmbeddingBounds
import com.litnook.domain.Mascota
import com.litnook.ui.theme.LitNookTheme
import com.litnook.ui.components.MascotaNookView

/**
 * Pantalla principal de Inicio.
 *
 * @param modoOscuro true si la app está en modo oscuro (para mostrar sol o luna).
 * @param alCambiarTema Acción que se ejecuta al pulsar el botón de tema.
 */
@Composable
fun InicioPantalla (
    modoOscuro: Boolean = false,
    alCambiarTema: () -> Unit = {},
    nombreUsuario: String = "" , //Recibe el nombre de la BD.
    nivelMascota :  Int = 3, //Datos reales cuando se conecte el ROOM
    estadoAnimoMascota: String = "feliz"
    ) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        //Cabecera y boton para alternar claro y oscuro
        item {
            Row(
                modifier = Modifier.fillParentMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "RESUMEN",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (nombreUsuario.isNotBlank()) "Hola, $nombreUsuario" else "Hola, Lector",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                //Boton cambio de tema claro/oscuro
                Surface(
                    onClick = alCambiarTema,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = 0.8.dp,
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    ),
                    shadowElevation = 2.dp,
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (modoOscuro) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = if (modoOscuro) "Cambiar a modo claro" else "Cambiar a modo oscuro",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
        item {
            MascotaNookView(
                mensajeBienvenida = "¡Hola! Qué alegría verte leer hoy con Nook",
                nivel = nivelMascota,
                estadoAnimo = estadoAnimoMascota
            )
        }
    }
}

@Preview(showBackground = true, name = "Inicio - Modo Claro")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Inicio - Modo Oscuro"
)
@Composable
private fun VistaPreviaInicio() {
    LitNookTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            InicioPantalla()
        }
    }
}