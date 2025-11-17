package com.example.meucartaodevisitasdigitalsegundafase.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.meucartaodevisitasdigitalsegundafase.model.ProjectViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue


@Composable
fun ProjectDetailScreen(viewModel: ProjectViewModel, navController: NavController, projectId: Int?) {
    val projects by viewModel.projects.collectAsState(initial = emptyList())
    val project = projects.find { it.id == projectId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (project != null) {
            Text(text = "ID do Projeto: ${project.id}", style = MaterialTheme.typography.bodyMedium)
            Text(text = project.name, style = MaterialTheme.typography.headlineSmall)
            Text(text = project.description ?: "", style = MaterialTheme.typography.bodyLarge)
        } else {
            Text(text = "Projeto não encontrado.\n(ID recebido: $projectId)", style = MaterialTheme.typography.bodyLarge)
        }

        Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(top = 24.dp)) {
            Text(text = "Voltar")
        }
    }
}
