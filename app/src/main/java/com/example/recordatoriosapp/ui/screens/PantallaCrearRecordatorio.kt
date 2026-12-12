
package com.example.recordatoriosapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recordatoriosapp.data.Categoria
import com.example.recordatoriosapp.data.Prioridad
import com.example.recordatoriosapp.data.Estado
import com.example.recordatoriosapp.data.Recordatorio
import com.example.recordatoriosapp.ui.viewmodel.RecordatorioViewModel

@Composable
fun PantallaCrearRecordatorio(
    viewModel: RecordatorioViewModel
) {
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf<Categoria>(Categoria.Trabajo) }
    var prioridad by remember { mutableStateOf<Prioridad>(Prioridad.Media) }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Crear recordatorio")

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = descripcion,
            onValueChange = {
                if (it.length <= 200) descripcion = it
            },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Categoría")

        val categorias = listOf(
            Categoria.Trabajo,
            Categoria.Estudio,
            Categoria.Personal
        )

        categorias.forEach { opcion ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = categoria == opcion,
                    onClick = { categoria = opcion }
                )
                Text(opcion.nombre)
            }
        }

        Text("Prioridad")

        val prioridades = listOf(
            Prioridad.Alta,
            Prioridad.Media,
            Prioridad.Baja
        )

        prioridades.forEach { opcion ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = prioridad == opcion,
                    onClick = { prioridad = opcion }
                )
                Text(opcion.nombre)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (titulo.isBlank()) {
                    mensaje = "Ingresá un título para continuar."
                } else {
                    val nuevoRecordatorio = Recordatorio(
                        id = System.currentTimeMillis()
                            .rem(Int.MAX_VALUE)
                            .toInt()
                            .coerceAtLeast(1),
                        titulo = titulo.trim(),
                        categoria = categoria,
                        prioridad = prioridad,
                        estado = Estado.Pendiente,
                        descripcion = descripcion.trim().ifBlank { null }
                    )

                    viewModel.crearRecordatorio(nuevoRecordatorio)

                    titulo = ""
                    descripcion = ""
                    categoria = Categoria.Trabajo
                    prioridad = Prioridad.Media
                    mensaje = "Recordatorio creado correctamente."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar recordatorio")
        }

        if (mensaje.isNotEmpty()) {
            Text(mensaje)
        }
    }
}
