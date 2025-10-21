package com.example.a8130918_assignment2.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a8130918_assignment2.repository.LoginRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginState {
    data object Idle : LoginState()
    data object Loading : LoginState()
    data class Success(val keypass: String) : LoginState()
    data class Error(val message: String) : LoginState()
}

class s8130918LoginViewModel(
    private val repo: LoginRepository
) : ViewModel() {

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _state.value = LoginState.Loading
            repo.login(username, password)
                .onSuccess { response ->
                    _state.value = LoginState.Success(response.keypass)
                }
                .onFailure { e ->
                    _state.value = LoginState.Error(e.message ?: "Login failed")
                }
        }
    }
}