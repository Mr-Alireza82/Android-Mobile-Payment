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

@Composable
fun Bank.presentation(): BankPresentation {

    val dark = isSystemInDarkTheme()

    val bankColors = colors(dark)

    return when(this){

        Bank.FANAVA ->
            BankPresentation(
                displayName = stringResource(R.string.fanava_card),
                colors = BankColorScheme(
                    primary = bankColors.primary,
                    secondary = bankColors.secondary,
                    accent = bankColors.accent,
                    background = bankColors.background,
                    content = bankColors.content
                ),
                logo = { modifier -> FanavaLogo(modifier) }
            )


        Bank.BLUBANK ->
            BankPresentation(
                displayName = "BluBank",
                colors = BankColorScheme(
                    primary = bankColors.primary,
                    secondary = bankColors.secondary,
                    accent = bankColors.accent,
                    background = bankColors.background,
                    content = bankColors.content
                ),
                logo = { modifier -> FanavaLogo(modifier) }
            )


        Bank.MELLI ->
            BankPresentation(
                displayName = "Melli",
                colors = BankColorScheme(
                    primary = bankColors.primary,
                    secondary = bankColors.secondary,
                    accent = bankColors.accent,
                    background = bankColors.background,
                    content = bankColors.content
                ),
                logo = { modifier -> FanavaLogo(modifier) }
            )


        Bank.SADERAT ->
            BankPresentation(
                displayName = "Saderat",
                colors = BankColorScheme(
                    primary = bankColors.primary,
                    secondary = bankColors.secondary,
                    accent = bankColors.accent,
                    background = bankColors.background,
                    content = bankColors.content
                ),
                logo = { modifier -> FanavaLogo(modifier) }
            )


        Bank.PASARGADd ->
            BankPresentation(
                displayName = "Pasargad",
                colors = BankColorScheme(
                    primary = bankColors.primary,
                    secondary = bankColors.secondary,
                    accent = bankColors.accent,
                    background = bankColors.background,
                    content = bankColors.content
                ),
                logo = { modifier -> FanavaLogo(modifier) }
            )


        Bank.TEJARAT ->
            BankPresentation(
                displayName = "Tejarat",
                colors = BankColorScheme(
                    primary = bankColors.primary,
                    secondary = bankColors.secondary,
                    accent = bankColors.accent,
                    background = bankColors.background,
                    content = bankColors.content
                ),
                logo = { modifier -> FanavaLogo(modifier) }
            )


        Bank.UNKNOWN ->
            BankPresentation(
                displayName = "Unknown Bank",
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
}
