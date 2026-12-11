package com.example.veyra.domain.usecase

import com.example.veyra.data.repository.AuthRepositoryImpl
import com.example.veyra.domain.repository.AuthRepository
import com.example.veyra.util.Result
import javax.inject.Inject

class SignUpUseCase
    @Inject
    constructor(
        private val repository: AuthRepository,
    ) {
        suspend operator fun invoke(
            email: String,
            password: String,
        ): Result<String> {
            if (email.isEmpty() || password.isEmpty()) {
                return Result.Failure("Can't be empty")
            }

            if (!email.contains("@") || !email.contains(".com")) {
                return Result.Failure("Invalid email")
            }

            if (password.length < 6) {
                return Result.Failure("Password should be at least 6 characters")
            }

            return repository.signUp(email, password)
        }
    }
