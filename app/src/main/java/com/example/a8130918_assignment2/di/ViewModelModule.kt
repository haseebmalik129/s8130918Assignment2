package com.example.a8130918_assignment2.di

import com.example.a8130918_assignment2.ui.dashboard.s8130918DashboardViewModel
import com.example.a8130918_assignment2.ui.login.s8130918LoginViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
// Defining new module.........
val viewModelModule = module {
    viewModel { s8130918LoginViewModel(get()) }
    viewModel { s8130918DashboardViewModel(get()) }   // <-- important line
}
