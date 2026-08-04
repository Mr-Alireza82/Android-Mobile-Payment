package com.fanavacard.mobile.features.service.presentation.mapper

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.fanavacard.mobile.core.ui.bank.component.FanavaLogo
import com.fanavacard.mobile.core.ui.theme.colors
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel

@Composable
fun ServiceModel.toServiceUiModel(): ServiceUiModel {

    return ServiceUiModel(
        id = id,
        label = label.name,
        icon = label.icon(),
        colors = label.colors(isSystemInDarkTheme())
    )
}

fun Services.icon(): @Composable (Modifier) -> Unit {

    return when (this) {

        Services.KAHROBA -> { modifier ->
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
