package com.example.meucartaodevisitasdigitalsegundafase.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.meucartaodevisitasdigitalsegundafase.ui.screens.ProfileScreen
import com.example.meucartaodevisitasdigitalsegundafase.ui.screens.ProjectDetailScreen
import com.example.meucartaodevisitasdigitalsegundafase.ui.screens.ProjectListScreen

object Routes {
    const val PROFILE = "profile"
    const val PROJECT_LIST = "project_list"
    const val PROJECT_DETAIL = "project_detail"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.PROFILE
    ) {
        composable(Routes.PROFILE) {
            ProfileScreen(
                onNavigateToProjects = {
                    navController.navigate(Routes.PROJECT_LIST)
                }
            )
        }
        composable(Routes.PROJECT_LIST) { backStackEntry ->
            ProjectListScreen(navController = navController
            )
        }
        composable(
            route = "${Routes.PROJECT_DETAIL}/{projectId}",
            arguments = listOf(navArgument("projectId") { type = NavType.IntType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getInt("projectId")
            ProjectDetailScreen(navController = navController, projectId = projectId)
        }
    }
}