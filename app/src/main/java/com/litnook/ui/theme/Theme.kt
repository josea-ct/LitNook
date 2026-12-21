package com.litnook.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val EsquemaColoresOscuros = darkColorScheme(
    primary = PrimarioMorado,
    onPrimary = SobrePrimarioMorado,
    secondary = SecundarioRosaEmpolvado,
    onSecondary = FondoOscuro,
    tertiary = AcentoSolCalido,
    background = FondoOscuro,
    onBackground = TextoPrincipalOscuro,
    surface = SuperficieOscura,
    onSurface = TextoPrincipalOscuro,
    surfaceVariant = SuperficieVarianteOsura,
    onSurfaceVariant = TextoSecundarioOscuro,
    outline = BordeOscuro,
    error = ErrorOscuro
)

private val EsquemaColoresClaros = lightColorScheme(
    primary = PrimarioCafe,
    onPrimary = SobrePrimarioCafe,
    secondary = SecundarioTopo,
    onSecondary = SuperficieClara,
    tertiary = PrimarioCafe,
    background = FondoClaro,
    onBackground = TextoPrincipalClaro,
    surface = SuperficieClara,
    onSurface = TextoPrincipalClaro,
    surfaceVariant = SuperficieVarianteClara,
    onSurfaceVariant = TextoSecundarioClaro,
    outline = BordeClaro,
    error = ErrorClaro
)

@Composable
fun LitNookTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) EsquemaColoresOscuros else EsquemaColoresClaros

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}