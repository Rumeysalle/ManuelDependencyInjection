package com.example.manueldi.di

import android.content.Context
import com.example.manueldi.data.AuthApi
import com.example.manueldi.data.AuthRepositoryImpl
import com.example.manueldi.domain.AuthRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface AppModule {
    val authApi: AuthApi
    val authRepository: AuthRepository

}

class AppModuleImpl(
    private val appContext:Context
) : AppModule {
    override val authApi: AuthApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.example.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create()
}
    override val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(authApi)
    }
}
