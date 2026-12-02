package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.components.OpcionSeleccion


@Composable
internal fun BusquedaGestion(
    texto: String,
    onTextoChange: (String) -> Unit,
    descripcion: String,
    mostrarRoles: Boolean = false,
    rol: String = "TODOS",
    onRolChange: (String) -> Unit = {}
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        cl.duoc.mastermartini.ui.components.CampoBusquedaVoz(texto, onTextoChange, "Buscar $descripcion")
        if (mostrarRoles) {
            val roles = listOf(
                "TODOS" to "Todos",
                "PERSONA" to "Personas",
                "EMPRESA" to "Empresas",
                "CHEF_INTERNO" to "Chefs",
                "MARKETING" to "Marketing",
                "ADMIN" to "Administradores"
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(roles) { opcion ->
                    OpcionSeleccion(
                        selected = rol == opcion.first,
                        onClick = { onRolChange(opcion.first) },
                        label = { Text(opcion.second) }
                    )
                }
            }
        }
    }
}
