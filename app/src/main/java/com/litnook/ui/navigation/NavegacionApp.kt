package com.litnook.ui.navigation

import android.R
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import android.content.res.Configuration
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.litnook.ui.pantallas.BibliotecaPantalla
import com.litnook.ui.pantallas.BuscarPantalla
import com.litnook.ui.theme.LitNookTheme
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.remember
import com.litnook.ui.pantallas.DatosPrueba
import com.litnook.ui.pantallas.DetalleLibroPantalla
import com.litnook.ui.pantallas.EstanteriaPantalla
import com.litnook.ui.pantallas.InicioPantalla
import com.litnook.ui.pantallas.LibroPrueba
import dev.chrisbanes.haze.HazeDefaults
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.haze
import dev.chrisbanes.haze.hazeChild

/**
 * Composable principal que actúa como estructura base (contenedor) de toda la aplicación.
 * Combina una barra de navegación inferior (NavigationBar) con un gestor de rutas (NavHost)
 * que va intercambiando las pantallas sin necesidad de cambiar de Activity.
 */
@Composable
fun NavegacionApp(

    //Cambiar modo oscuro o claro pantalla principal
    modoOscuro: Boolean = false,
    alCambiarTema: () -> Unit = {},
    alAbrirLibro: (LibroPrueba) -> Unit = {}
){


    //Controlador de navegación: recuerda en qué pantalla estamos y el historial de navegación
    val controladorNavegacion = rememberNavController()

    val entradaActual by controladorNavegacion.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route
    val hazeState = remember { HazeState() }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            // Contenedor para que la barra flote con margen respecto a los bordes de la pantalla
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Surface(
                   modifier = Modifier
                       .fillMaxWidth()
                       .hazeChild(
                           state = hazeState,
                           shape = RoundedCornerShape(32.dp),
                           style = HazeDefaults.style(
                               backgroundColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.20f),
                               blurRadius = 20.dp
                           )
                       ),
                    shape = RoundedCornerShape(32.dp),
                    color = Color.Transparent,
                    border = BorderStroke(
                        width = 0.8.dp,
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = if (modoOscuro) 0.08f else 0.75f),
                                Color.White.copy(alpha = if (modoOscuro) 0.0f else 0.08f)
                            )
                        )
                    ),
                    shadowElevation = 0.dp
                ) {

                    // Barra de navegación inferior con las 5 pestañas principales
                    NavigationBar(
                        containerColor = Color.Transparent, // Transparente para dejar ver el efecto cristal
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets(0.dp)
                    ) {
                        RutaPrincipal.listaPestanas.forEach { pestana ->
                            val estaSeleccionada = rutaActual == pestana.ruta ||
                                    (pestana == RutaPrincipal.Biblioteca && rutaActual?.startsWith("estanteria") == true)

                            NavigationBarItem(
                                selected = estaSeleccionada,
                                onClick = {
                                    // Navegamos a la ruta de la pestaña pulsada
                                    controladorNavegacion.navigate(pestana.ruta) {
                                        // Evita que se acumulen decenas de pantallas al pulsar pestañas
                                        popUpTo(controladorNavegacion.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    // Elegimos el icono según si la pestaña está activa o no
                                    val icono = if (estaSeleccionada) {
                                        pestana.iconoSeleccionado
                                    } else {
                                        pestana.iconoSinSeleccionar
                                    }
                                    // Si es un SVG propio usa painterResource si es Search usa imageVector
                                    when (icono) {
                                        is IconoPantalla.Drawable -> Icon(
                                            painter = painterResource(id = icono.id),
                                            contentDescription = pestana.titulo,
                                            modifier = Modifier.size(22.dp)
                                        )
                                        is IconoPantalla.Vector -> Icon(
                                            imageVector = icono.imageVector,
                                            contentDescription = pestana.titulo,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                },
                                label = {
                                    Text(
                                        text = pestana.titulo,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                    indicatorColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    unselectedIconColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f),
                                    unselectedTextColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.7f)
                                )
                            )
                        }
                    }
                }
            }
        }

    ) { margenesInternos ->
        //NavHost es el contenedor central donde se dibujan las pantallas.
        NavHost(
            navController = controladorNavegacion,
            startDestination = RutaPrincipal.Inicio.ruta, // Pantalla que se abre al arrancar la app
            modifier = Modifier
                .padding(top = margenesInternos.calculateTopPadding())
                .haze(state = hazeState)
        ) {
            // Registramos cada ruta y qué Composable debe mostrarse al entrar en ella
            composable(RutaPrincipal.Inicio.ruta) {
                InicioPantalla(
                    modoOscuro = modoOscuro,
                    alCambiarTema = alCambiarTema,
                    alAbrirLibro = { libro ->
                        controladorNavegacion.navigate("detalle_libro/${libro.id}")
                    }
                )
            }
            composable(RutaPrincipal.Biblioteca.ruta) {
               BibliotecaPantalla(
                   alAbrirEstanteria = { estanteria ->
                   controladorNavegacion.navigate("estanteria/${estanteria.id}/${estanteria.nombre}")
                },
                   alAbrirLibro = { libro ->
                       controladorNavegacion.navigate("detalle_libro/${libro.id}")

                   }
               )
            }
            composable(RutaPrincipal.Buscar.ruta) {
                BuscarPantalla()
            }
            composable(RutaPrincipal.Habitos.ruta) {
                PantallaProvisional(nombre = "Hábitos y Retos de Lectura")
            }
            composable(RutaPrincipal.Perfil.ruta) {
                PantallaProvisional(nombre = "Perfil y Ajustes")
            }

            composable("estanteria/{id}/{nombre}") { backStackEntry ->
                val nombre = backStackEntry.arguments?.getString("nombre") ?: "Estantería"
                EstanteriaPantalla(
                    nombreEstanteria = nombre,
                    //Deberá conectar con base de datos
                    libros = DatosPrueba.listaLibros,
                    alVolver = { controladorNavegacion.popBackStack() }
                )
            }

            composable("detalle_libro/{libroId}") { backStackEntry ->
                val libroId = backStackEntry.arguments?.getString("libroId")?.toIntOrNull()
                val libro = DatosPrueba.listaLibros.find { it.id == libroId }
                    ?: DatosPrueba.listaLibros.first()

                DetalleLibroPantalla(
                    libro = libro,
                    alVolver = { controladorNavegacion.popBackStack() }
                )
            }

        }
    }
}

/**
 * Pantalla temporal de marcador de posición (placeholder).
 * Se sustituirá por las pantallas reales (InicioPantalla, BibliotecaPantalla, etc.)
 */
@Composable
private fun PantallaProvisional(nombre: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = nombre,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}


//Preview del diseño
@Preview(showBackground = true, name = "Navegación Modo Claro")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Navegación Modo Oscuro"
)
@Composable
private fun VistaPreviaNavegacion() {
    LitNookTheme {
        NavegacionApp()
    }
}