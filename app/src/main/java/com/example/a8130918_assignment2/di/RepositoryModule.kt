package com.example.a8130918_assignment2.di

import com.example.a8130918_assignment2.network.ApiService
import com.example.a8130918_assignment2.repository.DashboardRepository
import com.example.a8130918_assignment2.repository.LoginRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { LoginRepository(get<ApiService>()) }
    single { DashboardRepository(get<ApiService>()) }
}