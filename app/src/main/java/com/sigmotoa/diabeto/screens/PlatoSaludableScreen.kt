package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import audio.AudioManager
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.data.AlimentosData
import com.sigmotoa.diabeto.model.Alimento


@Composable
fun PlatoSaludableScreen(navController: NavHostController) {
    val context = LocalContext.current
    val alimentos: List<Alimento> = AlimentosData.getAlimentos(context)

    var seleccionados by remember { mutableStateOf(setOf<Int>()) }
    var erroresContador by remember { mutableStateOf(0) }
    var finalizado by remember { mutableStateOf(false) }

    if (!finalizado) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.ic_beto_plato),
                contentDescription = "Fondo",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alpha = 0.15f
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Image(
                        painter = painterResource(id = R.drawable.ic_beto_plato),
                        contentDescription = "Beto Comida",
                        modifier = Modifier
                            .size(100.dp)
                            .clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = context.getString(R.string.TituloPlatoSaludable),
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = context.getString(R.string.SubTituloSeleccionaAlimentos),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                items(alimentos) { alimento ->
                    val seleccionado = seleccionados.contains(alimento.id)

                    Button(
                        onClick = {
                            AudioManager.playFoodSound(context) //SONIDO
                            if (seleccionado) {
                                seleccionados = seleccionados - alimento.id
                                if (!alimento.esSaludable) {
                                    erroresContador--
                                }
                            } else {
                                seleccionados = seleccionados + alimento.id
                                if (!alimento.esSaludable) {
                                    erroresContador++
                                }
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (seleccionado) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.secondary
                            }
                        )
                    ) {
                        Image(
                            painter = painterResource(id = alimento.imagenResId),
                            contentDescription = alimento.nombre,
                            modifier = Modifier.size(32.dp),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = alimento.nombre)
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            finalizado = true
                            navController.navigate("resultado_plato/$erroresContador")
                        }
                    ) {
                        Text(text = context.getString(R.string.BotonVerResultados))
                    }
                }
            }
        }
    }
}