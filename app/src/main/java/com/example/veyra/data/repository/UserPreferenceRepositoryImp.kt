package com.example.veyra.data.repository

import com.example.veyra.data.local.UserPreferenceDataStore
import com.example.veyra.domain.repository.UserPreferenceRepository
import kotlinx.coroutines.flow.Flow

class UserPreferenceRepositoryImp(
    private val userPreferenceDataStore: UserPreferenceDataStore,
) : UserPreferenceRepository {
    override val isFirstTimeLogin = userPreferenceDataStore.isFirstTimeLogin
    override val isLoggedIn: Flow<Boolean> = userPreferenceDataStore.isLoggedIn

    override suspend fun setFirstTimeLogin(isFirstTime: Boolean) {
        userPreferenceDataStore.setFirstTimeLogin(isFirstTime)
    }

    override suspend fun setLoggedIn(isLoggedIn: Boolean) {
        userPreferenceDataStore.setLoggedIn(isLoggedIn)
    }
}
