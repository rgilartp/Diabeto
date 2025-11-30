package com.sigmotoa.diabeto.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sigmotoa.diabeto.components.FloatingInfoButton
import com.sigmotoa.diabeto.components.MuteButton
import com.sigmotoa.diabeto.screens.*
import com.sigmotoa.diabeto.screens.info.*

@Composable
fun NavigationGraph() {
    val navController = rememberNavController()

    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(navController = navController, startDestination = "info") {
            composable("info") { InfoScreen(navController) }
            composable("creditos") { CreditosScreen(navController) }
            composable("menu") { MenuScreen(navController) }

            composable("info_hospital") { InfoHospitalScreen(navController) }
            composable("info_tension") { InfoTensionScreen(navController) }
            composable("info_glucosa") { InfoGlucosaScreen(navController) }
            composable("info_plato") { InfoPlatoScreen(navController) }
            composable("info_movimiento") { InfoMovimientoScreen(navController) }

            composable("tension") { TensionGameScreen(navController) }
            composable(route = "glucosa") {GlucosaGameScreen(navController) }
            composable("plato") { PlatoSaludableScreen(navController) }
            composable("movimiento") { MovimientoGameScreen(navController) }

            composable("resultado_tension/{sistolica}/{diastolica}") { backStackEntry ->
                val sistolica = backStackEntry.arguments?.getString("sistolica")?.toIntOrNull() ?: 100
                val diastolica = backStackEntry.arguments?.getString("diastolica")?.toIntOrNull() ?: 70
                ResultadoTensionScreen(navController, sistolica, diastolica)
            }
            composable("resultado_glucosa/{valor}") { backStackEntry ->
                val valor = backStackEntry.arguments?.getString("valor")?.toInt() ?: 0
                ResultadoGlucosaScreen(navController = navController, glucosaValue = valor)
            }
            composable("resultado_plato/{errores}") { backStackEntry ->
                val errores = backStackEntry.arguments?.getString("errores")?.toIntOrNull() ?: 0
                ResultadoPlatoScreen(navController, errores)
            }
            composable("resultado_movimiento/{goles}") { backStackEntry ->
                val goles = backStackEntry.arguments?.getString("goles")?.toIntOrNull() ?: 0
                ResultadoMovimientoScreen(navController, goles)
            }
        }

        FloatingInfoButton(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )

        // Botón de Mute en la esquina superior IZQUIERDA
        MuteButton(
            modifier = Modifier
                .align(Alignment.TopStart)  // ← Cambiado de TopEnd a TopStart
                .padding(16.dp)
        )
    }
}