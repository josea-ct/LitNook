package com.litnook.ui.components

import android.content.res.Configuration
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.litnook.R
import com.litnook.ui.theme.LitNookTheme
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

/**
 * Estados visuales posibles de la animación automática de Nook.
 */
private enum class EstadoNook {
    BASE,
    OJOS_CERRADOS,
    MIRANDO,
    SALUDANDO
}

/**
 * Tarjeta visual de la mascota Nook para la pantalla principal (Inicio).
 *
 * Muestra una fila superior con un me de bienvenida y un mensaje del nivel,
 * seguida de la ilustración de Nook con un movimiensajento continuo
 *
 *
 * @param mensajeBienvenida Frase que se muestra en la parte superior izquierda.
 * @param nivel Nivel actual de Nook que se muestra en la parte superior derecha.
 * @param estadoAnimo Estado de ánimo de la base de datos (feliz, triste, dormido, emocionado).
 * @param modifier Modificador externo de Compose para ajustar tamaño o margen.
 */
@Composable
fun MascotaNookView(
    mensajeBienvenida: String = "¡Hola! Qué alegría verte leer hoy con Nook",
    nivel: Int = 3,
    estadoAnimo: String = "feliz",
    modifier: Modifier = Modifier
) {
    // Movimiento de Nook
    val transicionInfinita = rememberInfiniteTransition(label = "flotacionNook")
    val fase by transicionInfinita.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 4800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "faseNook"
    )

    val desplazamientoY = sin(fase) * 6f
    val desplazamientoX = cos(fase) * 2.5f
    val balanceo = sin(fase) * 1.5f
    val respiracion = 1f + sin(fase) * 0.01f

    //Ciclo de expresiones automáticas
    var estadoNook by remember { mutableStateOf(EstadoNook.BASE) }

    LaunchedEffect(Unit) {
        while (true) {
            estadoNook = EstadoNook.BASE
            delay(3200L)

            estadoNook = EstadoNook.OJOS_CERRADOS
            delay(160L)

            estadoNook = EstadoNook.BASE
            delay(2000L)

            estadoNook = EstadoNook.MIRANDO
            delay(1300L)

            estadoNook = EstadoNook.SALUDANDO
            delay(1400L)
        }
    }

    //Selección de imagen según el estado de ánimo (listo para conectar con Room / ViewModel)
    val imagenActual = when (estadoAnimo.lowercase()) {
        "triste" -> R.drawable.nook_sad
        "dormido" -> R.drawable.nook_close
        "emocionado" -> R.drawable.nook_happy
        else -> when (estadoNook) {
            EstadoNook.BASE -> R.drawable.nook_base
            EstadoNook.OJOS_CERRADOS -> R.drawable.nook_close
            EstadoNook.MIRANDO -> R.drawable.nook_lado
            EstadoNook.SALUDANDO -> R.drawable.nook_happy
        }
    }

    //Tarjeta principal de Nook
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
       border = BorderStroke(
           width = 0.8.dp,
           brush = Brush.verticalGradient(
               colors = listOf(
                   Color.White.copy(alpha = 0.55f),
                   MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
               )
           )
       ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            //Frase de bienvenida y nivel
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                    border = BorderStroke(
                        width = 0.8.dp,
                        color = MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)
                    )
                ) {
                    Text(
                        text = mensajeBienvenida,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                ){
                    Text(
                        text = "Nv.$nivel",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            //Ilustración animada de Nook
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(225.dp),
                contentAlignment = Alignment.Center
            ) {
                //Halo detrás de Nook
                Box(
                    modifier = Modifier
                        .size(190.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.22f),
                                    Color.Transparent
                                )
                            )
                        )
                )
                Image(
                    painter = painterResource(id = imagenActual),
                    contentDescription = "Mascota Nook",
                    modifier = Modifier
                        .size(210.dp)
                        .graphicsLayer {
                            translationX = desplazamientoX.dp.toPx()
                            translationY = desplazamientoY.dp.toPx()
                            transformOrigin = TransformOrigin(0.5f, 0.25f)
                            rotationZ = balanceo
                            scaleX = respiracion
                            scaleY = respiracion
                        },
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Mascota Nook - Claro")
@Preview(
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    name = "Mascota Nook - Oscuro"
)
@Composable
private fun VistaPreviaMascotaNook() {
    LitNookTheme {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            MascotaNookView(nivel = 3)
        }
    }
}