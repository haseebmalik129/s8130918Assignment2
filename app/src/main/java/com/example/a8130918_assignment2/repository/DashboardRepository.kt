package com.example.a8130918_assignment2.repository

import android.util.Log
import com.example.a8130918_assignment2.model.DashboardEntity
import com.example.a8130918_assignment2.network.ApiService
import retrofit2.HttpException
import java.io.IOException

class DashboardRepository(private val api: ApiService) {

    suspend fun getEntities(keypass: String): List<DashboardEntity> {
        val cleaned = keypass.trim()
        Log.d("DashboardRepository", "GET /dashboard/$cleaned")

        return try {
            val resp = api.getDashboard(cleaned)  // <-- PATH param, not query
            Log.d("DashboardRepository", "Fetched ${resp.entities.size} items (total=${resp.entityTotal})")
            resp.entities
        } catch (e: HttpException) {
            Log.e("DashboardRepository", "HTTP ${e.code()} on /dashboard/$cleaned", e)
            throw e
        } catch (e: IOException) {
            Log.e("DashboardRepository", "Network error: ${e.message}", e)
            throw e
        } catch (e: Exception) {
            Log.e("DashboardRepository", "Unexpected: ${e.message}", e)
            throw e
        }
    }
}