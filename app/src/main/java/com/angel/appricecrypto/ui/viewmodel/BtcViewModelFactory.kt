package com.angel.appricecrypto.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.angel.appricecrypto.data.repository.BtcRepository

class BtcViewModelFactory(
    private val repository: BtcRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(BtcViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return BtcViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

