package com.fanavacard.mobile.application.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class AppRoute {

    @Serializable
    data object Home : AppRoute()

}
