package com.company.mvi_architecture.intent

sealed interface CounterIntent {
    data object Increment : CounterIntent
    data object Decrement : CounterIntent
}