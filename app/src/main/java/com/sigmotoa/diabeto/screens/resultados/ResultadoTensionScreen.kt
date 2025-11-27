package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R


@Composable
fun ResultadoTensionScreen(navController: NavHostController, presion: Int) {
    val context = LocalContext.current


    // Determinar el nivel según el valor de presión
    val (nivel, mensaje, imagen) = when {
        presion > 120 -> Triple(
            "alto",
            context.getString(R.string.TextoPresionMuyAlta),
            R.drawable.ic_resultado_tension_superalta
        )
        presion < 90 -> Triple(
            "bajo",
            context.getString(R.string.TextoPresionBaja),
            R.drawable.ic_resultado_tension_bajo
        )
        else -> Triple(
            "normal",
            context.getString(R.string.TextoPresionBuena),
            R.drawable.ic_resultado_tension_bien
        )
    }

    // Reproducir sonido según el resultado
    LaunchedEffect(Unit) {
        when (nivel) {
            "normal" -> AudioManager.playMagicSound(context)
            else -> AudioManager.playBadSound(context)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = imagen),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.15f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = imagen),
                contentDescription = "Resultado",
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(24.dp))

            // MOSTRAR EL VALOR DE PRESIÓN
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Presión Arterial",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "$presion mmHg",
                        style = MaterialTheme.typography.headlineLarge.copy(fontSize = 40.sp),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = mensaje,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(onClick = { navController.navigate("menu") }) {
                Text(context.getString(R.string.BotonInicio))
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(onClick = { navController.navigate("info_tension") }) {
                Text(context.getString(R.string.BotonIntentaloNuevamente))
            }
        }
    }
}