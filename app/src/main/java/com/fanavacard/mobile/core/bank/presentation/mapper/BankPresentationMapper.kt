package com.fanavacard.mobile.core.bank.presentation.mapper

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.fanavacard.mobile.R
import com.fanavacard.mobile.core.bank.presentation.component.FanavaLogo
import com.fanavacard.mobile.core.bank.presentation.model.BankColorScheme
import com.fanavacard.mobile.core.bank.presentation.model.BankPresentation
import com.fanavacard.mobile.core.bank.presentation.model.colors
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

/**
 * Non-Composable on purpose — a bank's name doesn't depend on theme, so this is usable
 * from a ViewModel (e.g. AddCardViewModel's default-title fallback), unlike presentation()
 * below which needs isSystemInDarkTheme() for colors.
 */
fun Bank.displayName(): String = when (this) {
    Bank.FANAVA -> "Fanava" // presentation() below uses the localized stringResource() instead
    Bank.BLUBANK -> "BluBank"
    Bank.MELLI -> "Melli"
    Bank.SADERAT -> "Saderat"
    Bank.PASARGADd -> "Pasargad"
    Bank.TEJARAT -> "Tejarat"
    Bank.UNKNOWN -> "Unknown Bank"
}

@Composable
fun Bank.presentation(): BankPresentation {

    val dark = isSystemInDarkTheme()

    val bankColors = colors(dark)

    val name = if (this == Bank.FANAVA) stringResource(R.string.fanava_card) else displayName()

    return BankPresentation(
        displayName = name,
        colors = BankColorScheme(
            primary = bankColors.primary,
            secondary = bankColors.secondary,
            accent = bankColors.accent,
            background = bankColors.background,
            content = bankColors.content
        ),
        logo = { modifier -> FanavaLogo(modifier) }
    )
}
