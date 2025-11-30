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
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R

@Composable
fun ResultadoMovimientoScreen(navController: NavHostController, goles: Int) {
    val context = LocalContext.current
    val mensaje = when {
        goles < 30 -> context.getString(R.string.TextoMuyPocosGoles)
        goles < 35 -> context.getString(R.string.TextoBuenosGoles)
        else -> context.getString(R.string.TextoMuyBuenosGoles)
    }

    val imagen = when {
        goles < 30 -> R.drawable.ic_resultado_movimiento_mal
        goles < 35 -> R.drawable.ic_resultado_movimiento_bien
        else -> R.drawable.ic_resultado_movimiento_increible
    }

    // Reproducir sonido según el resultado
    LaunchedEffect(Unit) {
        when {
            goles >= 35 -> AudioManager.playGolSound(context)  // Mejor resultado = gol
            goles >= 30 -> AudioManager.playMagicSound(context)  // Bueno
            else -> AudioManager.playBadSound(context)  // Malo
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
            Text(
                text = mensaje,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = context.getString(R.string.TituloGoles) + goles,
                style = MaterialTheme.typography.displaySmall
            )
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { navController.navigate("menu") }) {
                Text(text =context.getString(R.string.BotonInicio) )
            }
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = { navController.navigate("movimiento") }) {
                Text(text = context.getString(R.string.BotonIntentaloNuevamente))
            }
        }
    }
}