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
import com.litnook.ui.theme.LitNookTheme

@Composable
fun NavegacionApp() {
    //Controlador de pantalla actual
    val controladorNavegacion = rememberNavController()

    val entradaActual by controladorNavegacion.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.background,
                tonalElevation = 2.dp
            ) {

                RutaPrincipal.listaPestanas.forEach { pestana ->
                    val estaSeleccionada = rutaActual == pestana.ruta

                    NavigationBarItem(
                        selected = estaSeleccionada,
                        onClick = {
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
        //NavHost es el hueco central que intercambia cada pantalla según la ruta
        NavHost(
            navController = controladorNavegacion,
            startDestination = RutaPrincipal.Inicio.ruta,
            modifier = Modifier.padding(margenesInternos)
        ) {
            composable(RutaPrincipal.Inicio.ruta) {
                PantallaProvisional(nombre = "Inicio")
            }
            composable(RutaPrincipal.Biblioteca.ruta) {
                PantallaProvisional(nombre = "Biblioteca y Estanterías")
            }
            composable(RutaPrincipal.Buscar.ruta) {
                PantallaProvisional(nombre = "Buscar Libros")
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