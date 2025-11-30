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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sigmotoa.diabeto.R

@Composable
fun MenuScreen(navController: NavHostController) {
    val context = LocalContext.current

    // Animaciones
    val infiniteTransition = rememberInfiniteTransition(label = "animations")

    val betoScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "beto_scale"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo original con más opacidad
        Image(
            painter = painterResource(id = R.drawable.ic_beto_menu),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.12f
        )

        // Círculos decorativos flotantes sobre el fondo
        Box(
            modifier = Modifier
                .offset(x = 50.dp, y = 120.dp)
                .size(120.dp)
                .scale(betoScale * 0.8f)
                .background(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                    CircleShape
                )
        )

        Box(
            modifier = Modifier
                .offset(x = 280.dp, y = 450.dp)
                .size(90.dp)
                .scale(betoScale)
                .background(
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.12f),
                    CircleShape
                )
        )

        Box(
            modifier = Modifier
                .offset(x = 300.dp, y = 180.dp)
                .size(70.dp)
                .scale(1.2f - betoScale * 0.2f)
                .background(
                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.15f),
                    CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(20.dp))

            // Header con Beto IGUAL que InfoScreen
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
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

                    // Beto principal con fondo blanco
                    Surface(
                        modifier = Modifier
                            .size(220.dp)
                            .scale(betoScale),
                        shape = CircleShape,
                        color = Color.White,
                        shadowElevation = 30.dp
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_beto_menu),
                            contentDescription = "Beto",
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    context.getString(R.string.BotonMiniJuegos),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.5.sp
                    ),
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f)
                ) {
                    Text(
                        text = context.getString(R.string.DondeIr),
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // BOTONES MÁS JUNTOS
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Botón Hospital - SIMÉTRICO
                GameCardEnhanced(
                    icon = R.drawable.ic_hospital,
                    title = context.getString(R.string.BotonHospital),
                    gradientColors = listOf(
                        Color(0xFFEF4444),
                        Color(0xFFDC2626)
                    ),
                    delay = 0,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { navController.navigate("info_hospital") }
                )

                // Botón Parque - SIMÉTRICO
                GameCardEnhanced(
                    icon = R.drawable.ic_parque,
                    title = context.getString(R.string.BotonParque),
                    gradientColors = listOf(
                        Color(0xFF10B981),
                        Color(0xFF059669)
                    ),
                    delay = 150,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { navController.navigate("info_movimiento") }
                )

                // Botón Restaurante - SIMÉTRICO
                GameCardEnhanced(
                    icon = R.drawable.ic_restaurante,
                    title = context.getString(R.string.BotonRestaurante),
                    gradientColors = listOf(
                        Color(0xFFF59E0B),
                        Color(0xFFD97706)
                    ),
                    delay = 300,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { navController.navigate("info_plato") }
                )
            }
        }
    }
}

@Composable
fun GameCardEnhanced(
    icon: Int,
    title: String,
    gradientColors: List<Color>,
    delay: Int,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.92f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "card_scale"
    )

    val infiniteTransition = rememberInfiniteTransition(label = "card_glow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing, delayMillis = delay),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )

    Box(
        modifier = modifier.scale(scale)
    ) {
        // Glow effect
        Surface(
            modifier = Modifier
                .matchParentSize()
                .offset(y = 4.dp),
            shape = RoundedCornerShape(28.dp),
            color = gradientColors[0].copy(alpha = glowAlpha * 0.5f)
        ) {}

        // Card principal
        Card(
            onClick = {
                isPressed = true
                onClick()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp),
            shape = RoundedCornerShape(28.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.Transparent
            )
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(gradientColors)
                    )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Imagen en círculo igual que Beto
                    Surface(
                        modifier = Modifier.size(78.dp),
                        shape = CircleShape,
                        color = Color.White,
                        shadowElevation = 8.dp
                    ) {
                        Image(
                            painter = painterResource(id = icon),
                            contentDescription = title,
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            letterSpacing = 0.5.sp
                        ),
                        color = Color.White,
                        modifier = Modifier.weight(1f)
                    )

                    // Flecha
                    Box(
                        modifier = Modifier.size(44.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.3f),
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "▶",
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontSize = 20.sp
                                    ),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}