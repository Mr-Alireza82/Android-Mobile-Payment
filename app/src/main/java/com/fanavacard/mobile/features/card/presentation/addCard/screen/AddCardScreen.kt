package com.fanavacard.mobile.features.card.presentation.addCard.screen

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.fanavacard.mobile.core.bank.presentation.mapper.presentation
import com.fanavacard.mobile.core.ui.component.CardNumberInput
import com.fanavacard.mobile.features.card.domain.model.aggregate.CardRegistration
import com.fanavacard.mobile.features.card.presentation.addCard.component.CardTemplate
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardEvent
import com.fanavacard.mobile.features.card.presentation.addCard.contract.AddCardIntent
import com.fanavacard.mobile.features.card.presentation.addCard.viewmodel.AddCardViewModel
import kotlinx.coroutines.flow.collectLatest

@Composable
fun AddCardScreen(
    modifier: Modifier = Modifier,
    viewModel: AddCardViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onScanCard: () -> Unit,
    onAddCard: (CardRegistration) -> Unit
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    val expireMonthFocus = remember { FocusRequester() }
    val expireYearFocus = remember { FocusRequester() }
    val titleFocus = remember { FocusRequester() }

    LaunchedEffect(viewModel) {
        viewModel.events.collectLatest { event ->
            when (event) {
                AddCardEvent.OnBack -> onBack()
                is AddCardEvent.CardAdded -> onAddCard(event.card)
                is AddCardEvent.ShowMessage ->
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show() // swap for a SnackbarHost when you add one
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        CardTemplate(
            bankUi = state.bank.presentation(),
            cardNumber = state.cardNumber,
            expireMonth = state.expireMonth,
            expireYear = state.expireYear,
            title = state.title
        )

        Spacer(Modifier.height(15.dp))

        // Scan Card / Card Number row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Card Number",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal
            )

            Spacer(Modifier.weight(1f))

            Text(
                modifier = Modifier
                    .clickable(onClick = onScanCard)
                    .padding(10.dp),
                text = "Scan Card",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Normal
            )
        }

        CardNumberInput(
            value = state.cardNumber,
            onValueChange = { number ->
                viewModel.onIntent(
                    AddCardIntent.CardNumberChanged(
                        number = number
                    )
                )
            },
            isError = state.isCardNumberError,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(15.dp))

        Text(
            text = "Expire Date",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Normal
        )

        Spacer(Modifier.height(5.dp))

        // Expire month + year
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            OutlinedTextField(
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(expireMonthFocus),
                value = state.expireMonth,
                onValueChange = {
                    viewModel.onIntent(
                        AddCardIntent.ExpireMonthChange(month = it)
                    )
                },
                label = {
                    Text("Expire Month")
                },
                isError = state.isExpireMonthError,
                supportingText = state.expireMonthError?.let { message ->
                    {
                        Text(message)
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (state.isExpireMonthReady) {
                            expireYearFocus.requestFocus()
                        }
                    }
                ),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    errorContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                )
            )

            OutlinedTextField(
                modifier = Modifier
                    .weight(1f)
                    .focusRequester(expireYearFocus),
                value = state.expireYear,
                onValueChange = {
                    viewModel.onIntent(
                        AddCardIntent.ExpireYearChange(year = it)
                    )
                },
                label = {
                    Text("Expire Year")
                },
                isError = state.isExpireYearError,
                supportingText = state.expireYearError?.let { message ->
                    {
                        Text(message)
                    }
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        if (state.isExpireYearReady) {
                            titleFocus.requestFocus()
                        }
                    }
                ),
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                    errorContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                )
            )
        }

        Spacer(Modifier.height(15.dp))

        Text(
            text = "Title (optional)",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Normal
        )

        Spacer(Modifier.height(5.dp))

        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(titleFocus),
            value = state.title,
            onValueChange = {
                viewModel.onIntent(
                    AddCardIntent.TitleChange(title = it)
                )
            },
            label = {
                Text("Title")
            },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    viewModel.onIntent(
                        AddCardIntent.AddCardClicked
                    )
                }
            ),
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                errorContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest
            )
        )

        Spacer(Modifier.height(15.dp))

        // Default card
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = state.isDefault,
                onCheckedChange = {
                    viewModel.onIntent(
                        AddCardIntent.DefaultCardChange(default = it)
                    )
                }
            )

            Text(
                text = "Set as default card",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Normal
            )
        }

        Spacer(Modifier.height(10.dp))

        // Save button
        Button(
            onClick = {
                viewModel.onIntent(
                    AddCardIntent.AddCardClicked
                )
            },
            enabled = !state.isSubmitting,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            ),
            contentPadding = PaddingValues(
                horizontal = 16.dp,
                vertical = 16.dp
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = if (state.isSubmitting) {
                    "Saving..."
                } else {
                    "Save Card"
                },
                color = MaterialTheme.colorScheme.background,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
