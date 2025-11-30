package com.sigmotoa.diabeto.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.data.AlimentosData
import com.sigmotoa.diabeto.model.Alimento

@Composable
fun PlatoSaludableScreen(navController: NavHostController) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val alimentos: List<Alimento> = AlimentosData.getAlimentos(context)

    var seleccionados by remember { mutableStateOf(setOf<Int>()) }
    var erroresContador by remember { mutableStateOf(0) }
    var saludablesContador by remember { mutableStateOf(0) }

    // Calcular estado del semáforo
    val totalSeleccionados = seleccionados.size
    val porcentajeSaludable = if (totalSeleccionados > 0) {
        (saludablesContador.toFloat() / totalSeleccionados.toFloat())
    } else {
        1f
    }

    // Determinar color y mensaje del semáforo
    val (semaforoColor, semaforoMensaje) = when {
        totalSeleccionados == 0 -> Pair(Color.Gray, context.getString(R.string.TextoSeleccionaAlimentos))
        porcentajeSaludable >= 0.8f && totalSeleccionados >= 4 -> Pair(
            Color(0xFF4CAF50),
            context.getString(R.string.TextoSemaforoVerde)
        )
        porcentajeSaludable >= 0.5f || totalSeleccionados < 4 -> Pair(
            Color(0xFFFFC107),
            context.getString(R.string.TextoSemaforoAmarillo)
        )
        else -> Pair(
            Color(0xFFF44336),
            context.getString(R.string.TextoSemaforoRojo)
        )
    }

    // Animación del color del semáforo
    val animatedColor by animateColorAsState(
        targetValue = semaforoColor,
        label = "semaforo"
    )

    // Animación del progreso
    val animatedProgress by animateFloatAsState(
        targetValue = porcentajeSaludable,
        label = "progress"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo
        Image(
            painter = painterResource(id = R.drawable.ic_beto_plato),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.15f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header con imagen de Beto
            Row(
                modifier = Modifier.fillMaxWidth() .padding(start = 60.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_beto_plato),
                    contentDescription = "Beto Comida",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = context.getString(R.string.TituloPlatoSaludable),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = context.getString(R.string.SubTituloSeleccionaAlimentos),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Advertencia de impostores
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFCDD2)
                )
            ) {
                Text(
                    text = context.getString(R.string.TextoAdvertenciaImpostor),
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(8.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 11.sp,
                    color = Color(0xFFB71C1C)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // SEMÁFORO NUTRICIONAL
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = animatedColor.copy(alpha = 0.2f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Círculo del semáforo
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(animatedColor, CircleShape)
                                .border(2.dp, Color.White, CircleShape)
                        )

                        Spacer(modifier = Modifier.width(12.dp))

                        // Mensaje del semáforo
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = semaforoMensaje,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = context.getString(R.string.TextoAlimentosSeleccionados) + totalSeleccionados,
                                style = MaterialTheme.typography.bodySmall,
                                fontSize = 10.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Barra de progreso
                    LinearProgressIndicator(
                        progress = animatedProgress,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = animatedColor,
                        trackColor = Color.LightGray
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Estadísticas
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Text(
                            text = context.getString(R.string.TextoSaludables) + saludablesContador,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF4CAF50),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = context.getString(R.string.TextoNoSaludables) + erroresContador,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFF44336),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Lista de alimentos
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                items(alimentos) { alimento ->
                    val seleccionado = seleccionados.contains(alimento.id)

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (seleccionado) {
                                if (alimento.esSaludable) {
                                    Color(0xFFE8F5E9) // Verde claro
                                } else {
                                    Color(0xFFFFEBEE) // Rojo claro
                                }
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = if (seleccionado) 4.dp else 1.dp
                        )
                    ) {
                        Button(
                            onClick = {
                                // Feedback háptico diferenciado
                                if (alimento.esSaludable) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove) // Suave
                                } else {
                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress) // Fuerte
                                }

                                AudioManager.playFoodSound(context)

                                if (seleccionado) {
                                    seleccionados = seleccionados - alimento.id
                                    if (alimento.esSaludable) {
                                        saludablesContador--
                                    } else {
                                        erroresContador--
                                    }
                                } else {
                                    seleccionados = seleccionados + alimento.id
                                    if (alimento.esSaludable) {
                                        saludablesContador++
                                    } else {
                                        erroresContador++
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color.Transparent
                            ),
                            contentPadding = PaddingValues(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // Imagen del alimento
                                    Image(
                                        painter = painterResource(id = alimento.imagenResId),
                                        contentDescription = alimento.nombre,
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(RoundedCornerShape(8.dp)),
                                        contentScale = ContentScale.Crop
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))

                                    // Nombre del alimento
                                    Text(
                                        text = alimento.nombre,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal
                                    )
                                }

                                // Indicador de selección
                                if (seleccionado) {
                                    Box(
                                        modifier = Modifier
                                            .size(28.dp)
                                            .background(
                                                if (alimento.esSaludable) Color(0xFF4CAF50) else Color(0xFFF44336),
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "✓",
                                            color = Color.White,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // Botón de ver resultados
            Button(
                onClick = {
                    navController.navigate("resultado_plato/$erroresContador")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = totalSeleccionados >= 3 // Mínimo 3 alimentos
            ) {
                Text(
                    text = context.getString(R.string.BotonVerResultados),
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Botón volver
            TextButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = context.getString(R.string.BotonVolver))
            }
        }
    }
}