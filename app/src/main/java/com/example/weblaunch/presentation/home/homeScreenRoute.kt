package com.example.weblaunch.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun HomeScreenRoute(
    onOpenClick: (String) -> Unit,
    onHistoryClick: () -> Unit
) {
    val viewModel: HomeViewModel = hiltViewModel()
    val lastUrl by viewModel.lastOpenedUrl.collectAsState()

    HomeScreen(
        initialUrl = lastUrl,
        onOpenClick = { url ->
            viewModel.onUrlOpened(url)
            onOpenClick(url)
        },
        onHistoryClick = onHistoryClick
    )
}