package com.fanavacard.mobile.features.service.presentation.model

import com.fanavacard.mobile.features.card.domain.model.entity.CardId
import com.fanavacard.mobile.features.service.domain.model.valueObject.Services

/**
 * Immutable model consumed by the Service UI components.
 *
 * Mirrors CardUiModel: holds identity + the raw [Services] label only. Theme-dependent
 * presentation (icon, colors) is resolved at render time via Services.icon()/colors(isDark)
 * instead of being baked in here — this is what lets the mapping stay a plain function
 * the reducer can call directly, and means dark-mode changes never require re-mapping state.
 */
data class ServiceUiModel(
    val id: CardId,
    val label: Services
)
