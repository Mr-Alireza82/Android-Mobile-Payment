package com.fanavacard.mobile.features.service.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.component.CardItemContainer
import com.fanavacard.mobile.features.service.domain.model.aggregate.ServiceModel
import com.fanavacard.mobile.features.service.presentation.mapper.toServiceUiModel

@Composable
fun ServiceUiPage(
    item: ServiceModel,
    onCardClick: (CardId) -> Unit
) {

    val uiItem = item.toServiceUiModel()

    CardItemContainer(
        modifier = Modifier,
        onClick = { onCardClick(item.id) },
        colors = CardDefaults.cardColors(
            containerColor = uiItem.colors.secondary
        )
    ) {
        ServiceCardItem()
    }
}

@Composable
private fun ServiceCardItem(modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.padding(10.dp).background(Color.Yellow)
    ) {

    }
}
