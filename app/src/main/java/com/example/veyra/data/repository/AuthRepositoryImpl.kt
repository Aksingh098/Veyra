package com.example.veyra.data.repository

import com.example.veyra.domain.repository.AuthRepository
import com.example.veyra.util.Result
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await
import javax.inject.Inject


class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {
    override suspend fun login(
        email: String,
        password: String
    ): Result<String> {

        return try {
            firebaseAuth.signInWithEmailAndPassword(
                email, password
            ).await()

            Result.Success("Login SuccessFull")
        } catch (e: Exception) {
            Result.Failure(e.localizedMessage ?: "Unknown Error")
        }

    }

    override suspend fun signUp(
        email: String,
        password: String
    ): Result<String> {
        return try{
            firebaseAuth.createUserWithEmailAndPassword(email,password).await()
            Result.Success("SignUp SuccessFull")
        }catch (e: Exception){
            Result.Failure(e.localizedMessage ?: "Unknown Error")
        }
    }

    override suspend fun signInWithGoogle(account: GoogleSignInAccount): Result<String> {
        return try{
            val credentials = GoogleAuthProvider.getCredential(account.idToken,null)
            val authResult = firebaseAuth.signInWithCredential(credentials)


            Result.Success("Sign in successful")
        }catch (e: Exception){
            Result.Failure(e.localizedMessage ?: "Unknown Error")
        }
    }
}