package com.example.a8130918_assignment2

import com.example.a8130918_assignment2.model.LoginRequest
import com.example.a8130918_assignment2.model.LoginResponse
import com.example.a8130918_assignment2.network.ApiService
import com.example.a8130918_assignment2.repository.AuthRepository
import io.mockk.clearAllMocks
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthRepositoryTest {

    private val api: ApiService = mockk()
    private val repo = AuthRepository(api)

    @After
    fun tearDown() = clearAllMocks()

    @Test
    fun `login returns success with response from api`() = runTest {
        // Arrange
        val req = LoginRequest(username = "alice", password = "password")
        val res = LoginResponse(keypass = "SECRET123")
        coEvery { api.login(req) } returns res

        // Act
        val result = repo.login("alice", "password")

        // Assert
        assertTrue(result.isSuccess)
        assertEquals("SECRET123", result.getOrNull()!!.keypass)
        coVerify(exactly = 1) { api.login(req) }
    }

    @Test
    fun `login returns failure when api throws`() = runTest {
        // Arrange
        val req = LoginRequest(username = "bob", password = "wrong")
        coEvery { api.login(req) } throws IllegalArgumentException("Bad creds")

        // Act
        val result = repo.login("bob", "wrong")

        // Assert
        assertTrue(result.isFailure)
        assertEquals("Bad creds", result.exceptionOrNull()!!.message)
        coVerify(exactly = 1) { api.login(req) }
    }

    @Test
    fun `login builds exact LoginRequest with provided credentials`() = runTest {
        // Arrange: capture the request passed to API
        var captured: LoginRequest? = null
        coEvery { api.login(any()) } answers {
            captured = firstArg()
            LoginResponse(keypass = "OK")
        }

        // Act
        repo.login("exactUser", "exactPass")

        // Assert
        assertEquals(LoginRequest("exactUser", "exactPass"), captured)
        coVerify(exactly = 1) { api.login(any()) }
    }
}