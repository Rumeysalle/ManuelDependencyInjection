package com.example.manueldi.domain

interface AuthRepository {
    suspend fun login(email: String, password: String)

}