package com.fanavacard.mobile.core.ui.bank.mapper

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.fanavacard.mobile.R
import com.fanavacard.mobile.core.ui.bank.component.FanavaLogo
import com.fanavacard.mobile.core.ui.bank.model.BankColors
import com.fanavacard.mobile.core.ui.bank.model.BankPresentation
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank

@Composable
fun Bank.presentation(): BankPresentation {

    val scheme = MaterialTheme.colorScheme

    return when (this) {

        Bank.FANAVA ->

            BankPresentation(

                displayName = stringResource(R.string.fanava_card),

                colors = BankColors(

                    background = scheme.primary,

                    content = scheme.onPrimary,

                    accent = scheme.onTertiaryContainer,

                    surface = scheme.surface

                ),

                logo = { modifier ->

                    FanavaLogo(modifier)

                }

            )

        else -> TODO()
    }

}
