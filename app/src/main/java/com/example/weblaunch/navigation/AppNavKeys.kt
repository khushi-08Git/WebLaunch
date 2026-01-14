package com.example.weblaunch.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface AppNavKey : NavKey {

    @Serializable
    data object Home : AppNavKey

    @Serializable
    data class WebView(
        val url: String,
        val clearOnClose: Boolean = false
    ) : AppNavKey

    @Serializable
    data object History : AppNavKey
}