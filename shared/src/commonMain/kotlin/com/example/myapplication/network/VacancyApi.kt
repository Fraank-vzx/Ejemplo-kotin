package com.example.myapplication.network

import com.example.myapplication.Model.Vacancy
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class VacancyApi(
    private val client: HttpClient
) {

    suspend fun getVacancies(): List<Vacancy> {

        return client.get(
            "jj-mbackend-production.up.railway.app/vacancies"
        ).body()
    }
}


