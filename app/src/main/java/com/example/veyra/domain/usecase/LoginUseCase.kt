package com.example.veyra.domain.usecase

import com.example.veyra.data.repository.AuthRepositoryImpl
import com.example.veyra.domain.repository.AuthRepository
import com.example.veyra.util.Result
import javax.inject.Inject

class LoginUseCase
    @Inject
    constructor(
        private val repository: AuthRepository,
    ) {
        suspend operator fun invoke(
            email: String,
            password: String,
        ): Result<String> = repository.login(email, password)
    }
