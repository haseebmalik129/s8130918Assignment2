package com.example.a8130918_assignment2.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a8130918_assignment2.model.DashboardEntity
import com.example.a8130918_assignment2.repository.DashboardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

// UI state for the dashboard screen
sealed interface DashboardState {
    data object Idle : DashboardState
    data object Loading : DashboardState
    data class Success(val items: List<DashboardEntity>) : DashboardState
    data class Error(val message: String) : DashboardState
}

class s8130918DashboardViewModel(
    private val repo: DashboardRepository
) : ViewModel() {

    private val _state = MutableStateFlow<DashboardState>(DashboardState.Idle)
    val state: StateFlow<DashboardState> = _state

    fun loadDashboard(keypass: String) {
        _state.value = DashboardState.Loading
        viewModelScope.launch {
            try {
                val items = repo.getEntities(keypass)   // repository throws on errors
                _state.value = DashboardState.Success(items)
            } catch (t: Throwable) {
                _state.value = DashboardState.Error(t.message ?: "Failed to load dashboard")
            }
        }
    }
}