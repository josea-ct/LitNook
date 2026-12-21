package com.litnook.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.materialIcon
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
import androidx.compose.ui.tooling.preview.Preview
import com.litnook.ui.pantallas.BibliotecaPantalla
import com.litnook.ui.pantallas.BuscarPantalla
import com.litnook.ui.theme.LitNookTheme

/**
 * Composable principal que actúa como estructura base (contenedor) de toda la aplicación.
 * Combina una barra de navegación inferior (NavigationBar) con un gestor de rutas (NavHost)
 * que va intercambiando las pantallas sin necesidad de cambiar de Activity.
 */
@Composable
fun NavegacionApp() {
    //Controlador de navegación: recuerda en qué pantalla estamos y el historial de navegación
    val controladorNavegacion = rememberNavController()

    val entradaActual by controladorNavegacion.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            // Barra de navegación inferior con las 5 pestañas principales
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.background,
                tonalElevation = 2.dp
            ) {

                RutaPrincipal.listaPestanas.forEach { pestana ->
                    val estaSeleccionada = rutaActual == pestana.ruta

                    NavigationBarItem(
                        selected = estaSeleccionada,
                        onClick = {
                            // Navegamos a la ruta de la pestaña pulsada
                            controladorNavegacion.navigate(pestana.ruta) {
                                //Evita que se acumulen decenas de pantallas al pulsar pestañas
                                popUpTo(controladorNavegacion.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            // Si está activa muestra el icono relleno (Filled); si no, el de contorno (Outlined)
                            Icon(
                                imageVector = if (estaSeleccionada) {
                                    pestana.iconoSeleccionado
                                } else {
                                    pestana.iconoSinSeleccionar
                                },
                                contentDescription = pestana.titulo
                            )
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
                            unselectedIconColor = MaterialTheme.colorScheme.secondary,
                            unselectedTextColor = MaterialTheme.colorScheme.secondary
                        )
                    )
                }
            }
        }

    ) { margenesInternos ->
        //NavHost es el contenedor central donde se dibujan las pantallas.
        NavHost(
            navController = controladorNavegacion,
            startDestination = RutaPrincipal.Inicio.ruta, // Pantalla que se abre al arrancar la app
            modifier = Modifier.padding(margenesInternos)
        ) {
            // Registramos cada ruta y qué Composable debe mostrarse al entrar en ella
            composable(RutaPrincipal.Inicio.ruta) {
                PantallaProvisional(nombre = "Inicio")
            }
            composable(RutaPrincipal.Biblioteca.ruta) {
               BibliotecaPantalla()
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