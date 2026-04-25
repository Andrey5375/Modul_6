package com.example.authapp.presentation.users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.authapp.data.repository.UserRepositoryImpl
import com.example.authapp.domain.model.User
import com.example.authapp.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UsersListState {
    object Loading : UsersListState()
    data class Success(val users: List<User>) : UsersListState()
    data class Error(val message: String) : UsersListState()
}

class UsersListViewModel(private val token: String) : ViewModel() {
    private val getUsersUseCase = GetUsersUseCase(UserRepositoryImpl())
    private val _state = MutableStateFlow<UsersListState>(UsersListState.Loading)
    val state: StateFlow<UsersListState> = _state

    init { loadUsers() }

    fun loadUsers() {
        viewModelScope.launch {
            _state.value = UsersListState.Loading
            try {
                _state.value = UsersListState.Success(getUsersUseCase(token))
            } catch (e: Exception) {
                _state.value = UsersListState.Error(e.message ?: "Ошибка")
            }
        }
    }
}
