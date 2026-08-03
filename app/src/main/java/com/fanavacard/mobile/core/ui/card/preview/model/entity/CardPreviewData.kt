package com.fanavacard.mobile.core.ui.card.preview.model.entity

import com.fanavacard.mobile.core.money.presentation.model.valueObject.CurrencyUiModel
import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank
import com.fanavacard.mobile.features.card.presentation.card.model.aggregate.CardUiModel
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.BalanceUiState
import com.fanavacard.mobile.features.card.presentation.card.model.valueObject.MoneyUiModel

@Suppress("SpellCheckingInspection")
object CardPreviewData {

    fun fanava() =

        CardUiModel(

            id = CardId(1),

            bank = Bank.FANAVA,

            maskedNumber = "6037 **** **** 1111",

            balance = BalanceUiState.Visible(
                MoneyUiModel(
                    label = "موجودی",
                    amount = "12,450,000",
                    currency = CurrencyUiModel(
                        code = "IRR",
                        displayName = "Iranian Rial",
                        icon = null
                    )
                )
            ),

            isFavorite = true

        )
}
