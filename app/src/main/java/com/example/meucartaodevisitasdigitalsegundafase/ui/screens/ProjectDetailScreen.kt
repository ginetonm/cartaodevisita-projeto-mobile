package com.example.meucartaodevisitasdigitalsegundafase.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.meucartaodevisitasdigitalsegundafase.model.ProjectRepository


@Composable
fun ProjectDetailScreen(navController: NavController,projectId: Int?) {
    val project = ProjectRepository.projects.find { it.id == projectId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (project != null) {
            Text(
                text = "ID do Projeto: ${project.id}",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = project.name,
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = project.description,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 8.dp)
            )
        } else {
            Text(
                text = "Projeto não encontrado.\n(ID recebido: $projectId)",
                style = MaterialTheme.typography.bodyLarge
            )
        }
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text(text = "Voltar")
        }
    }
}