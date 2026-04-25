package com.example.authapp.domain.repository

interface AuthRepository {
    suspend fun login(username: String, password: String): String
    suspend fun logout()
    suspend fun getToken(): String?
}
