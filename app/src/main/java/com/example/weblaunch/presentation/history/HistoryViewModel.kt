package com.example.weblaunch.presentation.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weblaunch.data.local.UrlEntity
import com.example.weblaunch.data.repository.UrlRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val repository: UrlRepository
) : ViewModel() {

    val urlHistory: StateFlow<List<UrlEntity>> =
        repository.getAllUrls()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun clearHistory() {
        viewModelScope.launch {
            repository.deleteAllUrls()
        }
    }
}