package com.fanavacard.mobile.application.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoute

@Serializable
object Home : AppRoute


@Serializable
object AddCard : AppRoute
