package com.example.a8130918_assignment2.network

import com.example.a8130918_assignment2.model.EntitiesResponse
import com.example.a8130918_assignment2.model.LoginRequest
import com.example.a8130918_assignment2.model.LoginResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

private const val CAMPUS = "footscray"

interface ApiService {

    // POST https://nit3213api.onrender.com/footscray/auth
    @POST("$CAMPUS/auth")
    suspend fun login(@Body body: LoginRequest): LoginResponse

    // GET https://nit3213api.onrender.com/dashboard/{keypass}
    @GET("dashboard/{keypass}")
    suspend fun getDashboard(
        @Path("keypass") keypass: String
    ): EntitiesResponse
}