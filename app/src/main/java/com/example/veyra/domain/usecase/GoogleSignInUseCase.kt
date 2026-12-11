package com.example.veyra.domain.usecase

import com.example.veyra.data.repository.AuthRepositoryImpl
import com.example.veyra.domain.repository.AuthRepository
import com.example.veyra.util.Result
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import javax.inject.Inject

class
GoogleSignInUseCase@Inject
    constructor(
        private val repository: AuthRepository,
    ) {
        suspend operator fun invoke(account: GoogleSignInAccount): Result<String> = repository.signInWithGoogle(account)
    }
