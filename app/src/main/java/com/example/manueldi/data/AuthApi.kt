package com.example.manueldi.data

import retrofit2.http.POST
import retrofit2.http.Query

interface AuthApi {

    @POST("login")
    suspend fun login(
        @Query("email") email: String,
        @Query("password") password: String
    )
}

data class LoginRequest(
    val email: String,
    val password: String
)

