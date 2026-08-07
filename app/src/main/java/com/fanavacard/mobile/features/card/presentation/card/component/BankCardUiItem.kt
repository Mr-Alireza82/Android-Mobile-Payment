package com.fanavacard.mobile.features.card.presentation.card.component

import android.content.res.Configuration
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.core.bank.presentation.mapper.presentation
import com.fanavacard.mobile.core.bank.presentation.model.BankPresentation
import com.fanavacard.mobile.core.ui.card.preview.model.entity.CardPreviewData
import com.fanavacard.mobile.core.ui.component.ActionButton
import com.fanavacard.mobile.core.ui.theme.MobileFanavacardTheme
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardUiModel

@Composable
fun BankCardUiItem(
    card: CardUiModel,
    modifier: Modifier = Modifier,
    onShareClick: (CardId) -> Unit = {},
    onMoreClick: (CardId) -> Unit = {},
    onBalanceClick: (CardId) -> Unit = {}
) {
    val presentation = card.bank.presentation()

    Column(
        modifier = modifier.padding(10.dp)
    ) {

        Header(
            isFavorite = card.isFavorite,
            contentColor = presentation.colors.content,
            onShareClick = { onShareClick(card.id) },
            onMoreClick = { onMoreClick(card.id) }
        )

        Spacer(Modifier.weight(1f))

        CenterContent(
            card = card,
            presentation = presentation
        )

        Spacer(Modifier.weight(1f))

        BalanceChip(
            balance = card.balance,
            onClick = { onBalanceClick(card.id) },
            presentation = presentation
        )
    }
}

@Composable
private fun Header(
    isFavorite: Boolean,
    contentColor: Color,
    onShareClick: () -> Unit,
    onMoreClick: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {

        if (isFavorite) {
            FavoriteBadge()
            Spacer(Modifier.weight(1f))
        }

        ActionButton(
            modifier = Modifier.run { size(22.dp) },
            image = Icons.Default.Share,
            content = null,
            tint = contentColor,
            onClick = onShareClick
        )

        Spacer(Modifier.weight(1f))

        ActionButton(
            modifier = Modifier.size(25.dp),
            image = Icons.Default.MoreVert,
            content = null,
            tint = contentColor,
            onClick = onMoreClick
        )
    }
}

@Composable
private fun CenterContent(
    card: CardUiModel,
    presentation: BankPresentation
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        presentation.logo(Modifier.size(52.dp))

        Text(
            text = maskCardNumber(card.maskedNumber),
            style = MaterialTheme.typography.titleMedium,
            color = presentation.colors.content
        )

        Text(
            text = presentation.displayName,
            style = MaterialTheme.typography.labelMedium,
            color = presentation.colors.content.copy(alpha = .75f)
        )
    }
}

private fun maskCardNumber(number: String): String {
    return if (number.length >= 8) {
        "**** ${number.takeLast(4)}"
    } else {
        number
    }
}

@Composable
private fun FavoriteBadge() {
    Surface(shape = CircleShape, color = MaterialTheme.colorScheme.secondaryContainer) {
        Icon(
            modifier = Modifier.padding(6.dp),
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun BankCardUiItemPreview() {
    MobileFanavacardTheme(dynamicColor = false) {
        BankCardUiItem(card = CardPreviewData.fanava(), modifier = Modifier.padding(24.dp))
    }
}
