package com.example.recordatoriosapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.recordatoriosapp.data.local.RecordatorioRepository

class RecordatorioViewModelFactory(
    private val repository: RecordatorioRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RecordatorioViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RecordatorioViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido")
    }
}