package com.fanavacard.mobile.core.ui.card.component

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.fanavacard.mobile.core.ui.bank.mapper.presentation
import com.fanavacard.mobile.core.ui.bank.model.BankPresentation
import com.fanavacard.mobile.core.ui.card.preview.model.entity.CardPreviewData
import com.fanavacard.mobile.core.ui.component.ActionButton
import com.fanavacard.mobile.core.ui.theme.MobileFanavacardTheme
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.presentation.model.aggregate.CardUiModel

@Composable
fun BankCardUiItem(
    card: CardUiModel,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    onShareClick: (CardId) -> Unit = {},
    onMoreClick: (CardId) -> Unit = {},
    onBalanceClick: (CardId) -> Unit = {}
) {
    val presentation = card.bank.presentation()

    Card(
        modifier = modifier
            .aspectRatio(0.88f)
            .clickable(onClick = onClick),
        shape = PaymentCardShape,
        colors = CardDefaults.cardColors(containerColor = presentation.colors.accent)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {

            Header(
                isFavorite = card.isFavorite,
                contentColor = presentation.colors.content,
                onShareClick = { onShareClick(card.id) },
                onMoreClick = { onMoreClick(card.id) }
            )

            Spacer(Modifier.weight(1f))

            CenterContent(card = card, presentation = presentation)

            Spacer(Modifier.weight(1f))

            BalanceChip(
                balance = card.balance,
                onClick = { onBalanceClick(card.id) }
            )
        }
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

        if (isFavorite) FavoriteBadge()

        Spacer(Modifier.weight(1f))

        ActionButton(image = Icons.Default.Share, content = null, tint = contentColor, onClick = onShareClick)

        Spacer(Modifier.width(8.dp))

        ActionButton(image = Icons.Default.MoreVert, content = null, tint = contentColor, onClick = onMoreClick)
    }
}

@Composable
private fun CenterContent(card: CardUiModel, presentation: BankPresentation) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {

        presentation.logo(Modifier.size(52.dp))

        Spacer(Modifier.height(16.dp))

        Text(text = card.maskedNumber, style = MaterialTheme.typography.titleMedium, color = presentation.colors.content)

        Spacer(Modifier.height(6.dp))

        Text(
            text = presentation.displayName,
            style = MaterialTheme.typography.bodyMedium,
            color = presentation.colors.content.copy(alpha = .75f)
        )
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
