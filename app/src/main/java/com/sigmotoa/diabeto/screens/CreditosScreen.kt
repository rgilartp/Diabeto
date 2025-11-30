package com.sigmotoa.diabeto.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.sigmotoa.diabeto.R

@Composable
fun CreditosScreen(navController: NavHostController) {
    val context = LocalContext.current

    Box(modifier = Modifier.fillMaxSize()) {
        // Fondo sin transparencia (alpha = 1f)
        Image(
            painter = painterResource(id = R.drawable.ic_beto_info),
            contentDescription = "Fondo",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 1f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título principal
            Text(
                context.getString(R.string.TituloCreditos),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(32.dp))

            // DESARROLLADORES
            Text(
                context.getString(R.string.TituloDesarrolladores),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))

            PersonCard(
                nombre = context.getString(R.string.NombreJulianDEV),
                correo = context.getString(R.string.CorreoJulianDEV),
                fotoResId = R.drawable.foto_julian
            )
            PersonCard(
                nombre = context.getString(R.string.NombreDayannaDEV),
                correo = context.getString(R.string.CorreoDayannaDEV),
                fotoResId = R.drawable.foto_dayanna
            )
            PersonCard(
                nombre = context.getString(R.string.NombreRodolfoDEV),
                correo = context.getString(R.string.CorreoRodolfoDEV),
                fotoResId = R.drawable.foto_rodolfo
            )
            PersonCard(
                nombre = context.getString(R.string.NombreCatalinaDEV),
                correo = context.getString(R.string.CorreoCatalinaDEV),
                fotoResId = R.drawable.foto_catalina
            )

            Spacer(modifier = Modifier.height(32.dp))

            // ASOCIADOS
            Text(
                context.getString(R.string.TituloAsociados),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))

            PersonCard(
                nombre = context.getString(R.string.NombreFabiolaTEC),
                correo = context.getString(R.string.CorreoFabiolaTEC),
                fotoResId = R.drawable.foto_fabiola
            )
            PersonCard(
                nombre = context.getString(R.string.NombreMatiasTEC),
                correo = context.getString(R.string.CorreoMatiasTEC),
                fotoResId = R.drawable.foto_matias
            )
            PersonCard(
                nombre = context.getString(R.string.NombreMariaTEC),
                correo = context.getString(R.string.CorreoMariaTEC),
                fotoResId = R.drawable.foto_maria
            )
            PersonCard(
                nombre = context.getString(R.string.NombreNataliaTEC),
                correo = context.getString(R.string.CorreoNataliaTEC),
                fotoResId = R.drawable.foto_natalia
            )
            PersonCard(
                nombre = context.getString(R.string.NombreRodigoTEC),
                correo = context.getString(R.string.CorreoRodigoTEC),
                fotoResId = R.drawable.foto_rodrigo
            )
            PersonCard(
                nombre = context.getString(R.string.NombreDanielTEC),
                correo = context.getString(R.string.CorreoDanielTEC),
                fotoResId = R.drawable.foto_daniel
            )
            PersonCard(
                nombre = context.getString(R.string.NombreDavidTEC),
                correo = context.getString(R.string.CorreoDavidTEC),
                fotoResId = R.drawable.foto_david
            )
            PersonCard(
                nombre = context.getString(R.string.NombreManuelTEC),
                correo = context.getString(R.string.CorreoManuelTEC),
                fotoResId = R.drawable.foto_manuel
            )
            PersonCard(
                nombre = context.getString(R.string.NombreIvanTEC),
                correo = context.getString(R.string.CorreoIvanTEC),
                fotoResId = R.drawable.foto_ivan
            )
            PersonCard(
                nombre = context.getString(R.string.NombreOscarTEC),
                correo = context.getString(R.string.CorreoOscarTEC),
                fotoResId = R.drawable.foto_oscar
            )

            Spacer(modifier = Modifier.height(32.dp))

            // CONSULTORES
            Text(
                context.getString(R.string.TituloConsultores),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))

            PersonCard(
                nombre = context.getString(R.string.NombreAlyssaFL),
                correo = context.getString(R.string.CorreoAlyssaFL),
                fotoResId = R.drawable.foto_alyssa
            )
            PersonCard(
                nombre = context.getString(R.string.NombreAdrianaFL),
                correo = context.getString(R.string.CorreoAdrianaFL),
                fotoResId = R.drawable.foto_adriana
            )
            PersonCard(
                nombre = context.getString(R.string.NombreAnnaFL),
                correo = context.getString(R.string.CorreoAnnaFL),
                fotoResId = R.drawable.foto_anna
            )
            PersonCard(
                nombre = context.getString(R.string.NombreLeeFL),
                correo = context.getString(R.string.CorreoLeeFL),
                fotoResId = R.drawable.foto_lee
            )

            Spacer(modifier = Modifier.height(32.dp))

            // TUTORES
            Text(
                context.getString(R.string.TituloTutores),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))

            PersonCard(
                nombre = context.getString(R.string.NombreSergioCOL),
                correo = context.getString(R.string.CorreoSergioCOL),
                fotoResId = R.drawable.foto_sergio
            )
            PersonCard(
                nombre = context.getString(R.string.NombreNancyTEC),
                correo = context.getString(R.string.CorreoNancyTEC),
                fotoResId = R.drawable.foto_nancy
            )
            PersonCard(
                nombre = context.getString(R.string.NombreJoseTEC),
                correo = context.getString(R.string.CorreoJoseTEC),
                fotoResId = R.drawable.foto_jose
            )
            PersonCard(
                nombre = context.getString(R.string.NombreMariaFL),
                correo = context.getString(R.string.CorreoMariaFL),
                fotoResId = R.drawable.foto_mecias
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = context.getString(R.string.BotonVolver))
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun PersonCard(nombre: String, correo: String, fotoResId: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.85f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Foto
            Image(
                painter = painterResource(id = fotoResId),
                contentDescription = nombre,
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Nombre y correo
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = correo,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Black.copy(alpha = 0.7f)
                )
            }
        }
    }
}
