package com.fanavacard.mobile.features.card.presentation.card.component

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.fanavacard.mobile.core.money.presentation.component.CurrencyIcon
import com.fanavacard.mobile.core.bank.presentation.model.BankPresentation
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.MoneyUiModel

@Composable
fun BalanceChip(
    balance: BalanceUiState,
    onClick: () -> Unit,
    presentation: BankPresentation,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        shape = MaterialTheme.shapes.large
    ) {

        Crossfade(
            modifier = Modifier.fillMaxSize(),
            targetState = balance,
            label = "BalanceState"
        ) { state ->

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomCenter
            ) {

                when (state) {

                    BalanceUiState.Hidden ->
                        PrivacyContent(onClick, presentation)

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
    onClick: () -> Unit,
    presentation: BankPresentation
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .requiredHeight(34.dp)
            .defaultMinSize(minWidth = 1.dp),
        contentPadding = PaddingValues(
            horizontal = 16.dp,
            vertical = 0.dp
        ),
        colors = ButtonDefaults.buttonColors(
            containerColor = presentation.colors.primary
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Balance",
                color = presentation.colors.content,
                style = MaterialTheme.typography.labelMedium,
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
    balance: MoneyUiModel
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CurrencyIcon(balance.currency)

            Text(
                text = balance.currency.code,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Text(
            modifier = Modifier.fillMaxWidth().padding(start = 2.dp),
            text = balance.amount,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

/*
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
                    MoneyUiModel(
                        label = "Balance",
                        amount = "12,450,000",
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
*/
