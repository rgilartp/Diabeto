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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R
import kotlin.random.Random

@Composable
fun TensionGameScreen(navController: NavHostController) {
    val context = LocalContext.current
    var presion by remember { mutableStateOf(100) }
    var timeRemaining by remember { mutableStateOf(10) }
    var gameActive by remember { mutableStateOf(true) }

    LaunchedEffect(gameActive) {
        if (gameActive) {
            val timer = object : CountDownTimer(10000, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    timeRemaining = (millisUntilFinished / 1000).toInt()
                }
                override fun onFinish() {
                    gameActive = false
                    // Envía el valor numérico de presión
                    navController.navigate("resultado_tension/$presion")
                }
            }
            timer.start()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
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
            // Temporizador en la esquina superior derecha
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopEnd
            ) {
                Text(
                    "$timeRemaining s",
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            // Contenido principal del juego
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_beto_tension),
                    contentDescription = "Beto Presión",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Título
                Text(
                    text = context.getString(R.string.TituloControlPresion),
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Valor de presión
                Text(
                    "$presion mmHg",
                    style = MaterialTheme.typography.displaySmall
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Barra de progreso con color según presión
                val color = when {
                    presion > 120 -> Color.Red
                    presion < 90 -> Color(0xFFFFA500)  // Naranja para presión baja
                    else -> Color.Green
                }

                LinearProgressIndicator(
                    progress = (presion / 150f).coerceIn(0f, 1f),
                    modifier = Modifier
                        .fillMaxWidth(0.8f)
                        .height(20.dp),
                    color = color
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Botón para inflar/cambiar presión
                Button(
                    onClick = {
                        if (gameActive) {
                            AudioManager.playInflarSound(context) // SONIDO
                            presion = (presion + Random.nextInt(-10, 11)).coerceIn(60, 140)
                        }
                    },
                    enabled = gameActive
                ) {
                    Text(context.getString(R.string.BotonInflar))
                }
            }

            // Botón Salir
            Button(
                onClick = { navController.popBackStack() }
            ) {
                Text(context.getString(R.string.BotonVolver))
            }
        }
    }
}