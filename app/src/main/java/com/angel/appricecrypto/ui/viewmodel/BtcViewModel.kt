package com.angel.appricecrypto.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.angel.appricecrypto.data.repository.BtcRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.isActive

data class BtcUiState(val price: Double, val signal: String)

class BtcViewModel(private val repository: BtcRepository) : ViewModel() {

    private val _state = MutableStateFlow(BtcUiState(0.0, "WAIT"))
    val state: StateFlow<BtcUiState> = _state

    init {
        startRefreshing()
    }

    private fun startRefreshing() {
        viewModelScope.launch {
            try {
                refreshPriceAndSignal()
            } catch (e: Exception) {
                //_state.value = BtcUiState(0.0, "ERROR")
                e.printStackTrace()
            }

            while (isActive) {
                delay(10_000)
                try {
                    refreshPriceAndSignal()
                } catch (e: Exception) {
                   // _state.value = BtcUiState(0.0, "ERROR")
                    e.printStackTrace()
                }
            }
        }
    }

    private suspend fun refreshPriceAndSignal() {
        val price = repository.getPrice()
        val signal = repository.getSignal(price)
        _state.value = BtcUiState(price, signal)
    }
}

