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
            composable("glucosa") { GlucosaGameScreen(navController) }
            composable("plato") { PlatoSaludableScreen(navController) }
            composable("movimiento") { MovimientoGameScreen(navController) }

            composable("resultado_tension/{resultado}") { backStackEntry ->
                val resultado = backStackEntry.arguments?.getString("resultado") ?: "normal"
                ResultadoTensionScreen(navController, resultado)
            }
            composable("resultado_glucosa/{nivel}/{glucosaValue}") { backStackEntry ->
                val nivel = backStackEntry.arguments?.getString("nivel") ?: "normal"
                val glucosaValue = backStackEntry.arguments?.getString("glucosaValue")?.toIntOrNull() ?: 100
                ResultadoGlucosaScreen(navController, nivel, glucosaValue)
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
    }
}