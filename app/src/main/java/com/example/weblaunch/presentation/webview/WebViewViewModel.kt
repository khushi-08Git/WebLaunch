package com.example.weblaunch.presentation.webview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weblaunch.data.repository.UrlRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WebViewViewModel @Inject constructor(
    private val repository: UrlRepository
) : ViewModel() {

    private val _currentUrl = MutableStateFlow("")
    val currentUrl: StateFlow<String> = _currentUrl

    private var lastSavedUrl: String? = null

    fun onUrlChanged(url: String) {
        if (url == lastSavedUrl) return

        lastSavedUrl = url
        _currentUrl.value = url

        viewModelScope.launch {
            repository.insertUrl(url)
        }
    }

    fun reset() {
        _currentUrl.value = ""
        lastSavedUrl = null
    }
}