package com.example.a8130918_assignment2.repository
import com.example.a8130918_assignment2.model.LoginRequest
import com.example.a8130918_assignment2.model.LoginResponse
import com.example.a8130918_assignment2.network.ApiService


class AuthRepository(private val api: ApiService) {

    suspend fun login(username: String, password: String): Result<LoginResponse> = try {
        val req = LoginRequest(username, password)
        val res = api.login(req)
        Result.success(res)
    } catch (t: Throwable) {
        Result.failure(t)
    }
}