package com.fanavacard.mobile.core.ui.theme

import androidx.compose.ui.graphics.Color
import com.fanavacard.mobile.core.ui.bank.model.BankColorScheme
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services

// ---------------- KAHROBA ----------------

val KahrobaLight = BankColorScheme(
    primary = Color(0xFF0057B8),     // blue
    secondary = Color(0xFF00AEEF),   // cyan
    accent = Color(0xFFFFFFFF),
    background = Color(0xFFEAF4FF),
    content = Color.White
)

val KahrobaDark = BankColorScheme(
    primary = Color(0xFF003B7A),
    secondary = Color(0xFF0077B5),
    accent = Color(0xFFBFE8FF),
    background = Color(0xFF071A2B),
    content = Color.White
)


// ---------------- Balance ----------------

val BalanceLight = BankColorScheme(
    primary = Color(0xFF0A84FF),
    secondary = Color(0xFF5AC8FA),
    accent = Color.White,
    background = Color(0xFFEAF6FF),
    content = Color.White
)

val BalanceDark = BankColorScheme(
    primary = Color(0xFF005FCC),
    secondary = Color(0xFF0077AA),
    accent = Color(0xFFBDEBFF),
    background = Color(0xFF071A22),
    content = Color.White
)


fun Services.colors(dark: Boolean): BankColorScheme =
    when(this) {

        Services.KAHROBA ->
            if(dark) KahrobaDark else KahrobaLight

        Services.BALANCE ->
            if(dark) BalanceDark else BalanceLight

        Services.UNKNOWN ->
            if(dark)
                BankColorScheme(
                    Color.DarkGray,
                    Color.Gray,
                    Color.White,
                    Color.Black,
                    Color.White
                )
            else
                BankColorScheme(
                    Color.LightGray,
                    Color.Gray,
                    Color.Black,
                    Color.White,
                    Color.Black
                )
    }
