package com.litnook.ui.pantallas

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.QrCodeScanner
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.litnook.R
import com.litnook.ui.components.TarjetaLibro
import com.litnook.ui.theme.LitNookTheme

/**
 * Pantalla de búsqueda y alta de nuevos libros en la colección de LitNook.
 *
 * Permite filtrar un catálogo de libros por título o autor, ofrece accesos rápidos
 * para el futuro escáner de ISBN con cámara y para desplegar un formulario de alta
 * manual , y muestra mensajes temporales de retroalimentación al usuario.
 *
 * @param catalogoSimulado Lista de libros sobre la que se realiza la búsqueda simulada.
 * Por defecto utiliza [DatosPrueba.listaLibros] hasta integrar la API de Google Books
 * con Retrofit en el siguiente sprint.
 */
@Composable
fun BuscarPantalla(
    catalogoSimulado: List<LibroPrueba> = DatosPrueba.listaLibros
) {
    //Estados de búsqueda
    var consulta by remember { mutableStateOf("") }

    //Estados para el formulario de alta manual por riesgo
    var mostrarAltaManual by remember { mutableStateOf(false) }
    var tituloManual by remember { mutableStateOf("") }
    var autorManual by remember { mutableStateOf("") }
    var paginasManual by remember { mutableStateOf("") }
    var mensajeAviso by remember { mutableStateOf<String?>(null) }

    //Simulamos los resultados de búsqueda sobre la lista mock
    val resultados = if (consulta.isBlank()) {
        catalogoSimulado
    } else {
        catalogoSimulado.filter { libro ->
            libro.titulo.contains(consulta, ignoreCase = true) ||
                    libro.autor.contains(consulta, ignoreCase = true)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(
            top = 16.dp,
            bottom = 110.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        //Cabecera
        item {
            Column {
                Text(
                    text = "AÑADIR A TU COLECCIÓN",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Buscar Libros",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        //Barra de búsqueda
        item {
            OutlinedTextField(
                value = consulta,
                onValueChange = { nuevoTexto -> consulta = nuevoTexto },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Título, autor o ISBN...") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Buscar libro"
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(24.dp)
            )
        }

        //Accesos rápidos: Escáner ISBN y Alta Manual
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        mensajeAviso = "El escáner de ISBN con cámara se conectará en el próximo sprint."
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.qr_code),
                        contentDescription = "Escanear ISBN"
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Escanear ISBN")
                }

                Button(
                    onClick = { mostrarAltaManual = !mostrarAltaManual },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.plus_circle),
                        contentDescription = "Alta manual"
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Alta manual")
                }
            }
        }

        //Mensaje temporal de feedback (solo visual para el prototipo)
        if (!mensajeAviso.isNullOrBlank()) {
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = mensajeAviso ?: "",
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        //Formulario desplegable de Alta Manual
        item {
            AnimatedVisibility(visible = mostrarAltaManual) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Añadir libro manualmente",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        OutlinedTextField(
                            value = tituloManual,
                            onValueChange = { tituloManual = it },
                            label = { Text("Título *") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = autorManual,
                            onValueChange = { autorManual = it },
                            label = { Text("Autor *") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = paginasManual,
                            onValueChange = { paginasManual = it.filter { c -> c.isDigit() } },
                            label = { Text("Número de páginas") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            OutlinedButton(
                                onClick = { mostrarAltaManual = false },
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Cancelar")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    if (tituloManual.isBlank() || autorManual.isBlank()) {
                                        mensajeAviso = "Introduce al menos título y autor para guardar."
                                    } else {
                                        mensajeAviso = "Simulación: \"$tituloManual\" listo para guardarse en Room."
                                        tituloManual = ""
                                        autorManual = ""
                                        paginasManual = ""
                                        mostrarAltaManual = false
                                    }
                                },
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Guardar")
                            }
                        }
                    }
                }
            }
        }

        //Resultados simulados de Google Books API
        item {
            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (consulta.isBlank()) "Sugerencias" else "Resultados (${resultados.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        if (resultados.isEmpty()) {
            item {
                Text(
                    text = "No se encontraron libros para \"$consulta\". Puedes añadirlo con el botón Alta manual.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }
        } else {
            items(resultados, key = { "buscar_${it.id}" }) { libro ->
                TarjetaLibro(
                    titulo = libro.titulo,
                    autor = libro.autor,
                    portadaUrl = libro.portadaUrl,
                    paginasLeidas = 0,
                    paginasTotales = libro.paginasTotales,
                    etiquetaEstado = "Disponible",
                    alPulsar = {
                        mensajeAviso = "Simulación: \"${libro.titulo}\" seleccionado para añadir."
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Buscar Modo Claro")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Buscar Modo Oscuro"
)
@Composable
private fun VistaPreviaBuscar() {
    LitNookTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            BuscarPantalla()
        }
    }
}