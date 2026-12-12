package com.example.recordatoriosapp.data.local

import com.example.recordatoriosapp.data.Categoria
import com.example.recordatoriosapp.data.Prioridad
import com.example.recordatoriosapp.data.Estado
import com.example.recordatoriosapp.data.Recordatorio
import com.example.recordatoriosapp.data.RecordatorioEntity

// Convierte el modelo de la aplicación en una entidad Room
fun Recordatorio.toEntity(): RecordatorioEntity {
    return RecordatorioEntity(
        id = id,
        titulo = titulo,
        categoria = categoria.nombre,
        prioridad = prioridad.nombre,
        estado = estado.nombre,
        descripcion = descripcion
    )
}

// Convierte una entidad Room en un modelo de la aplicación
fun RecordatorioEntity.toRecordatorio(): Recordatorio {
    val categoriaModelo = when (categoria) {
        "Trabajo" -> Categoria.Trabajo
        "Estudio" -> Categoria.Estudio
        "Personal" -> Categoria.Personal
        else -> throw IllegalArgumentException("Categoría desconocida: $categoria")
    }

    val prioridadModelo = when (prioridad) {
        "Alta" -> Prioridad.Alta
        "Media" -> Prioridad.Media
        "Baja" -> Prioridad.Baja
        else -> throw IllegalArgumentException("Prioridad desconocida: $prioridad")
    }

    val estadoModelo = when (estado) {
        "Pendiente" -> Estado.Pendiente
        "Completado" -> Estado.Completado
        else -> throw IllegalArgumentException("Estado desconocido: $estado")
    }

    return Recordatorio(
        id = id,
        titulo = titulo,
        categoria = categoriaModelo,
        prioridad = prioridadModelo,
        estado = estadoModelo,
        descripcion = descripcion
    )
}
