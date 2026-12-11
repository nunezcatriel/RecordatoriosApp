
package com.example.recordatoriosapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.runtime.Composable
import com.example.recordatoriosapp.ui.theme.RecordatoriosAppTheme
import com.example.recordatoriosapp.data.Categoria
import com.example.recordatoriosapp.data.Prioridad
import com.example.recordatoriosapp.data.Estado
import com.example.recordatoriosapp.data.Recordatorio

// 5. VALIDACIONES DE RECORDATORIOS

fun validarRecordatorio(recordatorio: Recordatorio): Boolean {
    return recordatorio.id > 0 &&
            recordatorio.titulo.isNotBlank() &&
            (recordatorio.descripcion == null ||
                    recordatorio.descripcion.length <= 200)
}


// 6. LISTA DE DATOS SIMULADOS
val recordatorios = listOf(
    Recordatorio(
        1, "Entregar actividad mobile",
        Categoria.Estudio, Prioridad.Alta, Estado.Pendiente
    ),
    Recordatorio(
        2, "Revisar documentación",
        Categoria.Trabajo, Prioridad.Media, Estado.Pendiente
    ),
    Recordatorio(
        3, "Ir al gimnasio",
        Categoria.Personal, Prioridad.Baja, Estado.Completado
    ),
    Recordatorio(
        4, "Estudiar Kotlin",
        Categoria.Estudio, Prioridad.Alta, Estado.Pendiente
    )
)

// 6.1 VALIDAR LOS RECORDATORIOS
val recordatoriosValidos = recordatorios.filter {
    validarRecordatorio(it)
}

// 7. SET: EVITAR CATEGORIAS REPETIDAS
val categoriasUnicas = recordatorios
    .map { it.categoria }
    .toSet()

// 8. MAP: ASOCIAR CATEGORIAS CON COLORES
val coloresCategorias = mapOf(
    Categoria.Trabajo to Color(0xFF1976D2),
    Categoria.Estudio to Color(0xFF7B1FA2),
    Categoria.Personal to Color(0xFF388E3C)
)

// 9. FILTROS
val recordatoriosPendientes =
    recordatorios.filter { it.estado == Estado.Pendiente }

val recordatoriosAltaPrioridad =
    recordatorios.filter { it.prioridad == Prioridad.Alta }

// 10. ACTIVIDAD PRINCIPAL
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RecordatoriosAppTheme {
                PantallaRecordatorios()
            }
        }
    }
}

// 11. INTERFAZ CON JETPACK COMPOSE

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRecordatorios() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Mis Recordatorios")
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Organizá tus tareas",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "${recordatoriosPendientes.size} recordatorios pendientes"
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(recordatoriosValidos) { recordatorio ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = recordatorio.titulo,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Categoría: ${recordatorio.categoria.nombre}",
                                color = coloresCategorias[
                                    recordatorio.categoria
                                ] ?: Color.Gray
                            )

                            Text(
                                text = "Prioridad: ${recordatorio.prioridad.nombre}"
                            )

                            Text(
                                text = "Estado: ${recordatorio.estado.nombre}"
                            )
                        }
                    }
                }
            }
        }
    }
}
