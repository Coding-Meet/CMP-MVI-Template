package com.example.cmp_mvi_template.feature.auth.presentation.screen

import com.example.cmp_mvi_template.core.domain.DataError
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.fakes.FakeAuthRepository
import com.example.cmp_mvi_template.feature.auth.domain.usecase.GetAuthStateUseCase
import com.example.cmp_mvi_template.feature.auth.domain.usecase.LoginUseCase
import com.example.cmp_mvi_template.feature.auth.domain.usecase.LogoutUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @BeforeTest
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    private fun createViewModel(repo: FakeAuthRepository): AuthViewModel =
        AuthViewModel(
            getAuthStateUseCase = GetAuthStateUseCase(repo),
            loginUseCase = LoginUseCase(repo),
            logoutUseCase = LogoutUseCase(repo)
        )

    @Test
    fun authViewModel_validatesBlankCredentialsAndFillsDemoCredentials() = runTest(testDispatcher) {
        val repo = FakeAuthRepository()
        val viewModel = createViewModel(repo)
        val job = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        viewModel.handleEvent(AuthEvent.Login)
        advanceUntilIdle()
        assertNotNull(viewModel.state.value.error)

        viewModel.handleEvent(AuthEvent.FillDemoCredentials)
        advanceUntilIdle()
        assertEquals("emilys", viewModel.state.value.usernameInput)
        assertEquals("emilyspass", viewModel.state.value.passwordInput)
        assertNull(viewModel.state.value.error)

        viewModel.handleEvent(AuthEvent.TogglePasswordVisibility)
        advanceUntilIdle()
        assertTrue(viewModel.state.value.isPasswordVisible)

        job.cancel()
    }

    @Test
    fun authViewModel_loginAndLogoutUpdateState() = runTest(testDispatcher) {
        val repo = FakeAuthRepository()
        val viewModel = createViewModel(repo)
        val job = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        viewModel.handleEvent(AuthEvent.FillDemoCredentials)
        viewModel.handleEvent(AuthEvent.Login)
        advanceUntilIdle()

        assertTrue(viewModel.state.value.isLoggedIn)
        assertEquals("emilys", viewModel.state.value.user?.username)
        assertFalse(viewModel.state.value.isLoading)

        viewModel.handleEvent(AuthEvent.ToggleLogoutDialog(true))
        advanceUntilIdle()
        assertTrue(viewModel.state.value.showLogoutDialog)

        viewModel.handleEvent(AuthEvent.Logout)
        advanceUntilIdle()
        assertFalse(viewModel.state.value.isLoggedIn)
        assertNull(viewModel.state.value.user)
        assertFalse(viewModel.state.value.showLogoutDialog)

        job.cancel()
    }

    @Test
    fun authViewModel_loginFailureSetsError() = runTest(testDispatcher) {
        val repo = FakeAuthRepository().apply {
            loginResult = ResultWrapper.Error(DataError.Remote.SERVER)
        }
        val viewModel = createViewModel(repo)
        val job = launch { viewModel.state.collect {} }
        advanceUntilIdle()

        viewModel.handleEvent(AuthEvent.UpdateUsername("bad"))
        viewModel.handleEvent(AuthEvent.UpdatePassword("bad"))
        viewModel.handleEvent(AuthEvent.Login)
        advanceUntilIdle()

        assertFalse(viewModel.state.value.isLoggedIn)
        assertNotNull(viewModel.state.value.error)

        job.cancel()
    }
}
