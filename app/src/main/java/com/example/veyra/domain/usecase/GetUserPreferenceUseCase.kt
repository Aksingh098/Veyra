package com.example.veyra.domain.usecase

import com.example.veyra.domain.repository.UserPreferenceRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserPreferenceUseCase
    @Inject
    constructor(
        private val userPreferenceRepository: UserPreferenceRepository,
    ) {
        val isFirstTimeLogin: Flow<Boolean> = userPreferenceRepository.isFirstTimeLogin
        val isLoggedIn: Flow<Boolean> = userPreferenceRepository.isLoggedIn
    }
