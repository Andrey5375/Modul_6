package com.example.authapp.data.repository

import com.example.authapp.data.remote.AuthApi
import com.example.authapp.domain.model.User
import com.example.authapp.domain.repository.UserRepository

class UserRepositoryImpl : UserRepository {
    private val api = AuthApi()

    override suspend fun getUsers(token: String): List<User> =
        api.getUsers(token).users.map { dto ->
            User(
                id = dto.id,
                firstName = dto.firstName,
                lastName = dto.lastName,
                username = dto.username,
                email = dto.email,
                phone = dto.phone,
                image = dto.image,
                gender = dto.gender,
                age = dto.age,
                companyName = dto.company?.name ?: "",
                department = dto.company?.department ?: "",
                title = dto.company?.title ?: ""
            )
        }

    override suspend fun getUserById(id: Int, token: String): User {
        val dto = api.getUserById(id, token)
        return User(
            id = dto.id,
            firstName = dto.firstName,
            lastName = dto.lastName,
            username = dto.username,
            email = dto.email,
            phone = dto.phone,
            image = dto.image,
            gender = dto.gender,
            age = dto.age,
            companyName = dto.company?.name ?: "",
            department = dto.company?.department ?: "",
            title = dto.company?.title ?: ""
        )
    }
}
