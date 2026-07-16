package com.fanavacard.mobile.core.money.presentation.mapper.dto

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CurrencyBitcoin
import androidx.compose.material.icons.filled.CurrencyPound
import androidx.compose.material.icons.filled.CurrencyYen
import androidx.compose.material.icons.filled.Euro
import com.fanavacard.mobile.core.money.domain.model.valueObject.Currency
import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel

/**
 * Maps domain Currency -> CurrencyUiModel.
 *
 * TODO: displayName should come from Android string resources
 * (R.string.currency_usd, etc.) for proper localization instead of
 * hardcoded English text. Left as plain strings here to keep the example
 * self-contained; wire up stringResource(...) at the call site or pass a
 * Context/Resources in once this moves into a real composable-aware layer.
 */
object CurrencyUiMapper {

    fun map(currency: Currency): CurrencyUiModel =
        KNOWN.getOrElse(currency) { fallback(currency) }

    private fun fallback(currency: Currency): CurrencyUiModel =
        CurrencyUiModel(
            code = currency.name,
            displayName = currency.name,
            icon = if (currency.isCrypto) Icons.Filled.CurrencyBitcoin else null
        )

    private val KNOWN: Map<Currency, CurrencyUiModel> = mapOf(
        Currency.USD to CurrencyUiModel(
            code = "USD",
            displayName = "United States Dollar",
            icon = Icons.Filled.AttachMoney
        ),
        Currency.EUR to CurrencyUiModel(
            code = "EUR",
            displayName = "Euro",
            icon = Icons.Filled.Euro
        ),
        Currency.GBP to CurrencyUiModel(
            code = "GBP",
            displayName = "British Pound Sterling",
            icon = Icons.Filled.CurrencyPound
        ),
        Currency.JPY to CurrencyUiModel(
            code = "JPY",
            displayName = "Japanese Yen",
            icon = Icons.Filled.CurrencyYen
        ),
        Currency.BTC to CurrencyUiModel(
            code = "BTC",
            displayName = "Bitcoin",
            icon = Icons.Filled.CurrencyBitcoin
        ),
        Currency.ETH to CurrencyUiModel(
            code = "ETH",
            displayName = "Ethereum",
            icon = Icons.Filled.CurrencyBitcoin
        )
        // Add remaining currencies as design/product provides icons & names for them.
    )
}