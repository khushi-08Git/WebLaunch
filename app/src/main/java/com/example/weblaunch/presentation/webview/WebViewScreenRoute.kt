package com.example.weblaunch.presentation.webview

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun WebViewScreenRoute(
    initialurl: String,
    onBackClick: () -> Unit,
    onCloseClick: () -> Unit
) {
    val viewModel: WebViewViewModel = hiltViewModel()

    WebViewScreen(
        intialUrl = initialurl,
        onBackClick = onBackClick,
        onCloseClick = {
            viewModel.reset()
            onCloseClick()
        },
        onUrlChanged = {
            viewModel.onUrlChanged(it)
        }
    )
}