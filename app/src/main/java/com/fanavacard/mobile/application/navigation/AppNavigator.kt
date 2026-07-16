package com.fanavacard.mobile.application.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fanavacard.mobile.features.home.presentation.screen.HomeScreen

@Composable
fun AppNavigator(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.Home,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {

        composable<AppRoute.Home> {

            HomeScreen(
                onNavigateToAddCard = {
                    // share
                },
                onShareCard = {
                    // share
                },
                onShowCardMenu = {
                    // bottom sheet
                }
            )
        }
    }
}
