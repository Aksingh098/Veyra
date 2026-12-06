package com.example.veyra.domain.usecase

import com.example.veyra.data.AuthRepositoryImpl
import com.example.veyra.util.Result
import javax.inject.Inject


class LoginUseCase @Inject constructor(private val repository: AuthRepositoryImpl) {

    suspend operator fun invoke(email: String, password: String): Result<String>{
       return repository.login(email,password)
    }
}