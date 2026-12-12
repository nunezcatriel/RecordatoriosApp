package com.example.recordatoriosapp.ui.viewmodel

import com.example.recordatoriosapp.data.Recordatorio

sealed interface RecordatorioUiState {

    data object Cargando : RecordatorioUiState

    data object Vacio : RecordatorioUiState

    data class ConDatos(
        val recordatorios: List<Recordatorio>
    ) : RecordatorioUiState

    data class Error(
        val mensaje: String
    ) : RecordatorioUiState
}