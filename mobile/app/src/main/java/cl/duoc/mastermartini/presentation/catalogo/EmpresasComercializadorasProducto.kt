package cl.duoc.mastermartini.presentation.catalogo

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
internal fun EmpresasComercializadorasProducto(productoId: Int) {
    val contexto = LocalContext.current.applicationContext
    val baseDatos = remember(contexto) { BaseDatosAplicacion.obtener(contexto) }
    val productosEmpresa by remember(baseDatos) { baseDatos.productoEmpresaDao().obtenerTodos() }
        .collectAsState(initial = emptyList())
    val usuarios by remember(baseDatos) { baseDatos.usuarioDao().obtenerTodos() }
        .collectAsState(initial = emptyList())
    val relaciones = productosEmpresa.filter { it.productoId == productoId }
    if (relaciones.isNotEmpty()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, BordeLino)
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Empresas que comercializan este producto", fontWeight = FontWeight.Bold, color = VerdePino)
                relaciones.forEach { relacion ->
                    val empresa = usuarios.firstOrNull { it.id == relacion.empresaId && it.tipoCuenta == "EMPRESA" }
                    if (empresa != null) {
                        Text(empresa.razonSocial ?: empresa.nombre, fontWeight = FontWeight.Bold, color = TextoPrincipal)
                        if (empresa.comuna.isNotBlank()) {
                            Text(empresa.comuna, color = TextoSecundario)
                        }
                        if (relacion.precioReferencial > 0) {
                            Text("Precio referencial: \$${relacion.precioReferencial}", color = TextoSecundario)
                        }
                    }
                }
                Text("Información declarada en este prototipo. No representa disponibilidad de stock ni una compra.", color = TextoSecundario)
            }
        }
    }
}
