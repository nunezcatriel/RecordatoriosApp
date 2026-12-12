
package com.example.recordatoriosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider

import com.example.recordatoriosapp.data.Categoria
import com.example.recordatoriosapp.data.Estado
import com.example.recordatoriosapp.data.Prioridad
import com.example.recordatoriosapp.data.Recordatorio
import com.example.recordatoriosapp.data.DatabaseProvider
import com.example.recordatoriosapp.data.local.RecordatorioRepository
import com.example.recordatoriosapp.navigation.AppNavigation
import com.example.recordatoriosapp.ui.theme.RecordatoriosAppTheme
import com.example.recordatoriosapp.ui.viewmodel.RecordatorioViewModel
import com.example.recordatoriosapp.ui.viewmodel.RecordatorioViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = DatabaseProvider.getDatabase(applicationContext)
        val repository = RecordatorioRepository(database.recordatorioDao())

        val factory = RecordatorioViewModelFactory(repository)

        val viewModel = ViewModelProvider(this, factory)
            .get(RecordatorioViewModel::class.java)

        setContent {
            RecordatoriosAppTheme {
                AppNavigation(viewModel)
            }
        }
    }
}

fun validarRecordatorio(recordatorio: Recordatorio): Boolean {
    return recordatorio.id > 0 &&
            recordatorio.titulo.isNotBlank() &&
            (recordatorio.descripcion == null ||
                    recordatorio.descripcion.length <= 200)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRecordatorios(
    viewModel: RecordatorioViewModel,
    onCrearClick: () -> Unit
) {

    // Obtener recordatorios desde Room
    val recordatorios by viewModel.recordatorios.collectAsState()

    // Validar los registros
    val recordatoriosValidos = recordatorios.filter {
        validarRecordatorio(it)
    }

    // Evitar categorías repetidas
    val categoriasUnicas = recordatoriosValidos
        .map { it.categoria }
        .toSet()

    // Filtrar recordatorios pendientes
    val recordatoriosPendientes = recordatoriosValidos.filter {
        it.estado == Estado.Pendiente
    }

    // Filtrar recordatorios de prioridad alta
    val recordatoriosAltaPrioridad = recordatoriosValidos.filter {
        it.prioridad == Prioridad.Alta
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mis Recordatorios")
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Text(
                text = "Organizá tus tareas",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("Total de recordatorios: ${recordatoriosValidos.size}")
            Text("Pendientes: ${recordatoriosPendientes.size}")
            Text("Prioridad alta: ${recordatoriosAltaPrioridad.size}")
            Text("Categorías diferentes: ${categoriasUnicas.size}")

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onCrearClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Nuevo recordatorio")
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (recordatoriosValidos.isEmpty()) {

                Text("Todavía no hay recordatorios.")

            } else {

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    items(
                        items = recordatoriosValidos,
                        key = { it.id }
                    ) { recordatorio ->

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {

                                Text(
                                    text = recordatorio.titulo,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Categoría: ${recordatorio.categoria.nombre}"
                                )

                                Text(
                                    text = "Prioridad: ${recordatorio.prioridad.nombre}"
                                )

                                Text(
                                    text = "Estado: ${recordatorio.estado.nombre}"
                                )

                                if (!recordatorio.descripcion.isNullOrBlank()) {

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Text(
                                        text = recordatorio.descripcion
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
