package com.sigmotoa.diabeto.screens

import android.os.CountDownTimer
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun MovimientoGameScreen(navController: NavHostController) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    var goles by remember { mutableStateOf(0) }
    var timeRemaining by remember { mutableStateOf(15) }
    var gameActive by remember { mutableStateOf(true) }
    var porteroActivo by remember { mutableStateOf(false) }
    var mostrarPenalizacion by remember { mutableStateOf(false) }
    var navigationTriggered by remember { mutableStateOf(false) }
    var timerInstance by remember { mutableStateOf<CountDownTimer?>(null) }

    // Animación de movimiento del botón
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }
    var shouldMove by remember { mutableStateOf(false) }

    // Navegar a resultados (solo una vez)
    fun navegarAResultados() {
        if (!navigationTriggered) {
            navigationTriggered = true
            navController.navigate("resultado_movimiento/$goles") {
                popUpTo("movimiento") { inclusive = true }
            }
        }
    }

    // Activar portero aleatoriamente
    LaunchedEffect(Unit) {
        while (gameActive && !navigationTriggered) {
            delay(Random.nextLong(3000, 6000)) // Cada 3-6 segundos
            if (gameActive && !navigationTriggered) {
                porteroActivo = true
                delay(2000) // Portero activo por 2 segundos
                porteroActivo = false
            }
        }
    }

    // Mover el botón después de 5 segundos
    LaunchedEffect(Unit) {
        delay(5000)
        shouldMove = true
    }

    // Animación de movimiento del botón
    LaunchedEffect(shouldMove) {
        if (shouldMove && gameActive && !navigationTriggered) {
            var time = 0f
            while (gameActive && !navigationTriggered) {
                delay(50)
                time += 0.1f
                offsetX = sin(time) * 30f
                offsetY = sin(time * 1.5f) * 20f
            }
        }
    }

    // Temporizador
    LaunchedEffect(Unit) {
        val timer = object : CountDownTimer(15000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                if (gameActive && !navigationTriggered) {
                    timeRemaining = (millisUntilFinished / 1000).toInt()
                }
            }
            override fun onFinish() {
                if (!navigationTriggered) {
                    gameActive = false
                    navegarAResultados()
                }
            }
        }.start()

        timerInstance = timer
    }

    // Limpiar cuando se desmonte
    DisposableEffect(Unit) {
        onDispose {
            timerInstance?.cancel()
            timerInstance = null
            gameActive = false
        }
    }

    // Ocultar mensaje de penalización después de 1.5 segundos
    LaunchedEffect(mostrarPenalizacion) {
        if (mostrarPenalizacion) {
            delay(1500)
            mostrarPenalizacion = false
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo
        Image(
            painter = painterResource(id = R.drawable.ic_beto_movimiento),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.15f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Temporizador
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = "$timeRemaining s",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(12.dp),
                    fontWeight = FontWeight.Bold
                )
            }

            // Contenido principal
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                // Imagen de Beto
                Image(
                    painter = painterResource(id = R.drawable.ic_beto_movimiento),
                    contentDescription = "Beto Movimiento",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Título
                Text(
                    context.getString(R.string.TituloDeporte),
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Instrucciones
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Text(
                        text = context.getString(R.string.TextoMarcaGol),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(12.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Advertencia de portero
                if (porteroActivo) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.Red.copy(alpha = 0.8f)
                        )
                    ) {
                        Text(
                            text = context.getString(R.string.TextoPorteroActivo),
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(16.dp),
                            textAlign = TextAlign.Center,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Mensaje de penalización
                if (mostrarPenalizacion) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFFF6B6B)
                        )
                    ) {
                        Text(
                            text = context.getString(R.string.TextoPenalizacion),
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(12.dp),
                            textAlign = TextAlign.Center,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Contador de goles
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Text(
                        text = context.getString(R.string.TituloGoles) + goles,
                        style = MaterialTheme.typography.displayMedium,
                        modifier = Modifier.padding(16.dp),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                // BOTÓN DE BALÓN (con movimiento y feedback háptico)
                Box(
                    modifier = Modifier
                        .offset(offsetX.dp, offsetY.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = {
                            if (gameActive && !navigationTriggered) {
                                // Feedback háptico
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)

                                if (porteroActivo) {
                                    // Penalización: -5 goles
                                    goles = maxOf(0, goles - 5)
                                    mostrarPenalizacion = true
                                    AudioManager.playBadSound(context)
                                } else {
                                    // Gol anotado
                                    goles++
                                    AudioManager.playGolSound(context)
                                }
                            }
                        },
                        enabled = gameActive && !navigationTriggered,
                        modifier = Modifier.size(140.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (porteroActivo) {
                                Color.Red
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 2.dp
                        )
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "⚽",
                                fontSize = 60.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = context.getString(R.string.TextoDisparar),
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }

            // Botón Volver
            Button(
                onClick = {
                    timerInstance?.cancel()
                    gameActive = false
                    navController.popBackStack()
                },
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                Text(text = context.getString(R.string.BotonVolver))
            }
        }
    }
}