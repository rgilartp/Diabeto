package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R
import kotlin.math.sqrt

@Composable
fun GlucosaGameScreen(navController: NavHostController) {
    val context = LocalContext.current

    var glucosaValue by remember { mutableStateOf<Int?>(null) }
    var glucometroOffsetX by remember { mutableStateOf(50f) }
    var glucometroOffsetY by remember { mutableStateOf(100f) }
    val betoOffsetX = 250f
    val betoOffsetY = 250f
    var medidaTomada by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    if (!medidaTomada) {
                        glucometroOffsetX = (glucometroOffsetX + dragAmount.x).coerceIn(0f, 300f)
                        glucometroOffsetY = (glucometroOffsetY + dragAmount.y).coerceIn(0f, 500f)
                    }
                }
            }
    ) {
        // Fondo
        Image(
            painter = painterResource(id = R.drawable.ic_beto_glucosa),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.15f
        )

        // Título e instrucciones
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = context.getString(R.string.TituloChequeoGlucosa),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Text(
                    text = context.getString(R.string.TextoRecuerdaGlucosa),
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        // Botón volver
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Text(text = context.getString(R.string.BotonVolver))
        }

        // Beto dedo
        Box(
            modifier = Modifier
                .offset(betoOffsetX.dp, betoOffsetY.dp)
                .size(100.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_beto_glucosa),
                contentDescription = "Beto Dedo",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        // Glucómetro arrastrable
        Box(
            modifier = Modifier
                .offset(glucometroOffsetX.dp, glucometroOffsetY.dp)
                .size(80.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_glucometro),
                contentDescription = "Glucómetro",
                modifier = Modifier.fillMaxSize(),
                tint = MaterialTheme.colorScheme.primary
            )
        }

        // Detectar cercanía y generar resultado
        LaunchedEffect(glucometroOffsetX, glucometroOffsetY) {
            if (!medidaTomada) {
                val distancia = sqrt(
                    ((glucometroOffsetX + 40) - (betoOffsetX + 50)).let { it * it } +
                            ((glucometroOffsetY + 40) - (betoOffsetY + 50)).let { it * it }
                )

                if (distancia < 120f) {
                    medidaTomada = true
                    glucosaValue = (70..400).random()
                    AudioManager.playBloodSound(context)//SONIDO
                }
            }
        }

        // Botón ver resultado
        if (medidaTomada && glucosaValue != null) {
            Button(
                onClick = {
                    navController.navigate("resultado_glucosa/${glucosaValue!!}")
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
                    .fillMaxWidth(0.8f)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = context.getString(R.string.BotonVerResultados))
                    Text(
                        text = "${glucosaValue!!} mg/dL",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}

