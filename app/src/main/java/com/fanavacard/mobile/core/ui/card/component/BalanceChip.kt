package com.fanavacard.mobile.core.ui.card.component

import android.content.res.Configuration
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.core.money.presentation.component.CurrencyIcon
import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel
import com.fanavacard.mobile.core.ui.theme.MobileFanavacardTheme
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiModel
import com.fanavacard.mobile.features.card.presentation.model.valueObject.BalanceUiState
import kotlinx.coroutines.delay

@Composable
fun BalanceChip(
    balance: BalanceUiState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(200.dp)
            .height(72.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = MaterialTheme.shapes.large
    ) {

        Crossfade(
            targetState = balance,
            label = "BalanceState"
        ) { state ->

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                when (state) {

                    BalanceUiState.Hidden ->
                        PrivacyContent(onClick)

                    BalanceUiState.Loading ->
                        Progress()

                    is BalanceUiState.Visible ->
                        BalanceVisibleContent(state.balance)

                    is BalanceUiState.Error ->
                        Retry(
                            message = state.message,
                            onRetry = onClick
                        )
                }
            }
        }
    }
}

@Composable
private fun PrivacyContent(
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.fillMaxSize()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            Icon(
                imageVector = Icons.Default.Visibility,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )

            Text(
                text = "Show Balance",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun Progress() {
    CircularProgressIndicator(
        modifier = Modifier.size(24.dp),
        strokeWidth = 2.dp
    )
}

@Composable
private fun Retry(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        Text(
            text = message,
            style = MaterialTheme.typography.labelSmall
        )

        TextButton(onClick = onRetry) {
            Text("Retry")
        }
    }
}

@Composable
private fun BalanceVisibleContent(
    balance: BalanceUiModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = balance.label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            Text(
                text = balance.value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            CurrencyIcon(balance.currency)

            Text(
                text = balance.currency.code,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(
    name = "Light",
    showBackground = true
)
@Preview(
    name = "Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
private fun BalanceChipPreview() {

    MobileFanavacardTheme(dynamicColor = false) {

        var state by remember {
            mutableStateOf<BalanceUiState>(
                BalanceUiState.Hidden
            )
        }

        LaunchedEffect(state) {

            if (state == BalanceUiState.Loading) {

                delay(2000)

                state = BalanceUiState.Visible(
                    BalanceUiModel(
                        label = "Balance",
                        value = "12,450,000",
                        currency = CurrencyUiModel(
                            code = "IRR",
                            displayName = "Iranian Rial",
                            icon = null
                        )
                    )
                )
            }
        }

        BalanceChip(
            balance = state,
            onClick = {

                state = when (state) {

                    BalanceUiState.Hidden ->
                        BalanceUiState.Loading

                    is BalanceUiState.Error ->
                        BalanceUiState.Loading

                    is BalanceUiState.Visible ->
                        BalanceUiState.Hidden

                    BalanceUiState.Loading ->
                        BalanceUiState.Loading
                }
            },
            modifier = Modifier.padding(16.dp)
        )
    }
}
