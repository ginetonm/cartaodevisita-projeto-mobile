package com.example.meucartaodevisitasdigitalsegundafase.model

import retrofit2.http.GET
import retrofit2.http.Path

interface GithubApiService {
    @GET("users/{user}/repos")
    suspend fun getRepos(@Path("user") user: String): List<Project>
}
