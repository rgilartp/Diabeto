package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.sigmotoa.diabeto.R
import com.sigmotoa.diabeto.constants.AppStrings
import com.sigmotoa.diabeto.providers.StringProvider

@Composable
fun CreditosScreen(navController: NavHostController) {
    val context = LocalContext.current
    val strings = StringProvider(context)

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.ic_beto_info),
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = strings.getString(AppStrings.CREDITOS_TITULO),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.getString(AppStrings.CREDITOS_DESARROLLADORES),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(context.getString(R.string.NombreJulianDEV))
            Text(context.getString(R.string.NombreDayannaDEV))
            Text(context.getString(R.string.NombreRodolfoDEV))
            Text(context.getString(R.string.NombreCatalinaDEV))

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.getString(AppStrings.CREDITOS_ASOCIADOS),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(context.getString(R.string.NombreFabiolaTEC))
            Text(context.getString(R.string.NombreMatiasTEC))
            Text(context.getString(R.string.NombreMariaTEC))
            Text(context.getString(R.string.NombreNataliaTEC))
            Text(context.getString(R.string.NombreDavidTEC))

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.getString(AppStrings.CREDITOS_CONSULTORES),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(context.getString(R.string.NombreAlyssaFL))
            Text(context.getString(R.string.NombreAdrianaFL))
            Text(context.getString(R.string.NombreAnnaFL))
            Text(context.getString(R.string.NombreLeeFL))

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.getString(AppStrings.CREDITOS_TUTORES),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(context.getString(R.string.NombreSergioCOL))
            Text(context.getString(R.string.NombreNancyTEC))
            Text(context.getString(R.string.NombreMariaFL))

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver")
            }
        }
    }
}
