package com.fanavacard.mobile.core.bank.presentation.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

data class BankPresentation(

    val displayName: String,

    val colors: BankColorScheme,

    val logo: @Composable (Modifier) -> Unit

)
