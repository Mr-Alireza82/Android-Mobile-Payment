package com.fanavacard.mobile.features.home.presentation.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem
import com.fanavacard.mobile.features.service.presentation.model.ServiceUiModel
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class HomeState(
    val card: HomeCardState = HomeCardState(),
    val service: HomeServiceState = HomeServiceState()
)

data class HomeCardState(
    val content: CardContent = CardContent.Loading
)

data class HomeServiceState(
    val content: ServiceContent = ServiceContent.Loading
)

sealed interface CardContent {

    data object Loading : CardContent

    data class Error(
        val message: String
    ) : CardContent

    @Immutable
    data class Data(
        val pages: ImmutableList<CardPagerItem>,
        val selectedIndex: Int = 0
    ) : CardContent
}

sealed interface ServiceContent {

    data object Loading : ServiceContent

    data class Error(
        val message: String
    ) : ServiceContent

    @Immutable
    data class Data(
        val pages: ImmutableList<ServiceUiModel>
    ) : ServiceContent
}
