package com.example.veyra.domain.repository

import com.example.veyra.util.Result
import com.google.android.gms.auth.api.signin.GoogleSignInAccount

interface AuthRepository {

    suspend fun login(email:String, password: String): Result<String>
    suspend fun signUp(email:String, password: String): Result<String>
    suspend fun signInWithGoogle(account: GoogleSignInAccount): Result<String>
}