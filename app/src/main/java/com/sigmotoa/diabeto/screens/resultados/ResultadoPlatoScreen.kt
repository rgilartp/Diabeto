package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.providers.StringProvider
import com.sigmotoa.diabeto.constants.AppStrings

@Composable
fun ResultadoPlatoScreen(navController: NavHostController, errores: Int) {
    val context = LocalContext.current
    val strings = StringProvider(context)
    val mensaje = when {
        errores > 3 -> strings.getString(AppStrings.PLATO_MAL)
        errores > 0 -> strings.getString(AppStrings.PLATO_CASI)
        else -> strings.getString(AppStrings.PLATO_BIEN)
    }

    val imagen = when {
        errores > 3 -> R.drawable.ic_resultado_plato_mal
        errores > 0 -> R.drawable.ic_resultado_plato_casi
        else -> R.drawable.ic_resultado_plato_bien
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
            Text("Errores: $errores")
            Spacer(modifier = Modifier.height(32.dp))
            Button(onClick = { navController.navigate("menu") }) {
                Text(strings.getString(AppStrings.BOTON_INICIO))
            }
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = { navController.navigate("plato") }) {
                Text(strings.getString(AppStrings.BOTON_INTENTAR))
            }
        }
    }
}
