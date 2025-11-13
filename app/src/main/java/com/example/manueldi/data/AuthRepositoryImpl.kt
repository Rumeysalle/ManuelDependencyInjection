package com.example.manueldi.data

import com.example.manueldi.domain.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi
): AuthRepository {

    override suspend fun login(email: String, password: String) {
     try {
         println("Logging in...")
     } catch (e:Exception){
         e.printStackTrace()
         throw e
     }
    }
}