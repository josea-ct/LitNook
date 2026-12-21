package com.litnook.ui.components

import android.R
import android.content.res.Configuration
import android.graphics.drawable.Icon
import android.widget.Space
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.litnook.ui.theme.LitNookTheme

/**
 * Tarjeta reutilizable para representar un libro en Inicio, Biblioteca y Buscador.
 *
 * @param titulo Título del libro.
 * @param autor Autor o autores del libro.
 * @param portadaUrl URL de la imagen de portada (puede ser nula o vacía).
 * @param paginasLeidas Páginas leídas hasta el momento (por defecto 0).
 * @param paginasTotales Total de páginas del libro (si es > 0, muestra la barra de progreso).
 * @param etiquetaEstado Texto opcional con el estado (ej. "Leyendo", "Leído").
 * @param alPulsar Acción que se ejecuta al tocar la tarjeta (ej. abrir ficha de detalle).
 */

@Composable
fun TarjetaLibro(
    titulo: String,
    autor: String,
    portadaUrl: String? = null,
    paginasLeidas: Int = 0,
    paginasTotales: Int = 0,
    etiquetaEstado: String? = null,
    alPulsar: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { alPulsar() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            //Miniatura de la portada o marcador alternativo si no hay imagen de libro
            Box(
                modifier = Modifier
                    .width(64.dp)
                    .height(92.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (!portadaUrl.isNullOrBlank()) {
                    AsyncImage(
                        model = portadaUrl,
                        contentDescription = "Portada de $titulo",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    //Respaldo visual si Google Books no devuelve portada
                    Icon(
                        imageVector = Icons.Outlined.Book,
                        contentDescription = "Sin portada disponible",
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(14.dp))

            //Información textual y barra de progreso
            Column(
                modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                //Etiqueta superior "LEYENDO"
                if (!etiquetaEstado.isNullOrBlank()) {
                    Text(
                        text = etiquetaEstado.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (etiquetaEstado.equals("Leyendo", ignoreCase = true)) {
                            MaterialTheme.colorScheme.tertiary
                        } else {
                            MaterialTheme.colorScheme.secondary
                        },
                        fontWeight = FontWeight.SemiBold
                    )
                }
                //Titulo del libro (máximo 2 líneas con puntos suspensivos si es muy largo)
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                //Autor del libro
                Text(
                    text = autor,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis

                )
                //Barra de progreso
                if (paginasTotales > 0) {
                    Spacer(modifier = Modifier.height(4.dp))

                    // Calculamos el porcentaje entre 0.0f y 1.0f evitando divisiones erróneas
                    val progreso =
                        (paginasLeidas.toFloat() / paginasTotales.toFloat()).coerceIn(0f, 1f)
                    val porcentaje = (progreso * 100).toInt()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Pág. $paginasLeidas de $paginasTotales",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "$porcentaje%",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }

                    LinearProgressIndicator(
                        progress = { progreso},
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.tertiary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        strokeCap = StrokeCap.Round
                    )
                }
            }
        }
    }
}


//Preview de la tarjeta libro con datos de prueba
@Preview(showBackground = true, name = "Tarjeta Libro - Claro")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Tarjeta Libro - Oscuro"
)
@Composable
private fun VistaPreviaTarjetaLibro() {
    LitNookTheme {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            TarjetaLibro(
                titulo = "El infinito en un junco",
                autor = "Irene Vallejo",
                paginasLeidas = 142,
                paginasTotales = 452,
                etiquetaEstado = "Leyendo ahora"
            )
        }
    }
}