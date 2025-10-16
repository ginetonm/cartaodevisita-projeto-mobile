package com.example.meucartaodevisitasdigitalsegundafase.model

object ProjectRepository {

    val projects = listOf(
        Project(
            id = 1,
            name = "Meu Cartão de Visitas Digital",
            description = "Aplicativo Android que exibe um cartão de visitas digital estilizado usando Jetpack Compose."
        ),
        Project(
            id = 2,
            name = "Sistema de Música para DJ",
            description = "Plataforma com autenticação JWT, controle de playlists e integração com API externa."
        ),
        Project(
            id = 3,
            name = "Portfólio Web Pessoal",
            description = "Site com design responsivo para mostrar meus projetos e links profissionais."
        ),
        Project(
            id = 4,
            name = "App de Controle Financeiro",
            description = "Aplicativo mobile para registrar despesas e gerar relatórios em tempo real."
        ),
        Project(
            id = 5,
            name = "API de Gerenciamento de Tarefas",
            description = "API REST em Kotlin com banco de dados e documentação via Swagger."
        )
    )
}