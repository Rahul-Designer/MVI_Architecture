package com.company.mvi_architecture.view

import androidx.lifecycle.ViewModel
import com.company.mvi_architecture.intent.CounterAction
import com.company.mvi_architecture.intent.CounterIntent
import com.company.mvi_architecture.intent.CounterResult
import com.company.mvi_architecture.model.CounterModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CounterViewModel : ViewModel() {

    private val counterModel = CounterModel()

    private var _uiState = MutableStateFlow(CounterUiState())
    val uiState: StateFlow<CounterUiState> = _uiState.asStateFlow()


    fun onIntent(intent : CounterIntent){
        when(intent){
            CounterIntent.Increment -> {
                handleAction(CounterAction.IncrementClicked)
            }
            CounterIntent.Decrement -> {
                handleAction(CounterAction.DecrementClicked)
            }
        }
    }

    fun handleAction(action : CounterAction){
        when(action){
            CounterAction.IncrementClicked -> {
                counterModel.increment()
                reduce(CounterResult.UpdatedCounter(counter = counterModel.getCounter()))
            }
            CounterAction.DecrementClicked -> {
                counterModel.decrement()
                reduce(CounterResult.UpdatedCounter(counter = counterModel.getCounter()))
            }
        }
    }

    fun reduce(result : CounterResult){
        when(result){
            is CounterResult.UpdatedCounter -> {
                _uiState.update { it.copy(counter = result.counter) }
            }
        }
    }



}