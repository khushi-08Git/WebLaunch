package com.example.weblaunch.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weblaunch.data.repository.UrlRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: UrlRepository
) : ViewModel() {

    private val _lastOpenedUrl = MutableStateFlow("")
    val lastOpenedUrl: StateFlow<String> = _lastOpenedUrl

    fun onUrlOpened(url: String) {
        _lastOpenedUrl.value = url
        viewModelScope.launch {
            repository.insertUrl(url)
        }
    }

    fun clearLastUrl() {
        _lastOpenedUrl.value = ""
    }
}