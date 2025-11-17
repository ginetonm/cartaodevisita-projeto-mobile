package com.example.meucartaodevisitasdigitalsegundafase.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "projects")
data class Project(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String?,
    val htmlUrl: String
)
