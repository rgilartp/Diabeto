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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.sigmotoa.diabeto.R
import kotlin.math.sqrt

@Composable
fun GlucosaGameScreen(navController: NavHostController) {
    var glucometroOffsetX by remember { mutableStateOf(50f) }
    var glucometroOffsetY by remember { mutableStateOf(100f) }
    val betoOffsetX = 250f
    val betoOffsetY = 250f
    var medidaTomada by remember { mutableStateOf(false) }
    var glucosaValue by remember { mutableStateOf<Int?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    glucometroOffsetX = (glucometroOffsetX + dragAmount.x).coerceIn(0f, 300f)
                    glucometroOffsetY = (glucometroOffsetY + dragAmount.y).coerceIn(0f, 500f)
                }
            }
    ) {
        // Imagen de fondo
        Image(
            painter = painterResource(id = R.drawable.ic_beto_glucosa),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.15f
        )

        // Beto (posición fija)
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

        // Glucómetro (arrastra este)
        Box(
            modifier = Modifier
                .offset(glucometroOffsetX.dp, glucometroOffsetY.dp)
                .size(80.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_glucometro),
                contentDescription = "Glucómetro",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        // Detección de colisión
        LaunchedEffect(glucometroOffsetX, glucometroOffsetY) {
            val distancia = sqrt(
                ((glucometroOffsetX + 40) - (betoOffsetX + 50)).let { it * it } +
                        ((glucometroOffsetY + 40) - (betoOffsetY + 50)).let { it * it }
            )

            if (distancia < 120f && !medidaTomada) {
                medidaTomada = true
                glucosaValue = (70..240).random()
            }
        }

        // Botón Ver Resultado (cuando se toma la muestra)
        if (medidaTomada && glucosaValue != null) {
            Button(
                onClick = {
                    val nivel = when (glucosaValue!!) {
                        in 70..140 -> "normal"
                        in 141..180 -> "elevada"
                        else -> "alta"
                    }
                    navController.navigate("resultado_glucosa/$nivel/${glucosaValue!!}")
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            ) {
                Text("Ver Resultado (${glucosaValue!!} mg/dL)")
            }
        }

        // Botón Salir (arriba a la derecha para no tapar)
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            Text("Salir")
        }
    }
}
