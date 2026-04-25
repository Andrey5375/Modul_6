package com.example.authapp.domain.repository

import com.example.authapp.domain.model.User

interface UserRepository {
    suspend fun getUsers(token: String): List<User>
    suspend fun getUserById(id: Int, token: String): User
}
