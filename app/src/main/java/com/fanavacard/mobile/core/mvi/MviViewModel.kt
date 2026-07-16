package com.fanavacard.mobile.core.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * S = State observed by the UI.
 * I = Intent sent by the UI.
 * E = one-shot Event consumed by the UI (navigation, snackbars...).
 * C = internal PartialChange produced by intent handling / use case results,
 *     folded into state purely by [reducer]. Splitting this from [I] is what keeps
 *     `reduce` a pure, trivially-testable function even though intent handling itself
 *     is full of side effects (coroutines, use case calls).
 */
abstract class MviViewModel<S, I, E, C>(
    initialState: S,
    private val reducer: Reducer<S, C>
) : ViewModel() {

    private val _state = MutableStateFlow(initialState)
    val state: StateFlow<S> = _state.asStateFlow()

    private val _events = Channel<E>(Channel.BUFFERED)
    val events: Flow<E> = _events.receiveAsFlow()

    abstract fun onIntent(intent: I)

    protected fun reduce(change: C) {
        _state.update { reducer.reduce(it, change) }
    }

    protected fun sendEvent(event: E) {
        viewModelScope.launch { _events.send(event) }
    }
}
