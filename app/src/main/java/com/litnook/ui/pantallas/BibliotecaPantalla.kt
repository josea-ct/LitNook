package com.litnook.ui.pantallas

import android.R
import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.litnook.ui.components.TarjetaLibro
import com.litnook.ui.theme.LitNookTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource


/**
 * Pantalla principal de la biblioteca personal del usuario en LitNook.
 *
 * Muestra la colección de libros con un buscador por título o autor, filtros por
 * estado de lectura, un bloque agrupado de estanterías personalizadas y el listado
 * de libros filtrados mediante [TarjetaLibro].
 *
 * @param libros Lista de libros a mostrar en la colección. Por defecto utiliza
 * [DatosPrueba.listaLibros] hasta conectar con la persistencia local en Room.
 * @param estanterias Lista de estanterías personalizadas del usuario. Por defecto
 * utiliza [DatosPrueba.listaEstanterias].
 */
@Composable
fun BibliotecaPantalla(
    libros : List<LibroPrueba> = DatosPrueba.listaLibros,
    estanterias : List<EstanteriaPrueba> = DatosPrueba.listaEstanterias
) {
    //Buscador y filtro seleccionado
    var textoBusqueda by remember { mutableStateOf("") }
    var estadoSeleccionado by remember { mutableStateOf("Todos") }
    val filtrosEstado = listOf("Todos", "Leyendo", "Por leer", "Leídos", "Quiero leer")

    //Lista filtrada según el texto de búsqueda
    val librosFiltrados = libros.filter { libro ->
        val coincideEstado =
            estadoSeleccionado == "Todos" || libro.estadoLectura == estadoSeleccionado
        val coincideTexto = textoBusqueda.isBlank() ||
                libro.titulo.contains(textoBusqueda, ignoreCase = true) ||
                libro.autor.contains(textoBusqueda, ignoreCase = true)
        coincideEstado && coincideTexto
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 16.dp,
            bottom = 110.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        //Cabecera
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "COLECCIÓN PERSONAL",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Text(
                        text = "Tu Estantería",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)

                ) {
                    Text(
                        text = if (libros.size == 1) "1 libro" else "${libros.size} libros",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        //Barra de búsqueda
        item {
            OutlinedTextField(
                value = textoBusqueda,
                onValueChange = { nuevoTexto -> textoBusqueda = nuevoTexto },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Buscar libro o autor...") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Buscar",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent
                )
            )
        }

        //Filtro por estado de lectura
        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(end = 16.dp)
            ) {
                items(filtrosEstado) { estado ->
                    FilterChip(
                        selected = estadoSeleccionado == estado,
                        onClick = { estadoSeleccionado = estado },
                        label = { Text(estado) },
                        shape = RoundedCornerShape(20.dp),
                        border = null,
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant,
                            labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
        }
        //Sección de estanterías personalizadas con ItemEstanteria
        item {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Estanterías",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column {
                    estanterias.forEachIndexed { index, estanteria ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {  } // En Sprint 3 se conectará al filtrado
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    painter = painterResource(id = com.litnook.R.drawable.sparkle),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = estanteria.nombre,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = "${estanteria.cantidadLibros}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Icon(
                                imageVector = Icons.Outlined.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        if (index < estanterias.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(start = 64.dp),
                                thickness = 0.5.dp,
                                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.30f)
                            )
                        }
                    }
                }
            }
        }
        //Sección de listados de libros usando TarjetaLibro
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Tus libros",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        if (librosFiltrados.isEmpty()) {
            item {
                Text(
                    text = "No hay libros que coincidan con este filtro.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(vertical = 24.dp)
                )
            }
        } else {
            items(librosFiltrados, key = { "libro_${it.id}" }) { libro ->
                TarjetaLibro(
                    titulo = libro.titulo,
                    autor = libro.autor,
                    portadaUrl = libro.portadaUrl,
                    paginasLeidas = libro.paginasLeidas,
                    paginasTotales = libro.paginasTotales,
                    etiquetaEstado = libro.estadoLectura,
                    alPulsar = {
                        // En Sprint 3 Jose abrirá DetalleLibroPantalla
                    }
                )
            }
        }
    }
}
@Preview(showBackground = true, name = "Biblioteca Modo Claro")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Biblioteca Modo Oscuro"
)
@Composable
private fun VistaPreviaBiblioteca() {
    LitNookTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            BibliotecaPantalla()
        }
    }
}