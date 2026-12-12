    package com.example.recordatoriosapp.data

    sealed class Categoria(val nombre: String) {
        object Trabajo : Categoria("Trabajo")
        object Estudio : Categoria("Estudio")
        object Personal : Categoria("Personal")
    }

    sealed class Prioridad(val nombre: String) {
        object Alta : Prioridad("Alta")
        object Media : Prioridad("Media")
        object Baja : Prioridad("Baja")
    }

    sealed class Estado(val nombre: String) {
        object Pendiente : Estado("Pendiente")
        object Completado : Estado("Completado")
    }

    data class Recordatorio(
        val id: Int,
        val titulo: String,
        val categoria: Categoria,
        val prioridad: Prioridad,
        val estado: Estado,
        val descripcion: String? = null
    )