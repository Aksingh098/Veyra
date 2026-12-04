package com.example.veyra.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class MyNavRoutes {

    @Serializable
    object SplashScreen: MyNavRoutes()

    @Serializable
    object OnBoardingScreen: MyNavRoutes()




}