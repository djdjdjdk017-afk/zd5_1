package com.example.itspecialtiescatalog.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.itspecialtiescatalog.data.SpecialtyRepository
import com.example.itspecialtiescatalog.screens.ListScreen
import com.example.itspecialtiescatalog.screens.DetailScreen

@Composable
fun AppNavGraph(
    isDarkTheme: Boolean,
    onThemeChange: () -> Unit
) {
    val navController = rememberNavController()
    val specialties = SpecialtyRepository.specialties

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            ListScreen(
                specialties = specialties,
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange,
                onSpecialtyClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        composable(
            route = "detail/{id}",
            arguments = listOf(
                navArgument("id") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id")
            val specialty = specialties.find { it.id == id }
            if (specialty != null) {
                DetailScreen(
                    specialty = specialty,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}