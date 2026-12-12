package com.example.recordatoriosapp.data.local

import com.example.recordatoriosapp.data.RecordatorioDao
import com.example.recordatoriosapp.data.RecordatorioEntity
import kotlinx.coroutines.flow.Flow

class RecordatorioRepository(
    private val dao: RecordatorioDao
) {

    fun obtenerTodos(): Flow<List<RecordatorioEntity>> {
        return dao.obtenerTodos()
    }

    suspend fun obtenerPorId(id: Int): RecordatorioEntity? {
        return dao.obtenerPorId(id)
    }

    suspend fun insertar(recordatorio: RecordatorioEntity) {
        dao.insertar(recordatorio)
    }

    suspend fun actualizar(recordatorio: RecordatorioEntity) {
        dao.actualizar(recordatorio)
    }

    suspend fun eliminar(recordatorio: RecordatorioEntity) {
        dao.eliminar(recordatorio)
    }
}