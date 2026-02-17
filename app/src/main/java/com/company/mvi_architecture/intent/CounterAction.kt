package com.company.mvi_architecture.intent

sealed interface CounterAction {
    object IncrementClicked : CounterAction
    object DecrementClicked : CounterAction
}