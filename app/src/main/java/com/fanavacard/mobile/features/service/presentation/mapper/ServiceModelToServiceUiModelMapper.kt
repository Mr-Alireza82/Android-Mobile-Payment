package com.fanavacard.mobile.features.service.presentation.mapper

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fanavacard.mobile.core.bank.presentation.component.FanavaLogo
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel

/**
 * Plain, non-Composable mapping — mirrors CardData.toCardUiModel(). Because ServiceUiModel
 * no longer bakes in resolved colors, this no longer needs isSystemInDarkTheme() internally,
 * which means it can now be called from HomeReducer (a plain object, not a @Composable),
 * exactly like the card pipeline maps CardData -> CardUiModel inside the reducer.
 */
fun ServiceModel.toServiceUiModel(): ServiceUiModel =
    ServiceUiModel(
        id = id,
        label = label
    )

fun Services.icon(): @Composable (Modifier) -> Unit {

    return when (this) {

        Services.KAHROBA -> { modifier ->
            FanavaLogo(modifier)
        }

        Services.CARD_TO_CARD -> { modifier ->
            FanavaLogo(modifier)
        }

        Services.INTERNET -> { modifier ->
            FanavaLogo(modifier)
        }

        Services.CHARGE -> { modifier ->
            FanavaLogo(modifier)
        }

        Services.RECEIPT -> { modifier ->
            FanavaLogo(modifier)
        }

        Services.BALANCE -> { modifier ->
            FanavaLogo(modifier)
        }

        Services.UNKNOWN -> { modifier ->
            FanavaLogo(modifier)
        }
    }
}
