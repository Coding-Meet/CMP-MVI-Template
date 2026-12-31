package com.example.cmp_mvi_template.fakes

import com.example.cmp_mvi_template.core.domain.DataError
import com.example.cmp_mvi_template.core.domain.EmptyResult
import com.example.cmp_mvi_template.core.domain.ResultWrapper
import com.example.cmp_mvi_template.feature.auth.domain.entity.AuthUser
import com.example.cmp_mvi_template.feature.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class FakeAuthRepository : AuthRepository {
    var loginResult: ResultWrapper<AuthUser, DataError>? = null
    var lastLoginUsername: String? = null
    var lastLoginPassword: String? = null

    private val authUserFlow = MutableStateFlow<AuthUser?>(null)

    override fun getAuthUser(): Flow<AuthUser?> = authUserFlow

    override fun isLoggedIn(): Flow<Boolean> = authUserFlow.map { it != null }

    override suspend fun login(username: String, password: String): ResultWrapper<AuthUser, DataError> {
        lastLoginUsername = username
        lastLoginPassword = password
        val result = loginResult ?: ResultWrapper.Success(
            AuthUser(
                id = 1,
                username = username,
                email = "$username@example.com",
                firstName = "Emily",
                lastName = "Johnson",
                gender = "female",
                image = ""
            )
        )
        if (result is ResultWrapper.Success) {
            authUserFlow.value = result.data
        }
        return result
    }

    override suspend fun getCurrentUser(): ResultWrapper<AuthUser, DataError> {
        val user = authUserFlow.value
        return if (user != null) {
            ResultWrapper.Success(user)
        } else {
            ResultWrapper.Error(DataError.Remote.SERVER)
        }
    }

    override suspend fun logout(): EmptyResult<DataError.Local> {
        authUserFlow.value = null
        return ResultWrapper.Success(Unit)
    }
}
