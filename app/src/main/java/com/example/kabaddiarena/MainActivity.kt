package com.example.kabaddiarena

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kabaddiarena.ui.navigation.AppNavigation
import com.example.kabaddiarena.ui.viewmodel.MatchViewModel
import com.example.kabaddiarena.ui.viewmodel.MatchViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Get repository from Application class
        val repository = (application as KabaddiArenaApplication).repository
        val factory = MatchViewModelFactory(repository)
        
        setContent {
            val viewModel: MatchViewModel = viewModel(factory = factory)
            AppNavigation(viewModel = viewModel)
        }
    }
}
