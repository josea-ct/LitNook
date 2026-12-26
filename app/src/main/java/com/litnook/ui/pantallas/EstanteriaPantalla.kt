package com.litnook.ui.pantallas

import android.R
import androidx.compose.foundation.border
import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import coil.compose.AsyncImage
import com.litnook.ui.theme.LitNookTheme

/**
 * Pantalla reutilizable que muestra los libros de una estantería concreta.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstanteriaPantalla(
    nombreEstanteria: String = "Favoritos",
    libros: List<LibroPrueba> = DatosPrueba.listaLibros,
    alVolver: () -> Unit = {},
    alPulsarLibro: (LibroPrueba) -> Unit = {}

) {
    val filas = libros.chunked(3)
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = nombreEstanteria,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                },
                navigationIcon = {
                    IconButton(onClick = alVolver) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Volver",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                windowInsets = WindowInsets(0.dp)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            if (filas.isEmpty()) {
                item {
                    Text(
                        text = "Esta estantería aún está vacía",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 48.dp),
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                items(filas) { librosEnBalda ->
                    Column(modifier = Modifier.fillMaxWidth()) {
                        //Fila de libros apoyados sobre una línea inferior
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.Bottom
                        ) {
                            librosEnBalda.forEach { libro ->
                                val altura: Dp = when (libro.id % 3) {
                                    0 -> 124.dp
                                    1 -> 144.dp
                                    else -> 134.dp
                                }
                                LibroEnBalda(
                                    libro = libro,
                                    altura = altura,
                                    modifier = Modifier.weight(1f).clickable{alPulsarLibro(libro)}
                                )
                            }
                            //Rellenar huecos vacios si la ultima balda tiene menos de 3 libros
                            repeat(3-librosEnBalda.size){
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                        //Balda horizontal de la estantería
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .shadow(
                                    elevation = 4.dp,
                                    shape = RoundedCornerShape(6.dp),
                                    ambientColor = Color.Black.copy(alpha = 0.20f),
                                    spotColor = Color.Black.copy(alpha = 0.22f)
                                )
                                .clip(RoundedCornerShape(6.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                        )
                    }
                }
            }
        }
    }
}

//Función que dibuja cada portada (o con diseño si no hay portada)
@Composable
private fun LibroEnBalda(
    libro: LibroPrueba,
    altura: Dp,
    modifier: Modifier = Modifier
) {
    val colorFondoPortada = when (libro.id % 3) {
        0 -> MaterialTheme.colorScheme.surface
        1 -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val colorTextoPortada = if (libro.id % 3 == 1) {
        MaterialTheme.colorScheme.onPrimary
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    val colorEtiquetaEstado = if (libro.estadoLectura.equals("Leyendo", ignoreCase = true)){
        MaterialTheme.colorScheme.tertiary
    }else{
        colorTextoPortada.copy(alpha = 0.7f)
    }
    val formaLibro = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
    Box(
        modifier = modifier
            .height(altura)
            .shadow(
                elevation = 6.dp,
                shape = formaLibro,
                ambientColor = Color.Black.copy(alpha = 0.25f),
                spotColor = Color.Black.copy(alpha = 0.30f)
            )
            .clip(formaLibro)
            .background(colorFondoPortada)
            .border(
                width = 0.5.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
                shape = formaLibro
            ),
        contentAlignment = Alignment.Center
    ) {
        if (libro.portadaUrl.isNotBlank()) {
            AsyncImage(
                model = libro.portadaUrl,
                contentDescription = "Portada de ${libro.titulo}",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = libro.estadoLectura.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = colorTextoPortada.copy(alpha = 0.7f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = libro.titulo,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = colorTextoPortada,
                    textAlign = TextAlign.Center,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
            }
        }
    }
}

@Preview(showBackground = true, name = "Estantería - Modo Claro")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Estantería - Modo Oscuro"
)
@Composable
private fun VistaPreviaEstanteria() {
    LitNookTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            EstanteriaPantalla()
        }
    }
}
