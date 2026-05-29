package com.example.cleanmemes.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MemeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMeme(meme: MemeEntity)

    // Usar Flow permite que la UI se actualice automáticamente cuando cambian los datos
    @Query("SELECT * FROM memes ORDER BY id DESC")
    fun getAllMemes(): Flow<List<MemeEntity>>
}
