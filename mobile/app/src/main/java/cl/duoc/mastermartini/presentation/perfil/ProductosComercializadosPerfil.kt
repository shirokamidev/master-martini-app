package cl.duoc.mastermartini.presentation.perfil

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.BaseDatosAplicacion
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
internal fun ProductosComercializadosPerfil(empresaId: Int) {
    val contexto = LocalContext.current.applicationContext
    val datos = remember(contexto) { BaseDatosAplicacion.obtener(contexto) }
    val asociaciones by remember(datos) { datos.productoEmpresaDao().obtenerTodos() }
        .collectAsState(initial = emptyList())
    val productos by remember(datos) { datos.productoDao().obtenerTodos() }
        .collectAsState(initial = emptyList())
    val ids = asociaciones.filter { it.empresaId == empresaId }.map { it.productoId }
    val comercializados = productos.filter { it.id in ids }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(Icons.Default.Inventory2, contentDescription = null, tint = VerdePino)
                Text("Productos que comercializamos", color = VerdePino, fontWeight = FontWeight.Bold,
                    style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
            }
            Text("${comercializados.size} productos asociados al catálogo Master Martini.", color = TextoSecundario)
            if (comercializados.isEmpty()) {
                Text("La empresa todavía no tiene productos asociados. El administrador puede agregarlos desde Productos por empresa.", color = TextoSecundario)
            }
            comercializados.forEach { producto ->
                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(producto.nombre, color = TextoPrincipal, fontWeight = FontWeight.SemiBold)
                    Text(producto.linea, color = TextoSecundario)
                }
            }
            if (comercializados.isNotEmpty()) {
                Text("Catálogo informativo. Consulta la disponibilidad directamente con la empresa.", color = TextoSecundario,
                    style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
            }
        }
    }
}
