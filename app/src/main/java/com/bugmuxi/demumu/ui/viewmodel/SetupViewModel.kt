package com.bugmuxi.demumu.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bugmuxi.demumu.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.regex.Pattern

data class SetupUiState(
    val userName: String = "",
    val emergencyContacts: MutableList<String> = mutableListOf(),
    val errorMessage: String? = null
)

class SetupViewModel(private val repository: UserRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(SetupUiState())
    val uiState: StateFlow<SetupUiState> = _uiState.asStateFlow()

    fun updateUserName(name: String) {
        _uiState.value = _uiState.value.copy(userName = name, errorMessage = null)
    }

    fun addEmergencyContact(email: String) {
        if (isValidEmail(email)) {
            val currentContacts = _uiState.value.emergencyContacts.toMutableList()
            if (!currentContacts.contains(email)) {
                currentContacts.add(email)
                _uiState.value = _uiState.value.copy(
                    emergencyContacts = currentContacts,
                    errorMessage = null
                )
            }
        } else {
            _uiState.value = _uiState.value.copy(errorMessage = "邮箱格式不正确")
        }
    }

    fun removeEmergencyContact(email: String) {
        val currentContacts = _uiState.value.emergencyContacts.toMutableList()
        currentContacts.remove(email)
        _uiState.value = _uiState.value.copy(emergencyContacts = currentContacts)
    }

    fun saveUserInfo(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val state = _uiState.value
            if (state.userName.isBlank()) {
                _uiState.value = state.copy(errorMessage = "请输入姓名")
                return@launch
            }
            if (state.emergencyContacts.isEmpty()) {
                _uiState.value = state.copy(errorMessage = "请至少添加一个紧急联系人邮箱")
                return@launch
            }

            repository.saveUserInfo(state.userName, state.emergencyContacts)
            onSuccess()
        }
    }

    private fun isValidEmail(email: String): Boolean {
        val emailPattern = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            Pattern.CASE_INSENSITIVE
        )
        return emailPattern.matcher(email).matches()
    }
}

