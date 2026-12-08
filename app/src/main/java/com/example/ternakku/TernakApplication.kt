package com.example.ternakku

import android.app.Application
import com.example.ternakku.repositori.ContainerApp
import com.example.ternakku.repositori.DefaultContainerApp

class TernakApplication : Application() {

    lateinit var container: ContainerApp
        private set

    override fun onCreate() {
        super.onCreate()

        container = DefaultContainerApp(this)
    }
}