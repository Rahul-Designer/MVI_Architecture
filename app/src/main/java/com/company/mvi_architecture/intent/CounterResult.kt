package com.company.mvi_architecture.intent

sealed interface CounterResult {
    data class UpdatedCounter(val counter: Int) : CounterResult
}