package com.example.authapp.data.remote

import com.example.authapp.data.remote.dto.LoginRequestDto
import com.example.authapp.data.remote.dto.LoginResponseDto
import com.example.authapp.data.remote.dto.UserDto
import com.example.authapp.data.remote.dto.UsersResponseDto
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class AuthApi {
    private val client = KtorClient.client
    private val baseUrl = KtorClient.BASE_URL

    suspend fun login(username: String, password: String): LoginResponseDto =
        client.post("$baseUrl/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(LoginRequestDto(username = username, password = password))
        }.body()

    suspend fun getUsers(token: String): UsersResponseDto =
        client.get("$baseUrl/users") {
            header(HttpHeaders.Authorization, "Bearer $token")
            parameter("limit", 30)
        }.body()

    suspend fun getUserById(id: Int, token: String): UserDto =
        client.get("$baseUrl/users/$id") {
            header(HttpHeaders.Authorization, "Bearer $token")
        }.body()
}
