package com.example.cleanmemes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.cleanmemes.data.local.MemeDatabase
import com.example.cleanmemes.data.remote.RetrofitInstance
import com.example.cleanmemes.data.repository.MemeRepository
import com.example.cleanmemes.ui.screens.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inicialización simple (Sin DI para mantenerlo didáctico)
        val database = MemeDatabase.getDatabase(this)
        val repository = MemeRepository(RetrofitInstance.api, database.memeDao())

        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    HomeScreen(repository = repository)
                }
            }
        }
    }
}
