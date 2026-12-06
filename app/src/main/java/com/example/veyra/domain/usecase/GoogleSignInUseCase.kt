package com.example.veyra.domain.usecase

import com.example.veyra.data.AuthRepositoryImpl
import com.example.veyra.util.Result
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import javax.inject.Inject

class GoogleSignInUseCase@Inject constructor(private val repository: AuthRepositoryImpl) {
    suspend operator fun invoke(account: GoogleSignInAccount): Result<String>{
        return repository.signInWithGoogle(account)
    }
}