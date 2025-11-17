package com.example.meucartaodevisitasdigitalsegundafase.model

import kotlinx.coroutines.flow.Flow

class ProjectRepository(
    private val dao: ProjectDao,
    private val api: GithubApiService
) {
    val projects: Flow<List<Project>> = dao.getAllProjects()

    suspend fun refreshProjects(username: String) {
        val projectsFromApi = api.getRepos(username)
        dao.insertAll(projectsFromApi)
    }
}
