package com.example.loneworker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.loneworker.presentation.navigation.NavGraph
import com.example.loneworker.ui.theme.LoneWorkerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoneWorkerTheme {
                MainUi()
            }
        }
    }
}

@Composable
fun MainUi() {
    val navController = rememberNavController()
    NavGraph(
        navController = navController
    )
}


