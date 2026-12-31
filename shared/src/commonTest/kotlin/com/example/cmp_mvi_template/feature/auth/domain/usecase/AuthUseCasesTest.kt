package com.example.cmp_mvi_template.feature.auth.domain.usecase

import com.example.cmp_mvi_template.core.domain.DataError
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.fakes.FakeAuthRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class AuthUseCasesTest {

    @Test
    fun loginUseCase_trimsUsernameAndUpdatesAuthState() = runTest {
        val repo = FakeAuthRepository()
        val loginUseCase = LoginUseCase(repo)
        val authStateUseCase = GetAuthStateUseCase(repo)

        assertFalse(authStateUseCase.isLoggedIn.first())

        val result = loginUseCase(username = "  emilys  ", password = "emilyspass")

        assertTrue(result is ResultWrapper.Success)
        assertEquals("emilys", repo.lastLoginUsername)
        assertEquals("emilyspass", repo.lastLoginPassword)
        assertTrue(authStateUseCase.isLoggedIn.first())
        assertEquals("emilys", authStateUseCase.authUser.first()?.username)
    }

    @Test
    fun loginUseCase_returnsErrorWhenRepositoryFails() = runTest {
        val repo = FakeAuthRepository().apply {
            loginResult = ResultWrapper.Error(DataError.Remote.SERVER)
        }
        val loginUseCase = LoginUseCase(repo)

        val result = loginUseCase(username = "wrong", password = "wrong")

        assertTrue(result is ResultWrapper.Error)
        assertEquals(DataError.Remote.SERVER, result.error)
    }

    @Test
    fun logoutUseCase_clearsAuthState() = runTest {
        val repo = FakeAuthRepository()
        val loginUseCase = LoginUseCase(repo)
        val logoutUseCase = LogoutUseCase(repo)
        val authStateUseCase = GetAuthStateUseCase(repo)

        loginUseCase("emilys", "emilyspass")
        assertTrue(authStateUseCase.isLoggedIn.first())

        val logoutResult = logoutUseCase()
        assertTrue(logoutResult is ResultWrapper.Success)
        assertFalse(authStateUseCase.isLoggedIn.first())
        assertNull(authStateUseCase.authUser.first())
    }
}
