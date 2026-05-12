package com.shelbyg2.cineflix

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.shelbyg2.cineflix.navigation.CineflixNavigation
import com.shelbyg2.cineflix.ui.theme.CineFlixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        try {
            setContent {
                CineFlixTheme {
                    val navController = rememberNavController()
                    CineflixNavigation(
                        navController = navController,
                        context = this@MainActivity
                    )
                }
            }
        } catch (e: Exception) {
            Log.e("MainActivity", "Error during composition", e)
            throw e
        }
    }
}