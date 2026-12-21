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
import com.litnook.ui.components.ItemEstanteria
import androidx.compose.foundation.layout.height
import androidx.compose.ui.tooling.preview.Preview
import com.litnook.ui.components.TarjetaLibro
import com.litnook.ui.theme.LitNookTheme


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
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp),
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
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant

                ) {
                    Text(
                        text = if (libros.size == 1) "1 libro" else "${libros.size} libros",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelMedium,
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
                        contentDescription = "Buscar"
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(24.dp)
            )
        }

        //Filtro por estado de lectura
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filtrosEstado) { estado ->
                    FilterChip(
                        selected = estadoSeleccionado == estado,
                        onClick = { estadoSeleccionado = estado },
                        label = { Text(estado) },
                        shape = RoundedCornerShape(20.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }
        }
        //Sección de estanterías personalizadas con ItemEstanteria
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Estanterías",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        items(estanterias, key = { "estanteria_${it.id}" }) { estanteria ->
            ItemEstanteria(
                nombre = estanteria.nombre,
                cantidadLibros = estanteria.cantidadLibros,
                alPulsar = {
                    //Sprint 3 Jose
                }
            )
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