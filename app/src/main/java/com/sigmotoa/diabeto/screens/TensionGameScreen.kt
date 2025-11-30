package com.sigmotoa.diabeto.screens

import android.os.CountDownTimer
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun TensionGameScreen(navController: NavHostController) {
    val context = LocalContext.current

    var sistolica by remember { mutableStateOf(100) }
    var diastolica by remember { mutableStateOf(70) }
    var timeRemaining by remember { mutableStateOf(15) }
    var gameActive by remember { mutableStateOf(true) }
    var gameStopped by remember { mutableStateOf(false) }
    var navigationTriggered by remember { mutableStateOf(false) }
    var timerInstance by remember { mutableStateOf<CountDownTimer?>(null) }

    // Generar valores válidos de presión
    fun generarPresionesValidas(): Pair<Int, Int> {
        val newSistolica = Random.nextInt(70, 201) // Rango absoluto: 70-200

        // Asegurar que diastólica sea SIEMPRE menor que sistólica
        val maxDiastolica = minOf(newSistolica - 10, 140) // Al menos 10 mmHg de diferencia
        val minDiastolica = maxOf(40, newSistolica - 80) // No muy baja respecto a sistólica

        val newDiastolica = Random.nextInt(minDiastolica, maxDiastolica + 1)

        return Pair(newSistolica, newDiastolica)
    }

    // Navegar a resultados (solo una vez)
    fun navegarAResultados() {
        if (!navigationTriggered) {
            navigationTriggered = true
            navController.navigate("resultado_tension/$sistolica/$diastolica") {
                popUpTo("tension") { inclusive = true }
            }
        }
    }

    // Actualizar valores constantemente mientras el juego está activo
    LaunchedEffect(Unit) {
        while (gameActive && !gameStopped && !navigationTriggered) {
            delay(800) // Cambiar cada 0.8 segundos
            if (gameActive && !gameStopped && !navigationTriggered) {
                val (newSis, newDias) = generarPresionesValidas()
                sistolica = newSis
                diastolica = newDias
            }
        }
    }

    // Temporizador
    LaunchedEffect(Unit) {
        val timer = object : CountDownTimer(15000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                if (gameActive && !gameStopped && !navigationTriggered) {
                    timeRemaining = (millisUntilFinished / 1000).toInt()
                }
            }
            override fun onFinish() {
                if (!navigationTriggered) {
                    gameActive = false
                    gameStopped = true
                    navegarAResultados()
                }
            }
        }.start()

        timerInstance = timer
    }

    // Limpiar cuando se desmonte el composable
    DisposableEffect(Unit) {
        onDispose {
            timerInstance?.cancel()
            timerInstance = null
            gameActive = false
            gameStopped = true
        }
    }

    // Determinar colores según rangos
    fun getColorSistolica(valor: Int): Color {
        return when {
            valor < 90 -> Color(0xFFFFA500) // Naranja - Baja
            valor in 90..120 -> Color(0xFF4CAF50) // Verde - Normal
            else -> Color(0xFFF44336) // Rojo - Alta
        }
    }

    fun getColorDiastolica(valor: Int): Color {
        return when {
            valor < 60 -> Color(0xFFFFA500) // Naranja - Baja
            valor in 60..90 -> Color(0xFF4CAF50) // Verde - Normal
            else -> Color(0xFFF44336) // Rojo - Alta
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo
        Image(
            painter = painterResource(id = R.drawable.ic_beto_tension),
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
                    text = context.getString(R.string.TextoTiempoRestante) + "$timeRemaining s",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(12.dp)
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
                    painter = painterResource(id = R.drawable.ic_beto_tension),
                    contentDescription = "Beto Presión",
                    modifier = Modifier
                        .size(100.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Título
                Text(
                    text = context.getString(R.string.TituloControlPresion),
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center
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
                        text = context.getString(R.string.TextoInstruccionesTension),
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // MEDIDOR SISTÓLICA
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = getColorSistolica(sistolica).copy(alpha = 0.2f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = context.getString(R.string.TextoPresionSistolica),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$sistolica mmHg",
                            style = MaterialTheme.typography.displaySmall,
                            color = getColorSistolica(sistolica),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = (sistolica / 200f).coerceIn(0f, 1f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp),
                            color = getColorSistolica(sistolica)
                        )
                        Text(
                            text = "Normal: 90-120",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 10.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // MEDIDOR DIASTÓLICA
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = getColorDiastolica(diastolica).copy(alpha = 0.2f)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = context.getString(R.string.TextoPresionDiastolica),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$diastolica mmHg",
                            style = MaterialTheme.typography.displaySmall,
                            color = getColorDiastolica(diastolica),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = (diastolica / 140f).coerceIn(0f, 1f),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp),
                            color = getColorDiastolica(diastolica)
                        )
                        Text(
                            text = "Normal: 60-90",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 10.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Botón DETENER
                Button(
                    onClick = {
                        if (gameActive && !navigationTriggered) {
                            AudioManager.playInflarSound(context)
                            gameActive = false
                            gameStopped = true
                            timerInstance?.cancel()
                            navegarAResultados()
                        }
                    },
                    enabled = gameActive && !navigationTriggered,
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .height(60.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(
                        text = context.getString(R.string.BotonDetener),
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            // Botón Volver
            Button(
                onClick = {
                    timerInstance?.cancel()
                    gameActive = false
                    gameStopped = true
                    navController.popBackStack()
                },
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                Text(context.getString(R.string.BotonVolver))
            }
        }
    }
}