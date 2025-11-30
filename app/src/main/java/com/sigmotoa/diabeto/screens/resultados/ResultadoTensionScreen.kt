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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R

@Composable
fun ResultadoTensionScreen(
    navController: NavHostController,
    sistolica: Int,
    diastolica: Int
) {
    val context = LocalContext.current

    // Evaluar ambas presiones
    val resultadoSistolica = when {
        sistolica < 90 -> "baja"
        sistolica in 90..120 -> "normal"
        else -> "alta"
    }

    val resultadoDiastolica = when {
        diastolica < 60 -> "baja"
        diastolica in 60..90 -> "normal"
        else -> "alta"
    }

    // Determinar resultado general
    val (nivel, mensaje, imagen) = when {
        resultadoSistolica == "normal" && resultadoDiastolica == "normal" -> Triple(
            "normal",
            context.getString(R.string.TextoPresionBuena),
            R.drawable.ic_resultado_tension_bien
        )
        resultadoSistolica == "alta" || resultadoDiastolica == "alta" -> Triple(
            "alta",
            context.getString(R.string.TextoPresionMuyAlta),
            R.drawable.ic_resultado_tension_superalta
        )
        else -> Triple(
            "baja",
            context.getString(R.string.TextoPresionBaja),
            R.drawable.ic_resultado_tension_bajo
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

            // Card con AMBOS valores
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
                        text = context.getString(R.string.TituloPresionArterial),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    // Sistólica
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = context.getString(R.string.TextoPresionSistolica) + ":",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "$sistolica mmHg",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Diastólica
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = context.getString(R.string.TextoPresionDiastolica) + ":",
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "$diastolica mmHg",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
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