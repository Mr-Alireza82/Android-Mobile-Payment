package com.fanavacard.mobile.core.mvi

fun interface Reducer<S, C> {
    fun reduce(state: S, change: C): S
}
