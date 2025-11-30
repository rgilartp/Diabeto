package com.sigmotoa.diabeto.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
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

@Composable
fun InfoScreen(navController: NavHostController) {
    val context = LocalContext.current

    // Animaciones
    val infiniteTransition = rememberInfiniteTransition(label = "animations")

    val waveOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(6000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave"
    )

    val betoScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    val sparkle by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sparkle"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo con gradiente dinámico
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF667EEA),
                            Color(0xFF764BA2),
                            Color(0xFFF093FB)
                        )
                    )
                )
        )

        // Imagen de fondo con más visibilidad
        Image(
            painter = painterResource(id = R.drawable.ic_beto_info),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.25f
        )

        // Ondas decorativas
        for (i in 0..2) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .offset(y = (100 + i * 50).dp)
                    .scale(1f + (kotlin.math.sin(Math.toRadians((waveOffset + i * 120).toDouble())).toFloat() * 0.1f))
                    .background(
                        Color.White.copy(alpha = 0.05f),
                        RoundedCornerShape(100.dp)
                    )
            )
        }

        // Partículas flotantes
        Box(modifier = Modifier.offset(x = 30.dp, y = 50.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 150.dp, y = 50.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 270.dp, y = 50.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 30.dp, y = 250.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 150.dp, y = 250.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 270.dp, y = 250.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 30.dp, y = 450.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 150.dp, y = 450.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))
        Box(modifier = Modifier.offset(x = 270.dp, y = 450.dp).size(8.dp).scale(sparkle)
            .background(Color.White.copy(alpha = 0.4f), CircleShape))

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Beto con animación de escala suave
            Box(
                modifier = Modifier.size(240.dp),
                contentAlignment = Alignment.Center
            ) {
                // Sombra suave
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .offset(y = 15.dp)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.25f),
                                    Color.Transparent
                                )
                            ),
                            CircleShape
                        )
                )

                // Beto principal
                Surface(
                    modifier = Modifier
                        .size(220.dp)
                        .scale(betoScale),
                    shape = CircleShape,
                    color = Color.White,
                    shadowElevation = 30.dp
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_beto_info),
                        contentDescription = "Beto",
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                // Destellos alrededor
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .offset(
                            x = (110 * kotlin.math.cos(Math.toRadians(waveOffset.toDouble()))).dp,
                            y = (110 * kotlin.math.sin(Math.toRadians(waveOffset.toDouble()))).dp
                        )
                        .scale(sparkle)
                        .background(Color.White.copy(alpha = 0.7f), CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .offset(
                            x = (110 * kotlin.math.cos(Math.toRadians(waveOffset.toDouble() + 90))).dp,
                            y = (110 * kotlin.math.sin(Math.toRadians(waveOffset.toDouble() + 90))).dp
                        )
                        .scale(sparkle)
                        .background(Color.White.copy(alpha = 0.7f), CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .offset(
                            x = (110 * kotlin.math.cos(Math.toRadians(waveOffset.toDouble() + 180))).dp,
                            y = (110 * kotlin.math.sin(Math.toRadians(waveOffset.toDouble() + 180))).dp
                        )
                        .scale(sparkle)
                        .background(Color.White.copy(alpha = 0.7f), CircleShape)
                )
                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .offset(
                            x = (110 * kotlin.math.cos(Math.toRadians(waveOffset.toDouble() + 270))).dp,
                            y = (110 * kotlin.math.sin(Math.toRadians(waveOffset.toDouble() + 270))).dp
                        )
                        .scale(sparkle)
                        .background(Color.White.copy(alpha = 0.7f), CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Textos con diseño limpio
            Text(
                context.getString(R.string.HolaBeto),
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.Black,
                    fontSize = 38.sp,
                    letterSpacing = (-0.5).sp
                ),
                textAlign = TextAlign.Center,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                context.getString(R.string.TextoIntroduccion),
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 17.sp,
                    lineHeight = 26.sp,
                    fontWeight = FontWeight.Medium
                ),
                textAlign = TextAlign.Center,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(modifier = Modifier.height(28.dp))

            // Botones con diseño moderno
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Botón principal
                Button(
                    onClick = {
                        AudioManager.playButtonSound(context)
                        navController.navigate("menu")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    shape = RoundedCornerShape(32.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 12.dp,
                        pressedElevation = 6.dp
                    )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = context.getString(R.string.BotonMiniJuegos),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 19.sp,
                                letterSpacing = 0.5.sp
                            ),
                            color = Color(0xFF667EEA)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "🎮",
                            style = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp)
                        )
                    }
                }

                // Botón secundario
                OutlinedButton(
                    onClick = {
                        AudioManager.playButtonSound(context)
                        navController.navigate("creditos")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    shape = RoundedCornerShape(32.dp),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        width = 2.5.dp,
                        brush = Brush.linearGradient(
                            colors = listOf(Color.White, Color.White.copy(alpha = 0.7f))
                        )
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.15f)
                    )
                ) {
                    Text(
                        text = context.getString(R.string.BotonCreditos),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp,
                            letterSpacing = 0.5.sp
                        ),
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}