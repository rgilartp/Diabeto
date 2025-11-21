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
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.constants.AppStrings
import com.sigmotoa.diabeto.providers.StringProvider
import kotlin.math.sqrt

@Composable
fun GlucosaGameScreen(navController: NavHostController) {
    val context = LocalContext.current
    val strings = StringProvider(context)
    var resultado by remember { mutableStateOf<Int?>(null) }
    var glucometroOffsetX by remember { mutableStateOf(50f) }
    var glucometroOffsetY by remember { mutableStateOf(100f) }
    val betoOffsetX = 250f
    val betoOffsetY = 250f
    var instruccion by remember { mutableStateOf(strings.getString(AppStrings.GLUCOSA_DESCRIPCION)) }
    var medidaTomada by remember { mutableStateOf(false) }

    if (resultado == null) {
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
            Column(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(16.dp)
            ) {
                Text(
                    text = "Chequeo de Glucosa",
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = instruccion,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
            }

            Box(
                modifier = Modifier
                    .offset(betoOffsetX.dp, betoOffsetY.dp)
                    .size(100.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_beto_glucosa_background),
                    contentDescription = "Beto Dedo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Box(
                modifier = Modifier
                    .offset(glucometroOffsetX.dp, glucometroOffsetY.dp)
                    .size(80.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_glucometro_background),
                    contentDescription = "Glucómetro",
                    modifier = Modifier.fillMaxSize(),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            LaunchedEffect(glucometroOffsetX, glucometroOffsetY) {
                val distancia = sqrt(
                    ((glucometroOffsetX + 40) - (betoOffsetX + 50)).let { it * it } +
                            ((glucometroOffsetY + 40) - (betoOffsetY + 50)).let { it * it }
                )

                if (distancia < 120f && !medidaTomada) {
                    medidaTomada = true
                    instruccion = "¡Muestra tomada! Presiona para ver resultado"
                }
            }

            if (medidaTomada) {
                Button(
                    onClick = {
                        resultado = (70..400).random()
                    },
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(16.dp)
                ) {
                    Text(strings.getString(AppStrings.PLATO_REVISAR))
                }
            }

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
            ) {
                Text("Salir")
            }
        }
    } else {
        val nivel = when (resultado!!) {
            in 70..140 -> "normal"
            in 141..180 -> "elevada"
            else -> "alta"
        }
        LaunchedEffect(Unit) {
            navController.navigate("resultado_glucosa/$nivel")
        }
    }
}
