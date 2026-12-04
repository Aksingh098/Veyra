package com.example.veyra.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.veyra.presentation.onBoarding.OnBoardingScreen
import com.example.veyra.presentation.splash.SplashScreen

@Composable
fun NavGraph(){

    // navController -> handle navigation
    // rememberNavController() -> Create & remember the navController
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MyNavRoutes.SplashScreen
    ){
        composable<MyNavRoutes.SplashScreen> {
            SplashScreen(navController)
        }

        composable<MyNavRoutes.OnBoardingScreen> {
            OnBoardingScreen()
        }



    }
}