package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.constants.AppStrings
import com.sigmotoa.diabeto.providers.StringProvider

@Composable
fun MenuScreen(navController: NavHostController) {
    val context = LocalContext.current
    val strings = StringProvider(context)

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.ic_beto_menu),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.2f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_beto_menu),
                contentDescription = "Beto",
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = strings.getString(AppStrings.MENU_TITULO),
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "¿A dónde quieres ir?")

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.navigate("info_hospital") },
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_hospital),
                    contentDescription = "Hospital",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(strings.getString(AppStrings.MENU_HOSPITAL))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("info_movimiento") },
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_parque),
                    contentDescription = "Parque",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(strings.getString(AppStrings.MENU_PARQUE))
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("info_plato") },
                modifier = Modifier.fillMaxWidth().height(60.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_restaurante),
                    contentDescription = "Restaurante",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(strings.getString(AppStrings.MENU_RESTAURANTE))
            }
        }
    }
}