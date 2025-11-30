package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R
import kotlin.math.sqrt
import kotlin.random.Random

@Composable
fun GlucosaGameScreen(navController: NavHostController) {
    val context = LocalContext.current
    val density = LocalDensity.current

    var glucosaValue by remember { mutableStateOf<Int?>(null) }
    var gotaOffsetX by remember { mutableStateOf(100f) }
    var gotaOffsetY by remember { mutableStateOf(200f) }
    var medidaTomada by remember { mutableStateOf(false) }

    // Coordenadas del dedo de Beto (centro de la pantalla aproximadamente)
    val dedoOffsetX = 180f
    val dedoOffsetY = 450f

    // Calcular distancia en tiempo real para feedback visual
    val distancia = sqrt(
        ((gotaOffsetX + 20) - dedoOffsetX).let { it * it } +
                ((gotaOffsetY + 20) - dedoOffsetY).let { it * it }
    )
    val estaCerca = distancia < 80f

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // FONDO DIFUMINADO (igual que InfoGlucosaScreen)
        Image(
            painter = painterResource(id = R.drawable.ic_beto_glucosa),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.15f  // Muy difuminado para el fondo
        )

        // IMAGEN DE BETO PRINCIPAL (bien visible para ser pinchado)
        Image(
            painter = painterResource(id = R.drawable.ic_beto_glucosa),
            contentDescription = "Beto",
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 100.dp, bottom = 200.dp),
            contentScale = ContentScale.Fit,
            alpha = 1f  // Completamente visible
        )

        // Título e instrucciones en la parte superior
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.95f)
                )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = context.getString(R.string.TituloChequeoGlucosa),
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = context.getString(R.string.TextoArrastraGota),
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Indicador de rangos
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.95f)
                )
            ) {
                Text(
                    text = context.getString(R.string.TextoRecuerdaGlucosa),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(8.dp),
                    fontSize = 11.sp
                )
            }
        }

        // Indicador visual del objetivo (SIN EMOJI, solo círculo)
        if (!medidaTomada) {
            Box(
                modifier = Modifier
                    .offset(dedoOffsetX.dp, dedoOffsetY.dp)
                    .size(if (estaCerca) 70.dp else 60.dp),
                contentAlignment = Alignment.Center
            ) {
                // Círculo pulsante para indicar el objetivo
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = androidx.compose.foundation.shape.CircleShape,
                    color = if (estaCerca) Color.Green.copy(alpha = 0.3f) else Color.Red.copy(alpha = 0.2f)
                ) {}
            }
        }

        // Gota de sangre arrastrable (SIN FONDO BLANCO)
        Box(
            modifier = Modifier
                .offset(gotaOffsetX.dp, gotaOffsetY.dp)
                .size(60.dp)
                .pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        if (!medidaTomada) {
                            change.consume()
                            gotaOffsetX = (gotaOffsetX + dragAmount.x / density.density).coerceIn(0f, 350f)
                            gotaOffsetY = (gotaOffsetY + dragAmount.y / density.density).coerceIn(150f, 700f)
                        }
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            // Emoji de gota de sangre (sin fondo)
            Text(
                text = "🩸",
                fontSize = 50.sp
            )
        }

        // Detectar cuando la gota toca el dedo
        LaunchedEffect(gotaOffsetX, gotaOffsetY) {
            if (!medidaTomada && estaCerca) {
                medidaTomada = true
                // Generar valor más equilibrado (más probabilidad de valores normales)
                glucosaValue = when (Random.nextInt(100)) {
                    in 0..49 -> Random.nextInt(70, 141)   // 50% Normal (70-140)
                    in 50..74 -> Random.nextInt(141, 181) // 25% Pre-alta (141-180)
                    else -> Random.nextInt(181, 250)      // 25% Alta (181-250, no tan extremo)
                }
                AudioManager.playBloodSound(context)
            }
        }

        // Botón para ver resultados (aparece después de la medición)
        if (medidaTomada && glucosaValue != null) {
            Card(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 100.dp, start = 16.dp, end = 16.dp)
                    .fillMaxWidth(0.9f),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = context.getString(R.string.TextoMedicionCompletada),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${glucosaValue!!} mg/dL",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            navController.navigate("resultado_glucosa/${glucosaValue!!}")
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = context.getString(R.string.BotonVerResultados))
                    }
                }
            }
        }

        // Botón volver en el centro inferior (NO TAN ABAJO)
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        ) {
            Text(text = context.getString(R.string.BotonVolver))
        }
    }
}