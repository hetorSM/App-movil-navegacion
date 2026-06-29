package com.example.multicompous.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigation_statement_task_7.screen.ExitPantalla
import com.example.navigation_statement_task_7.screen.MainPantalla
import com.example.navigation_statement_task_7.screen.SegundaPantalla
import com.example.navigation_statement_task_7.screen.SummaryPantalla

val ventana1 = "pantalla1"
val ventana2 = "pantalla2"
val ventana3 = "summary"
val ventana4 = "exit"

@Composable
fun NavegationController() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ventana1) {
        composable(ventana1) { MainPantalla(navController) }
        composable(ventana2) { SegundaPantalla(navController) }
        composable("$ventana3/{name}/{email}/{category}") {
            val name = it.arguments?.getString("name") ?: ""
            val email = it.arguments?.getString("email") ?: ""
            val category = it.arguments?.getString("category") ?: ""
            SummaryPantalla(navController, name, email, category)
        }
        composable(ventana4) { ExitPantalla(navController) }
    }
}