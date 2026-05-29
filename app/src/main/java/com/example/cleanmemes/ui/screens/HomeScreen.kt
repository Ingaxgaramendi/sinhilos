package com.example.cleanmemes.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.cleanmemes.data.local.MemeEntity
import com.example.cleanmemes.data.repository.MemeRepository
import com.example.cleanmemes.ui.components.MemeCard
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(repository: MemeRepository) {
    // CoroutineScope vinculado al ciclo de vida de este Composable
    val scope = rememberCoroutineScope()
    
    // Estados de la UI
    var currentMemeTitle by remember { mutableStateOf("Presiona para cargar") }
    var currentMemeUrl by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    // Observar favoritos desde Room usando Flow (se actualiza solo)
    val favoriteMemes by repository.getFavorites().collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "MemeThreads - Versión LIMPIA",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botón Cargar Meme (Sin Threads manuales)
        Button(
            onClick = {
                scope.launch {
                    isLoading = true
                    repository.getRandomMeme()
                        .onSuccess { response ->
                            currentMemeTitle = response.title
                            currentMemeUrl = response.url
                        }
                        .onFailure {
                            currentMemeTitle = "Error de conexión"
                        }
                    isLoading = false
                }
            },
            enabled = !isLoading
        ) {
            Text(if (isLoading) "Cargando..." else "Cargar Meme")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar Meme Actual
        if (currentMemeUrl.isNotEmpty()) {
            MemeCard(
                title = currentMemeTitle,
                imageUrl = currentMemeUrl,
                onSaveClick = {
                    scope.launch {
                        val newMeme = MemeEntity(title = currentMemeTitle, url = currentMemeUrl)
                        repository.saveFavorite(newMeme)
                        // No necesitamos recargar la lista manualmente, el Flow lo hace solo
                    }
                }
            )
        } else {
            Text(currentMemeTitle)
        }

        Divider(modifier = Modifier.padding(vertical = 16.dp))

        Text(
            text = "Mis Favoritos",
            style = MaterialTheme.typography.titleLarge
        )

        // Lista de Favoritos (Reactiva)
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(favoriteMemes) { meme ->
                MemeCard(title = meme.title, imageUrl = meme.url)
            }
        }
    }
}
