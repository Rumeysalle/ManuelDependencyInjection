package com.example.manueldi.ui.theme

import android.app.Application
import com.example.manueldi.di.AppModule
import com.example.manueldi.di.AppModuleImpl

class MyApp:Application (){
    companion object
    lateinit var appModule: AppModule
}
override fun onCreate(){
    super.onCreate()
    appModule = AppModuleImpl(this)
}