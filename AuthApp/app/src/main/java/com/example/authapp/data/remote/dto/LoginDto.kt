package com.example.authapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(
    @SerialName("username") val username: String,
    @SerialName("password") val password: String,
    @SerialName("expiresInMins") val expiresInMins: Int = 60
)

@Serializable
data class LoginResponseDto(
    @SerialName("accessToken") val accessToken: String = "",
    @SerialName("refreshToken") val refreshToken: String = "",
    @SerialName("id") val id: Int = 0,
    @SerialName("username") val username: String = "",
    @SerialName("email") val email: String = "",
    @SerialName("firstName") val firstName: String = "",
    @SerialName("lastName") val lastName: String = "",
    @SerialName("gender") val gender: String = "",
    @SerialName("image") val image: String = ""
)
