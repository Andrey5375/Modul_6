package com.example.authapp.data.repository

import com.example.authapp.data.local.DataStoreManager
import com.example.authapp.data.remote.AuthApi
import com.example.authapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.firstOrNull

class AuthRepositoryImpl(private val dataStoreManager: DataStoreManager) : AuthRepository {
    private val api = AuthApi()

    override suspend fun login(username: String, password: String): String {
        val response = api.login(username, password)
        dataStoreManager.saveToken(response.accessToken)
        return response.accessToken
    }

    override suspend fun logout() {
        dataStoreManager.clearToken()
    }

    override suspend fun getToken(): String? =
        dataStoreManager.tokenFlow.firstOrNull()
}
