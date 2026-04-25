package com.example.authapp.presentation.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.authapp.data.local.DataStoreManager
import com.example.authapp.data.repository.AuthRepositoryImpl
import com.example.authapp.data.repository.UserRepositoryImpl
import com.example.authapp.domain.model.User
import com.example.authapp.domain.usecase.GetUserByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UserDetailState {
    object Loading : UserDetailState()
    data class Success(val user: User) : UserDetailState()
    data class Error(val message: String) : UserDetailState()
}

class UserDetailViewModel(
    application: Application,
    private val userId: Int,
    private val token: String
) : AndroidViewModel(application) {
    private val getUserByIdUseCase = GetUserByIdUseCase(UserRepositoryImpl())
    private val authRepository = AuthRepositoryImpl(DataStoreManager(application))

    private val _state = MutableStateFlow<UserDetailState>(UserDetailState.Loading)
    val state: StateFlow<UserDetailState> = _state

    init { loadUser() }

    fun loadUser() {
        viewModelScope.launch {
            _state.value = UserDetailState.Loading
            try {
                _state.value = UserDetailState.Success(getUserByIdUseCase(userId, token))
            } catch (e: Exception) {
                _state.value = UserDetailState.Error(e.message ?: "Ошибка")
            }
        }
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            authRepository.logout()
            onDone()
        }
    }
}
