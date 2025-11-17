package com.example.meucartaodevisitasdigitalsegundafase.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class ProjectViewModel(private val repository: ProjectRepository) : ViewModel() {

    private val _projects = MutableStateFlow<List<Project>>(emptyList())
    val projects: StateFlow<List<Project>> = _projects.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()


    init {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.refreshProjects("ginetonm") // busca da API e salva no DB
                repository.projects.collect {
                    _projects.value = it // atualiza a UI conforme DB muda
                }
            } catch (e: Exception) {
                // log de erro
            } finally {
                _isLoading.value = false
            }
        }
    }
}


