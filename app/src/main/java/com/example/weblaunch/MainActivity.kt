package com.example.weblaunch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.NavKey
import com.example.weblaunch.navigation.AppNavGraph
import com.example.weblaunch.navigation.AppNavKey
import com.example.weblaunch.navigation.TopLevelBackStack
import com.example.weblaunch.presentation.home.HomeViewModel
import com.example.weblaunch.ui.theme.WebLaunchTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val topLevelBackStack = TopLevelBackStack<NavKey>(AppNavKey.Home)

            val homeViewModel: HomeViewModel = hiltViewModel()

            WebLaunchTheme {
                AppNavGraph(
                    topLevelBackStack = topLevelBackStack,
                    homeViewModel = homeViewModel
                )
            }
        }
    }
}


