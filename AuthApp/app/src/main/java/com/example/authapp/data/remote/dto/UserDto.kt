package com.example.authapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UsersResponseDto(
    @SerialName("users") val users: List<UserDto> = emptyList(),
    @SerialName("total") val total: Int = 0,
    @SerialName("skip") val skip: Int = 0,
    @SerialName("limit") val limit: Int = 0
)

@Serializable
data class UserDto(
    @SerialName("id") val id: Int = 0,
    @SerialName("firstName") val firstName: String = "",
    @SerialName("lastName") val lastName: String = "",
    @SerialName("username") val username: String = "",
    @SerialName("email") val email: String = "",
    @SerialName("phone") val phone: String = "",
    @SerialName("image") val image: String = "",
    @SerialName("gender") val gender: String = "",
    @SerialName("age") val age: Int = 0,
    @SerialName("company") val company: CompanyDto? = null
)

@Serializable
data class CompanyDto(
    @SerialName("name") val name: String = "",
    @SerialName("department") val department: String = "",
    @SerialName("title") val title: String = ""
)
