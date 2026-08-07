package com.fanavacard.mobile.features.card.presentation.addCard.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.fanavacard.mobile.core.bank.presentation.mapper.presentation
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.presentation.addCard.component.CardTemplate
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardIntent
import com.fanavacard.mobile.features.card.presentation.addCard.viewmodel.AddCardViewModel

@Composable
fun AddCardScreen(
    modifier: Modifier = Modifier,
    viewModel: AddCardViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onScanCard: () -> Unit,
    onAddCard: (CardRegistration) -> Unit
) {

    val state by viewModel.state.collectAsState()

    var cardNumber by remember { mutableStateOf("") }
    var expireMonth by remember { mutableStateOf("") }
    var expireYear by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var defaultCard by remember { mutableStateOf(false) }

    var cardNumberErrorMessage by rememberSaveable { mutableStateOf("") }
    var expireMonthErrorMessage by rememberSaveable { mutableStateOf("") }
    var expireYearErrorMessage by rememberSaveable { mutableStateOf("") }
    var titleErrorMessage by rememberSaveable { mutableStateOf("") }
    var defaultCardErrorMessage by rememberSaveable { mutableStateOf("") }

    var isCardNumberError by rememberSaveable { mutableStateOf(false) }
    var isExpireMonthError by rememberSaveable { mutableStateOf(false) }
    var isExpireYearError by rememberSaveable { mutableStateOf(false) }
    var isTitleError by rememberSaveable { mutableStateOf(false) }
    var isDefaultCardError by rememberSaveable { mutableStateOf(false) }

    fun checkAddCard() {
        CardRegistration
    }

    Column(modifier = modifier.fillMaxSize().padding(10.dp)) {

        CardTemplate(
            bankUi = state.bank.presentation(),
            cardNumber = state.cardNumber,
            expireMonth = state.expireMonth,
            expireYear = state.expireYear,
            title = state.title
        )

        Spacer(Modifier.height(15.dp))

        Row(modifier = Modifier.fillMaxWidth()) {

            Text(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onScanCard)
                    .padding(10.dp),
                text = "Scan Card",
                color = MaterialTheme.colorScheme.tertiaryContainer,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal
            )

            Spacer(Modifier.weight(1f))

            Text(
                text = "Card Number",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal
            )
        }

        TextField(
            value = cardNumber,
            onValueChange = {
                cardNumber = it
                viewModel.onIntent(AddCardIntent.CardNumberChanged(number = it))
            },
            label = { Text("Card Number") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal,
                imeAction = ImeAction.Done
            ),
            singleLine = true
        )

        Spacer(Modifier.height(15.dp))

        Text(
            text = "Expire Date",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Normal
        )

        Row(modifier = Modifier.fillMaxWidth()) {

            TextField(
                value = expireMonth,
                onValueChange = {
                    expireMonth = it
                    viewModel.onIntent(AddCardIntent.ExpireMonthChange(month = it))
                },
                label = { Text("Expire Month") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                ),
                singleLine = true
            )

            Spacer(Modifier.weight(1f).padding(10.dp))

            TextField(
                value = expireYear,
                onValueChange = {
                    expireYear = it
                    viewModel.onIntent(AddCardIntent.ExpireYearChange(year = it))
                },
                label = { Text("Expire Year") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                ),
                singleLine = true
            )

        }

        Spacer(Modifier.height(15.dp))

        Text(
            text = "Title (optional)",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Normal
        )

        TextField(
            value = title,
            onValueChange = {
                title = it
                viewModel.onIntent(AddCardIntent.TitleChange(title = it))
            },
            label = { Text("Title") }
        )

        Spacer(Modifier.height(15.dp))

        Row(modifier = Modifier.fillMaxWidth()) {

            Checkbox(
                checked = defaultCard,
                onCheckedChange = {
                    defaultCard = it
                    viewModel.onIntent(AddCardIntent.DefaultCardChange(default = it))
                }
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = "Set as default card",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal
            )
        }

        Button(
            onClick = { checkAddCard() },
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 0.dp
            )
        ) {
            Text(
                text = "Save Card",
                color = MaterialTheme.colorScheme.background,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
