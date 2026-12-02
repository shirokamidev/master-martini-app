package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
internal fun ResumenGestion(
    datos: DatosGestion,
    onCambiarSeccion: (String) -> Unit
) {
    val rol = datos.cuenta.tipoCuenta
    val indicadores = if (rol == "ADMIN") {
        listOf(
            Triple("Usuarios", datos.usuarios.size, Icons.Default.People),
            Triple("Empresas", datos.usuarios.count { it.tipoCuenta == "EMPRESA" }, Icons.Default.Business),
            Triple("Productos", datos.productos.size, Icons.Default.Inventory2),
            Triple("Recetas", datos.recetas.size, Icons.AutoMirrored.Filled.MenuBook),
            Triple("Cursos", datos.contenidosTecnicos.count { it.tipo == "CURSO" }, Icons.Default.School),
            Triple("Videos", datos.contenidosTecnicos.count { it.tipo == "VIDEO" }, Icons.Default.PlayCircle),
            Triple("Puntos de venta", datos.puntosVenta.size, Icons.Default.Storefront)
        )
    } else if (rol == "MARKETING") {
        listOf(
            Triple("Recetas", datos.recetas.size, Icons.AutoMirrored.Filled.MenuBook),
            Triple("Cursos", datos.contenidosTecnicos.count { it.tipo == "CURSO" }, Icons.Default.School),
            Triple("Videos", datos.contenidosTecnicos.count { it.tipo == "VIDEO" }, Icons.Default.PlayCircle)
        )
    } else {
        listOf(
            Triple("Recetas", datos.recetas.size, Icons.AutoMirrored.Filled.MenuBook),
            Triple("Cursos", datos.contenidosTecnicos.count { it.tipo == "CURSO" }, Icons.Default.School),
            Triple("Videos", datos.contenidosTecnicos.count { it.tipo == "VIDEO" }, Icons.Default.PlayCircle)
        )
    }
    val descripcion = when (rol) {
        "ADMIN" -> "Gestiona cuentas, catálogo, contenidos y puntos de venta."
        "MARKETING" -> "Coordina la difusión de recetas, videos, cursos y novedades."
        "CHEF_INTERNO" -> "Crea y organiza recetas, videos y cursos técnicos."
        else -> "Explora contenidos de Master Martini."
    }
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Bienvenido, ${datos.cuenta.nombre}", color = VerdePino, fontWeight = FontWeight.Bold,
            style = androidx.compose.material3.MaterialTheme.typography.headlineSmall)
        Text(descripcion, color = TextoSecundario)
        Text("Resumen general", color = TextoPrincipal, fontWeight = FontWeight.Bold,
            style = androidx.compose.material3.MaterialTheme.typography.titleLarge)
        Text("Selecciona una tarjeta para abrir su sección de gestión.", color = TextoSecundario,
            style = androidx.compose.material3.MaterialTheme.typography.bodySmall)
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            indicadores.chunked(2).forEach { pareja ->
                Row(
                    modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    pareja.forEach { indicador ->
                        IndicadorGestion(
                            titulo = indicador.first,
                            cantidad = indicador.second,
                            icono = indicador.third,
                            modifier = Modifier.weight(1f).fillMaxHeight(),
                            onClick = { onCambiarSeccion(indicador.first) }
                        )
                    }
                    if (pareja.size == 1) androidx.compose.foundation.layout.Spacer(Modifier.weight(1f))
                }
            }
        }
        PanelGestion {
            val publicaciones = listOf(
                "Recetas" to datos.recetas.size,
                "Cursos" to datos.contenidosTecnicos.count { it.tipo == "CURSO" },
                "Videos" to datos.contenidosTecnicos.count { it.tipo == "VIDEO" }
            )
            GraficoPublicaciones(publicaciones)
        }
    }
}

@Composable
private fun IndicadorGestion(
    titulo: String,
    cantidad: Int,
    icono: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.heightIn(min = 104.dp),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        border = BorderStroke(1.dp, BordeLino)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().heightIn(min = 104.dp).padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterVertically)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Icon(icono, contentDescription = null, tint = VerdePino)
                Text(cantidad.toString(), color = VerdePino, fontWeight = FontWeight.Bold,
                    style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)
            }
            Text(titulo, color = TextoPrincipal, textAlign = TextAlign.Center,
                style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
        }
    }
}

private val coloresGraficos = listOf(VerdePino, DoradoCaramelo, Color(0xFF559989))

@Composable
private fun GraficoPublicaciones(publicaciones: List<Pair<String, Int>>) {
    val total = publicaciones.sumOf { it.second }
    val valorMaximo = publicaciones.maxOfOrNull { it.second } ?: 0
    val escala = ((valorMaximo + 3) / 4 * 4).coerceAtLeast(4)
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "Contenidos publicados",
            color = VerdePino,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleMedium
        )
        Text(
            "Cantidad de publicaciones según el tipo de contenido",
            color = TextoSecundario,
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            "$total publicaciones en total",
            color = VerdePino,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleSmall
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            Box(
                modifier = Modifier.width(25.dp).height(230.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Cantidad de publicaciones",
                    modifier = Modifier.requiredWidth(175.dp).graphicsLayer { rotationZ = -90f },
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    color = TextoSecundario,
                    style = MaterialTheme.typography.labelSmall
                )
            }
            Column(
                modifier = Modifier.width(28.dp).height(230.dp).padding(top = 45.dp, bottom = 20.dp),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                for (marca in 4 downTo 0) {
                    Text(
                        (escala * marca / 4).toString(),
                        color = TextoSecundario,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            Box(modifier = Modifier.weight(1f).height(230.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val base = size.height - 20.dp.toPx()
                    val alto = base - 45.dp.toPx()
                    for (marca in 0..4) {
                        val y = base - alto * marca / 4f
                        drawLine(
                            color = BordeLino,
                            start = androidx.compose.ui.geometry.Offset(0f, y),
                            end = androidx.compose.ui.geometry.Offset(size.width, y),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxSize().padding(bottom = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    publicaciones.forEachIndexed { indice, elemento ->
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.Bottom,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                elemento.second.toString(),
                                color = VerdePino,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.labelMedium
                            )
                            Spacer(Modifier.height(4.dp))
                            Box(
                                modifier = Modifier.fillMaxWidth(0.65f)
                                    .height((elemento.second.toFloat() / escala * 165f).dp)
                                    .background(coloresGraficos[indice % coloresGraficos.size])
                            )
                        }
                    }
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Spacer(Modifier.width(61.dp))
            publicaciones.forEach { elemento ->
                Text(
                    elemento.first,
                    modifier = Modifier.weight(1f),
                    color = TextoPrincipal,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
        Text(
            "Tipo de contenido",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = TextoSecundario,
            style = MaterialTheme.typography.labelMedium
        )
    }
}
