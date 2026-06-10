package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.Model.Vacancy
import com.example.myapplication.network.VacancyApi
import kotlinx.coroutines.launch

@Composable
fun VacancyScreen() {

    val api = remember { VacancyApi() }

    var vacancies by remember {
        mutableStateOf<List<Vacancy>>(emptyList())
    }

    var loading by remember {
        mutableStateOf(true)
    }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        scope.launch {
            vacancies = api.getVacancies()
            loading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            "Vacantes Disponibles",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(16.dp))

        if (loading) {

            CircularProgressIndicator()

        } else {

            LazyColumn {

                items(vacancies) { vacancy ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(vacancy.title)

                            Text(vacancy.company)

                            Text(vacancy.location)
                        }
                    }
                }
            }
        }
    }
}