package com.example.a8130918_assignment2

import com.example.a8130918_assignment2.ui.login.LoginState
import com.example.a8130918_assignment2.ui.login.s8130918LoginViewModel
import com.example.a8130918_assignment2.repository.LoginRepository
import com.example.a8130918_assignment2.model.LoginResponse
import io.mockk.clearAllMocks
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class s8130918LoginViewModelTest {

    @get:Rule val mainDispatcherRule = MainDispatcherRule()
    private val repo: LoginRepository = mockk()

    @After fun tearDown() { clearAllMocks() }

    @Test
    fun `emits Idle - Loading - Success when repository succeeds`() = runTest {
        coEvery { repo.login("alice", "password") } returns Result.success(LoginResponse(keypass = "SECRET123"))
        val vm = s8130918LoginViewModel(repo)

        val emissions = mutableListOf<LoginState>()
        val collector: Job = launch { vm.state.collectLatest { emissions.add(it) } }

        vm.login("alice", "password")

        assertTrue("Need at least 3 emissions: $emissions", emissions.size >= 3)
        assertEquals(LoginState.Idle, emissions[0])
        assertEquals(LoginState.Loading, emissions[1])
        val third = emissions[2]
        assertTrue(third is LoginState.Success)
        third as LoginState.Success
        assertEquals("SECRET123", third.keypass)

        collector.cancelAndJoin()
    }

    @Test
    fun `emits Idle - Loading - Error when repository fails`() = runTest {
        coEvery { repo.login("bob", "wrong") } returns Result.failure(IllegalArgumentException("Bad creds"))
        val vm = s8130918LoginViewModel(repo)

        val emissions = mutableListOf<LoginState>()
        val collector: Job = launch { vm.state.collectLatest { emissions.add(it) } }

        vm.login("bob", "wrong")

        assertTrue("Need at least 3 emissions: $emissions", emissions.size >= 3)
        assertEquals(LoginState.Idle, emissions[0])
        assertEquals(LoginState.Loading, emissions[1])
        val third = emissions[2]
        assertTrue(third is LoginState.Error)
        third as LoginState.Error
        assertEquals("Bad creds", third.message)

        collector.cancelAndJoin()
    }

    @Test
    fun `calls repository with exact username and password`() = runTest {
        coEvery { repo.login(any(), any()) } returns Result.success(LoginResponse(keypass = "K"))
        val vm = s8130918LoginViewModel(repo)

        vm.login("exactUser", "exactPass")

        coVerify(exactly = 1) { repo.login("exactUser", "exactPass") }
    }
}