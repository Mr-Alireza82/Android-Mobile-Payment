package com.fanavacard.mobile.features.service.presentation.model

import androidx.compose.ui.graphics.Color
import com.fanavacard.mobile.core.bank.presentation.model.BankColorScheme
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services

// ----------------------------------------------------
// KAHROBA (Electricity)
// ----------------------------------------------------

val KahrobaLight = BankColorScheme(
    primary = Color(0xFF1565C0),
    secondary = Color(0xFF42A5F5),
    accent = Color.White,
    background = Color(0xFFEAF4FF),
    content = Color.Black
)

val KahrobaDark = BankColorScheme(
    primary = Color(0xFF0D47A1),
    secondary = Color(0xFF1976D2),
    accent = Color(0xFFBBDEFB),
    background = Color(0xFF081522),
    content = Color.White
)

// ----------------------------------------------------
// CARD TO CARD (Money Transfer)
// ----------------------------------------------------

val CardToCardLight = BankColorScheme(
    primary = Color(0xFF2E7D32),
    secondary = Color(0xFF66BB6A),
    accent = Color.White,
    background = Color(0xFFEAF8EC),
    content = Color.Black
)

val CardToCardDark = BankColorScheme(
    primary = Color(0xFF1B5E20),
    secondary = Color(0xFF388E3C),
    accent = Color(0xFFC8E6C9),
    background = Color(0xFF08180D),
    content = Color.White
)

// ----------------------------------------------------
// INTERNET
// ----------------------------------------------------

val InternetLight = BankColorScheme(
    primary = Color(0xFF6A1B9A),
    secondary = Color(0xFFAB47BC),
    accent = Color.White,
    background = Color(0xFFF5EAFC),
    content = Color.Black
)

val InternetDark = BankColorScheme(
    primary = Color(0xFF4A148C),
    secondary = Color(0xFF8E24AA),
    accent = Color(0xFFE1BEE7),
    background = Color(0xFF15091F),
    content = Color.White
)

// ----------------------------------------------------
// CHARGE (Mobile Recharge)
// ----------------------------------------------------

val ChargeLight = BankColorScheme(
    primary = Color(0xFFEF6C00),
    secondary = Color(0xFFFFA726),
    accent = Color.White,
    background = Color(0xFFFFF3E6),
    content = Color.Black
)

val ChargeDark = BankColorScheme(
    primary = Color(0xFFE65100),
    secondary = Color(0xFFFB8C00),
    accent = Color(0xFFFFE0B2),
    background = Color(0xFF221206),
    content = Color.White
)

// ----------------------------------------------------
// RECEIPT
// ----------------------------------------------------

val ReceiptLight = BankColorScheme(
    primary = Color(0xFF795548),
    secondary = Color(0xFFA1887F),
    accent = Color.White,
    background = Color(0xFFF5F0ED),
    content = Color.Black
)

val ReceiptDark = BankColorScheme(
    primary = Color(0xFF4E342E),
    secondary = Color(0xFF6D4C41),
    accent = Color(0xFFD7CCC8),
    background = Color(0xFF181210),
    content = Color.White
)

// ----------------------------------------------------
// BALANCE
// ----------------------------------------------------

val BalanceLight = BankColorScheme(
    primary = Color(0xFF0288D1),
    secondary = Color(0xFF4FC3F7),
    accent = Color.White,
    background = Color(0xFFEAF8FF),
    content = Color.Black
)

val BalanceDark = BankColorScheme(
    primary = Color(0xFF01579B),
    secondary = Color(0xFF039BE5),
    accent = Color(0xFFB3E5FC),
    background = Color(0xFF07161D),
    content = Color.White
)

// ----------------------------------------------------
// UNKNOWN
// ----------------------------------------------------

private val UnknownLight = BankColorScheme(
    primary = Color(0xFF9E9E9E),
    secondary = Color(0xFFBDBDBD),
    accent = Color.Black,
    background = Color(0xFFF5F5F5),
    content = Color.Black
)

private val UnknownDark = BankColorScheme(
    primary = Color(0xFF424242),
    secondary = Color(0xFF616161),
    accent = Color.White,
    background = Color(0xFF121212),
    content = Color.White
)

// ----------------------------------------------------

fun Services.colors(dark: Boolean): BankColorScheme =
    when (this) {

        Services.KAHROBA ->
            if (dark) KahrobaDark else KahrobaLight

        Services.CARD_TO_CARD ->
            if (dark) CardToCardDark else CardToCardLight

        Services.INTERNET ->
            if (dark) InternetDark else InternetLight

        Services.CHARGE ->
            if (dark) ChargeDark else ChargeLight

        Services.RECEIPT ->
            if (dark) ReceiptDark else ReceiptLight

        Services.BALANCE ->
            if (dark) BalanceDark else BalanceLight

        Services.UNKNOWN ->
            if (dark) UnknownDark else UnknownLight
    }
