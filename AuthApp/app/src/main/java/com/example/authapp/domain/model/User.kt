package com.example.authapp.domain.model

data class User(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val username: String,
    val email: String,
    val phone: String,
    val image: String,
    val gender: String,
    val age: Int,
    val companyName: String,
    val department: String,
    val title: String
) {
    val fullName: String get() = "$firstName $lastName"
}
