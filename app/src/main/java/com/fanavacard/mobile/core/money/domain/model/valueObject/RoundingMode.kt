package com.fanavacard.mobile.core.money.domain.model.valueObject

enum class RoundingMode(val java: java.math.RoundingMode) {
    HALF_UP(java.math.RoundingMode.HALF_UP),
    HALF_EVEN(java.math.RoundingMode.HALF_EVEN),
    DOWN(java.math.RoundingMode.DOWN),
    UP(java.math.RoundingMode.UP)
}