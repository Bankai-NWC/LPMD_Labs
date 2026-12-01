package com.example.lpmd

import android.app.Application
import com.example.lpmd.data.AppContainer

class BookTrackerApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(applicationContext)
    }
}