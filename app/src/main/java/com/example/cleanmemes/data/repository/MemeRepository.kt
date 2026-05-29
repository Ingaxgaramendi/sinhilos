package com.example.cleanmemes.data.repository

import com.example.cleanmemes.data.local.MemeDao
import com.example.cleanmemes.data.local.MemeEntity
import com.example.cleanmemes.data.remote.MemeApi
import com.example.cleanmemes.data.remote.MemeResponse
import kotlinx.coroutines.flow.Flow

class MemeRepository(
    private val api: MemeApi,
    private val dao: MemeDao
) {
    // Retrofit suspend function: No necesita Thread { } manual
    suspend fun getRandomMeme(): Result<MemeResponse> {
        return try {
            val response = api.getRandomMeme()
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // Room suspend function: Room maneja el cambio a hilo de E/S automáticamente
    suspend fun saveFavorite(meme: MemeEntity) {
        dao.insertMeme(meme)
    }

    // Room Flow: Emite actualizaciones automáticamente cuando la DB cambia
    fun getFavorites(): Flow<List<MemeEntity>> {
        return dao.getAllMemes()
    }
}
