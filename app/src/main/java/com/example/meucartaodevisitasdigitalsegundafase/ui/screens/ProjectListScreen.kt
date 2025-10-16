package com.example.meucartaodevisitasdigitalsegundafase.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.meucartaodevisitasdigitalsegundafase.model.ProjectRepository
import com.example.meucartaodevisitasdigitalsegundafase.ui.components.ProjectCard
@Composable
fun ProjectListScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Meus Projetos",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(bottom = 16.dp)) {
            Text(text = "Voltar")
        }

        LazyColumn (
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(ProjectRepository.projects) { project ->
                ProjectCard(project = project) {
                    navController.navigate("project_detail/${project.id}")
                }
            }
        }
    }
}