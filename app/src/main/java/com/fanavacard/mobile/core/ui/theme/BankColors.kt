package com.fanavacard.mobile.core.ui.theme

import androidx.compose.ui.graphics.Color
import com.fanavacard.mobile.core.ui.bank.model.BankColorScheme
import com.fanavacard.mobile.features.card.domain.model.valueObject.Bank


// ---------------- FANAVA ----------------

val FanavaLight = BankColorScheme(
    primary = Color(0xFF0057B8),     // blue
    secondary = Color(0xFF00AEEF),   // cyan
    accent = Color(0xFFFFFFFF),
    background = Color(0xFFEAF4FF),
    content = Color.White
)

val FanavaDark = BankColorScheme(
    primary = Color(0xFF003B7A),
    secondary = Color(0xFF0077B5),
    accent = Color(0xFFBFE8FF),
    background = Color(0xFF071A2B),
    content = Color.White
)


// ---------------- BLUBANK ----------------

val BluLight = BankColorScheme(
    primary = Color(0xFF0A84FF),
    secondary = Color(0xFF5AC8FA),
    accent = Color.White,
    background = Color(0xFFEAF6FF),
    content = Color.White
)

val BluDark = BankColorScheme(
    primary = Color(0xFF005FCC),
    secondary = Color(0xFF0077AA),
    accent = Color(0xFFBDEBFF),
    background = Color(0xFF071A22),
    content = Color.White
)


// ---------------- MELLI ----------------

val MelliLight = BankColorScheme(
    primary = Color(0xFF006B3F),     // green logo color
    secondary = Color(0xFFF4C430),   // gold
    accent = Color.White,
    background = Color(0xFFEFFFF5),
    content = Color.White
)

val MelliDark = BankColorScheme(
    primary = Color(0xFF004D2C),
    secondary = Color(0xFFD4AF37),
    accent = Color(0xFFFFE89A),
    background = Color(0xFF071A13),
    content = Color.White
)


// ---------------- SADERAT ----------------

val SaderatLight = BankColorScheme(
    primary = Color(0xFFD71920),     // red
    secondary = Color(0xFF8B0000),
    accent = Color.White,
    background = Color(0xFFFFEEEE),
    content = Color.White
)

val SaderatDark = BankColorScheme(
    primary = Color(0xFF9B111E),
    secondary = Color(0xFFFF5252),
    accent = Color(0xFFFFB3B3),
    background = Color(0xFF260708),
    content = Color.White
)


// ---------------- PASARGAD ----------------

val PasargadLight = BankColorScheme(
    primary = Color(0xFF003B71),
    secondary = Color(0xFF00AEEF),
    accent = Color.White,
    background = Color(0xFFEAF5FF),
    content = Color.White
)

val PasargadDark = BankColorScheme(
    primary = Color(0xFF00264D),
    secondary = Color(0xFF0086B3),
    accent = Color(0xFF9FEAFF),
    background = Color(0xFF071522),
    content = Color.White
)


// ---------------- TEJARAT ----------------

val TejaratLight = BankColorScheme(
    primary = Color(0xFF00843D),
    secondary = Color(0xFF00B050),
    accent = Color.White,
    background = Color(0xFFEFFFF5),
    content = Color.White
)

val TejaratDark = BankColorScheme(
    primary = Color(0xFF005C2B),
    secondary = Color(0xFF00A060),
    accent = Color(0xFFA8FFCF),
    background = Color(0xFF061A10),
    content = Color.White
)



fun Bank.colors(dark: Boolean): BankColorScheme =
    when(this) {

        Bank.FANAVA ->
            if(dark) FanavaDark else FanavaLight

        Bank.BLUBANK ->
            if(dark) BluDark else BluLight

        Bank.MELLI ->
            if(dark) MelliDark else MelliLight

        Bank.SADERAT ->
            if(dark) SaderatDark else SaderatLight

        Bank.PASARGADd ->
            if(dark) PasargadDark else PasargadLight

        Bank.TEJARAT ->
            if(dark) TejaratDark else TejaratLight

        Bank.UNKNOWN ->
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
