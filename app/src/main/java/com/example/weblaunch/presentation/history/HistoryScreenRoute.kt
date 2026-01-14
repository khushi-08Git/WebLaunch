package com.example.weblaunch.presentation.history

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun HistoryScreenRoute(
    onBackClick: () -> Unit
) {
    val viewModel: HistoryViewModel = hiltViewModel()
    val historyList by viewModel.urlHistory.collectAsState()

    HistoryScreen(
        historyList = historyList,
        onBackClick = onBackClick,
        onUploadClick = {
            // API upload will be added next
        },
        onDeleteClick = {
            viewModel.clearHistory()
        }
    )
}