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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.constants.AppStrings
import com.sigmotoa.diabeto.providers.StringProvider

@Composable
fun MovimientoGameScreen(navController: NavHostController) {
    val context = LocalContext.current
    val strings = StringProvider(context)
    var goles by remember { mutableStateOf(0) }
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
                    navController.navigate("resultado_movimiento/$goles")
                }
            }
            timer.start()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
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
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                Text("$timeRemaining s", style = MaterialTheme.typography.headlineSmall)
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_beto_movimiento),
                    contentDescription = "Beto Movimiento",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = strings.getString(AppStrings.MOVIMIENTO_TITULO),
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = strings.getString(AppStrings.MOVIMIENTO_INSTRUCCION),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Goles: $goles",
                    style = MaterialTheme.typography.displaySmall
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = { if (gameActive) goles++ },
                    enabled = gameActive,
                    modifier = Modifier.size(120.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_parque),
                            contentDescription = "Gol",
                            modifier = Modifier.size(40.dp)
                        )
                        Text("GOL")
                    }
                }
            }

            Button(onClick = { navController.popBackStack() }) {
                Text("Salir")
            }
        }
    }
}