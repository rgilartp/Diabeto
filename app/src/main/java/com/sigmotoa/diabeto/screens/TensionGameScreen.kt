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
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.constants.AppStrings
import com.sigmotoa.diabeto.providers.StringProvider
import kotlin.random.Random

@Composable
fun TensionGameScreen(navController: NavHostController) {
    val context = LocalContext.current
    val strings = StringProvider(context)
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
                    val resultado = when {
                        presion > 120 -> "alto"
                        presion < 80 -> "bajo"
                        else -> "perfecto"
                    }
                    navController.navigate("resultado_tension/$resultado")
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
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopEnd
            ) {
                Text("$timeRemaining s", style = MaterialTheme.typography.headlineSmall)
            }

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

                Text(
                    text = "Control de Presión",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("$presion mmHg", style = MaterialTheme.typography.displaySmall)

                Spacer(modifier = Modifier.height(24.dp))

                val color = when {
                    presion > 120 -> Color.Red
                    presion < 80 -> Color(0xFFFFA500)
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

                Button(
                    onClick = {
                        if (gameActive) {
                            presion = (presion + Random.nextInt(-10, 11)).coerceIn(60, 140)
                        }
                    },
                    enabled = gameActive
                ) {
                    Text(strings.getString(AppStrings.TENSION_BOTON_INFLAR))
                }
            }

            Button(onClick = { navController.popBackStack() }) {
                Text("Salir")
            }
        }
    }
}
