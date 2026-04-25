package com.example.authapp.presentation.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.authapp.data.local.DataStoreManager
import com.example.authapp.data.repository.AuthRepositoryImpl
import com.example.authapp.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class LoginState {
    object Idle : LoginState()
    object Loading : LoginState()
    data class Success(val token: String) : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val loginUseCase = LoginUseCase(
        AuthRepositoryImpl(DataStoreManager(application))
    )

    private val _state = MutableStateFlow<LoginState>(LoginState.Idle)
    val state: StateFlow<LoginState> = _state

    val username = MutableStateFlow("")
    val password = MutableStateFlow("")

    fun login() {
        if (username.value.isBlank() || password.value.isBlank()) {
            _state.value = LoginState.Error("Введите логин и пароль")
            return
        }
        viewModelScope.launch {
            _state.value = LoginState.Loading
            try {
                val token = loginUseCase(username.value.trim(), password.value.trim())
                _state.value = LoginState.Success(token)
            } catch (e: Exception) {
                _state.value = LoginState.Error(e.message ?: "Ошибка входа")
            }
        }
    }

    fun resetError() {
        if (_state.value is LoginState.Error) _state.value = LoginState.Idle
    }
}
