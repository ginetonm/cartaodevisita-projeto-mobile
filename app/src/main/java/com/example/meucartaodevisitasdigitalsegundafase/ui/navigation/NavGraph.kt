package com.example.meucartaodevisitasdigitalsegundafase.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.meucartaodevisitasdigitalsegundafase.model.ProjectViewModel
import com.example.meucartaodevisitasdigitalsegundafase.ui.screens.ProjectDetailScreen
import com.example.meucartaodevisitasdigitalsegundafase.ui.screens.ProjectListScreen
import com.example.meucartaodevisitasdigitalsegundafase.ui.screens.ProfileScreen

@Composable
fun NavGraph(viewModel: ProjectViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "profile") {

        composable("profile") {
            ProfileScreen {
                navController.navigate("projects")
            }
        }

        composable("projects") {
            ProjectListScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = "project_detail/{projectId}",
            arguments = listOf(navArgument("projectId") { type = NavType.IntType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getInt("projectId")
            if (projectId != null) {
                ProjectDetailScreen(viewModel = viewModel, navController = navController, projectId = projectId)
            }
        }

    }
}
