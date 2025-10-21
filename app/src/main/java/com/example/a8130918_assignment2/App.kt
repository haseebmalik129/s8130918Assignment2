package com.example.a8130918_assignment2

import android.app.Application
import com.example.a8130918_assignment2.di.networkModule
import com.example.a8130918_assignment2.di.repositoryModule
import com.example.a8130918_assignment2.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(
                networkModule,
                repositoryModule,
                viewModelModule
            )
        }
    }
}