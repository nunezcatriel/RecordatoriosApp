package com.example.recordatoriosapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recordatorios")
data class RecordatorioEntity(
    @PrimaryKey
    val id: Int,
    val titulo: String,
    val categoria: String,
    val prioridad: String,
    val estado: String,
    val descripcion: String? = null,
    val fecha: Long = System.currentTimeMillis(),
    val sincronizacionPendiente: Boolean = true
)