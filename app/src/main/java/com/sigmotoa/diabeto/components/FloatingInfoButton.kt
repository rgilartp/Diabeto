package com.sigmotoa.diabeto.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import audio.AudioManager
import com.sigmotoa.diabeto.R

@Composable
fun FloatingInfoButton(modifier: Modifier = Modifier) {
    var mostrarDialogo by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Box(modifier = modifier) {

        // ---------- BOTÓN ----------
        FloatingActionButton(
            onClick = {
                AudioManager.playMagicSound(context) // ← AGREGAR ESTA LÍNEA
                mostrarDialogo = true
            }
        ) {
            Text("💡", style = MaterialTheme.typography.headlineMedium)
        }

        // ---------- DIÁLOGO ----------
        if (mostrarDialogo) {
            Dialog(onDismissRequest = { mostrarDialogo = false }) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.8f)
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    // ---------- FONDO + CONTENIDO ----------
                    Box(modifier = Modifier.fillMaxSize()) {

                        // ----- IMAGEN DE FONDO -----
                        Image(
                            painter = painterResource(id = R.drawable.ic_fondo_info),
                            contentDescription = "Fondo datos curiosos",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop,
                            alpha = 0.25f
                        )

                        // ----- CONTENIDO ENCIMA -----
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            // TÍTULO
                            Text(
                                context.getString(R.string.TituloDatoCurioso),
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(16.dp))
                            Divider()
                            Spacer(modifier = Modifier.height(16.dp))

                            // CONTENIDO SCROLLEABLE
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // ---- DATO 1 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso1),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 2 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso2),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 3 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso3),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 4 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso4),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 5 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso5),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 6 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso6),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 7 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso7),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 8 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso8),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 9 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso9),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                                // ---- DATO 10 ----
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.9f)
                                    )
                                ) {
                                    Text(
                                        context.getString(R.string.DatoCurioso10),
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }

                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // BOTÓN CERRAR
                            Button(
                                onClick = { mostrarDialogo = false },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(context.getString(R.string.BotonVolver))
                            }
                        }
                    }
                }
            }
        }
    }
}