package com.bugmuxi.demumu.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bugmuxi.demumu.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MainUiState(
    val isInitialized: Boolean = false,
    val userName: String = "",
    val emergencyContacts: List<String> = emptyList(),
    val hasCheckedInToday: Boolean = false,
    val lastCheckInDate: String? = null,
    val consecutiveDays: Int = 0,
    val daysNotCheckedIn: Int = 0
)

class MainViewModel(private val repository: UserRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            val hasUserInfo = repository.hasUserInfo()
            if (hasUserInfo) {
                val userInfo = repository.getUserInfo()
                val hasCheckedIn = repository.hasCheckedInToday()
                val latestCheckIn = repository.getLatestCheckIn()
                val consecutiveDays = repository.getConsecutiveDays()
                val daysNotCheckedIn = repository.getLastCheckInDaysAgo()

                val dateFormat = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                val lastCheckInDate = latestCheckIn?.let { dateFormat.format(java.util.Date(it.timestamp)) }

                _uiState.value = MainUiState(
                    isInitialized = true,
                    userName = userInfo?.name ?: "",
                    emergencyContacts = userInfo?.emergencyContacts ?: emptyList(),
                    hasCheckedInToday = hasCheckedIn,
                    lastCheckInDate = lastCheckInDate,
                    consecutiveDays = consecutiveDays,
                    daysNotCheckedIn = daysNotCheckedIn
                )
            } else {
                _uiState.value = MainUiState(isInitialized = false)
            }
        }
    }

    fun checkIn() {
        viewModelScope.launch {
            repository.checkIn()
            loadUserData()
        }
    }

    fun refresh() {
        loadUserData()
    }
}

