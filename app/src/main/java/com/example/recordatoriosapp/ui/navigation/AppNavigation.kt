package com.example.recordatoriosapp.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recordatoriosapp.PantallaRecordatorios
import com.example.recordatoriosapp.ui.screens.PantallaCrearRecordatorio
import com.example.recordatoriosapp.ui.viewmodel.RecordatorioViewModel

@Composable
fun AppNavigation(viewModel: RecordatorioViewModel) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "listado"
    ) {

        composable("listado") {
            PantallaRecordatorios(
                viewModel = viewModel,
                onCrearClick = {
                    navController.navigate("crear")
                }
            )
        }

        composable("crear") {
            PantallaCrearRecordatorio(viewModel)
        }

        composable(
            route = "detalle/{recordatorioId}",
            arguments = listOf(
                navArgument("recordatorioId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val id = backStackEntry.arguments?.getInt("recordatorioId")

            Text("Detalle del recordatorio: $id")
        }
    }
}