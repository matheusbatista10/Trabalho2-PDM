package com.example.healthimcapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.healthimcapp.ui.HomeScreen
import com.example.healthimcapp.ui.HistoricoScreen
import com.example.healthimcapp.ui.InfoScreen
import com.example.healthimcapp.viewmodel.HealthViewModel

@Composable
fun AppNav() {
    val navController = rememberNavController()
    // Usando a Factory para instanciar o ViewModel com a dependência do DAO
    val viewModel: HealthViewModel = viewModel(factory = HealthViewModel.Factory)

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onGoHistorico = {
                    navController.navigate("historico")
                },
                onGoInfo = {
                    navController.navigate("info")
                }
            )
        }

        composable("historico") {
            HistoricoScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable("info") {
            InfoScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
