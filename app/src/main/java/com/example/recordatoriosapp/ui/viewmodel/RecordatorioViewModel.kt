
package com.example.recordatoriosapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recordatoriosapp.data.Recordatorio
import com.example.recordatoriosapp.data.Categoria
import com.example.recordatoriosapp.data.Prioridad
import com.example.recordatoriosapp.data.Estado
import com.example.recordatoriosapp.data.local.RecordatorioRepository
import com.example.recordatoriosapp.data.local.toRecordatorio
import com.example.recordatoriosapp.data.local.toEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class RecordatorioViewModel(
    private val repository: RecordatorioRepository
) : ViewModel() {

    // Lista de recordatorios observada desde Room
    val recordatorios = repository.obtenerTodos()
        .map { lista ->
            lista.map { it.toRecordatorio() }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Carga inicial de datos de ejemplo si la base está vacía
    init {
        viewModelScope.launch {
            val existentes = repository.obtenerTodos().first()

            if (existentes.isEmpty()) {
                val ejemplos = listOf(
                    Recordatorio(
                        1,
                        "Entregar actividad mobile",
                        Categoria.Estudio,
                        Prioridad.Alta,
                        Estado.Pendiente
                    ),
                    Recordatorio(
                        2,
                        "Revisar documentación",
                        Categoria.Trabajo,
                        Prioridad.Media,
                        Estado.Pendiente
                    ),
                    Recordatorio(
                        3,
                        "Ir al gimnasio",
                        Categoria.Personal,
                        Prioridad.Baja,
                        Estado.Completado
                    ),
                    Recordatorio(
                        4,
                        "Estudiar Kotlin",
                        Categoria.Estudio,
                        Prioridad.Alta,
                        Estado.Pendiente
                    )
                )

                ejemplos.forEach { recordatorio ->
                    repository.insertar(recordatorio.toEntity())
                }
            }
        }
    }

    // Crear un nuevo recordatorio
    fun crearRecordatorio(recordatorio: Recordatorio) {
        viewModelScope.launch {
            repository.insertar(recordatorio.toEntity())
        }
    }
}