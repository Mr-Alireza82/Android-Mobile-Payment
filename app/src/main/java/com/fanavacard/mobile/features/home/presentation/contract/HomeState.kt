package com.fanavacard.mobile.features.home.presentation.contract

import androidx.compose.runtime.Immutable
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardPagerItem
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import kotlinx.collections.immutable.ImmutableList

@Immutable
data class HomeState(
    val card: HomeCardState = HomeCardState(),
    val service: HomeServiceState = HomeServiceState()
)

data class HomeCardState(
    val content: CardContent = CardContent.Loading
)

/**
 * The Service bounded context has no read model yet — every ServiceIntent
 * (see [com.fanavacard.mobile.features.service.presentation.contract.ServiceIntent])
 * resolves to a one-shot [HomeEvent] rather than a state change. Kept as an explicit
 * `data object` (not dropped from [HomeState]) so it's a ready seam when Service
 * eventually needs its own state, instead of reshaping HomeState again later.
 */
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
        val pages: ImmutableList<ServiceModel>
    ) : ServiceContent
}
