package com.example.veyra.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.veyra.domain.usecase.GoogleSignInUseCase
import com.example.veyra.domain.usecase.LoginUseCase
import com.example.veyra.domain.usecase.SetUserPreferenceUseCase
import com.example.veyra.domain.usecase.SignUpUseCase
import com.example.veyra.util.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class AuthViewModel @Inject constructor(
    private val googleSignInUseCase: GoogleSignInUseCase,
    private val loginUseCase: LoginUseCase,
    private val signUpUseCase: SignUpUseCase,
    private val setUserPreferenceUseCase: SetUserPreferenceUseCase

): ViewModel() {

    private val _authState = MutableStateFlow<Result<String>>(Result.Idle)

    val authState = _authState.asStateFlow()

    fun login( email: String,  password: String){
        viewModelScope.launch {
            _authState.value = Result.Loading


            try {
                val result = loginUseCase(email,password)
                _authState.value = result
                if(result is Result.Success){
                    setUserPreferenceUseCase.setFirstTimeLogin(false)
                    setUserPreferenceUseCase.setLoggedIn(true)
                }
            }catch (e: Exception){
                _authState.value = Result.Failure(e.localizedMessage ?: "Unexcepted Error")

            }


        }
    }

    fun SignUp(email: String,password: String){
        viewModelScope.launch {
            _authState.value = Result.Loading

            try{
                val result = signUpUseCase(email,password)
                if(result is Result.Success){
                    setUserPreferenceUseCase.setFirstTimeLogin(false)
                    setUserPreferenceUseCase.setLoggedIn(true)
                }

            }catch (e: Exception){
                _authState.value = Result.Failure(e.localizedMessage ?: "Unexcepted Error")

            }

        }

    }

}