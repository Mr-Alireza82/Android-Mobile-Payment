package com.fanavacard.mobile.application.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.fanavacard.mobile.features.card.presentation.addCard.screen.AddCardScreen
import com.fanavacard.mobile.features.home.presentation.screen.HomeScreen

@Composable
fun AppNavigator(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Home,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ) {

        composable<Home> {

            HomeScreen(
                onBack = {
                    navController.popBackStack()
                },
                onNavigateToKahroba = {
                    navController.navigate(AddCard)  // TODO
                },
                onNavigateToAddCard = {
                    navController.navigate(AddCard)
                },
                onShareCard = {
                    // share
                },
                onShowCardMenu = {
                    // bottom sheet
                }
            )
        }

        composable<AddCard> {

            AddCardScreen(
                onBack = {
                    navController.popBackStack()
                },
                onScanCard = { },
                onAddCard = { }
            )
        }
    }
}
