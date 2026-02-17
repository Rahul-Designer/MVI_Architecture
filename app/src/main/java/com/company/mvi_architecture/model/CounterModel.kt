package com.company.mvi_architecture.model


class CounterModel {
    private var counter : Int = 0

    fun increment(){
        counter++
    }

    fun decrement(){
        counter--
    }

    fun getCounter() : Int{
        return counter
    }
}