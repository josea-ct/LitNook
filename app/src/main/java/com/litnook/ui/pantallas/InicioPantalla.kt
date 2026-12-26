package com.litnook.ui.pantallas

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.litnook.ui.theme.LitNookTheme
import com.litnook.ui.components.MascotaNookView
import com.litnook.ui.components.TarjetaLibro

/**
 * Pantalla principal de Inicio de LitNook ("Refugio personal").
 *
 * Reúne en una lista desplazable ([LazyColumn]) el saludo inicial con el selector de tema,
 * la mascota virtual [MascotaNookView], la tarjeta de racha semanal de lectura y la sección
 * de lectura actual junto al botón de registro rápido de páginas.
 *
 * @param modoOscuro `true` si la aplicación está en modo oscuro (determina si se muestra sol o luna).
 * @param alCambiarTema Acción que se ejecuta al pulsar el botón superior de cambio de tema.
 * @param nombreUsuario Nombre del lector obtenido de la base de datos (si está vacío, muestra `"Hola, Lector"`).
 * @param nivelMascota Nivel actual de la mascota virtual Nook (datos de prueba hasta conectar Room).
 * @param estadoAnimoMascota Estado de ánimo actual de Nook (ej. `"feliz"`).
 * @param diasRachaCompletados Número de días leídos en la semana actual (entre 0 y 7).
 * @param libroActual Libro en curso que se muestra en la sección *"Leyendo ahora"* (mock temporal).
 * @param alRegistrarPaginas Acción que se ejecuta al pulsar el botón *"+ Registrar 15 páginas leídas"*.
 */
@Composable
fun InicioPantalla(
    modoOscuro: Boolean = false,
    alCambiarTema: () -> Unit = {},
    nombreUsuario: String = "", //Recibe el nombre de la BD.
    nivelMascota: Int = 3, //Datos reales cuando se conecte el ROOM
    estadoAnimoMascota: String = "feliz",
    diasRachaCompletados: Int = 6,
    libroActual: LibroPrueba = DatosPrueba.listaLibros.first(), //Datos de prueba
    alRegistrarPaginas: () -> Unit = {} ,        //boton
    alAbrirLibro: (LibroPrueba) -> Unit = {}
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
        // Tarjeta de la mascota virtual Nook
        item {
            MascotaNookView(
                mensajeBienvenida = "¡Hola! Qué alegría verte leer hoy con Nook",
                nivel = nivelMascota,
                estadoAnimo = estadoAnimoMascota
            )
        }
        //Tarjeta de racha semanal
        item {
            val diasSemana = listOf("L", "M", "X", "J", "V", "S", "D")
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    //Encabezado de la tarjeta con el resumen y el progreso
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Racha semanal",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Has leído $diasRachaCompletados de 7 días",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = "$diasRachaCompletados/7 días",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    //Fila de los 7 días
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        diasSemana.forEachIndexed { indice, dia ->
                            val completado = indice < diasRachaCompletados
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (completado) {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                MaterialTheme.colorScheme.surfaceVariant
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (completado) {
                                        Icon(
                                            imageVector = Icons.Rounded.Check,
                                            contentDescription = "Día Completado",
                                            tint = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = dia,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (completado) {
                                        MaterialTheme.colorScheme.onSurface
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    }
                                )

                            }
                        }
                    }
                }
            }
        }
        //Seccion de "Leyendo ahora" con acceso rápido para registrar páginas
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Leyendo ahora",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(10.dp))

            //Tarjeta reutilizable del libro en curso
            TarjetaLibro(
                titulo = libroActual.titulo,
                autor = libroActual.autor,
                portadaUrl = libroActual.portadaUrl,
                paginasLeidas = libroActual.paginasLeidas,
                paginasTotales = libroActual.paginasTotales,
                etiquetaEstado = "Leyendo",
                alPulsar = { alAbrirLibro(libroActual) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Botón principal de acción rápida para sumar páginas leídas
            Button(
                onClick = alRegistrarPaginas,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = "Registrar 15 páginas leídas",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }

    }
}


/**
 * Vistas previas en modo claro y oscuro
 */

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