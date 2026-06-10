package com.example.myapplication.Model

import kotlinx.serialization.Serializable

@Serializable
data class Vacancy(
    val id: Int,
    val title: String,
    val company: String,
    val location: String
)