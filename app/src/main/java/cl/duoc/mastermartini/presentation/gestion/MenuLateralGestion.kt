package cl.duoc.mastermartini.presentation.gestion

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor


@Composable
fun MenuLateralGestion(
    opciones: List<String>,
    seleccionada: String,
    nombreUsuario: String,
    abierto: Boolean,
    onCerrarMenu: () -> Unit,
    onSeleccionar: (String) -> Unit,
    onExplorar: () -> Unit,
    onNotificationsClick: () -> Unit,
    onCerrarSesion: () -> Unit,
    contenido: @Composable () -> Unit
) {
    BackHandler(enabled = abierto, onBack = onCerrarMenu)
    androidx.compose.foundation.layout.Box(modifier = Modifier.fillMaxSize()) {
        contenido()
        AnimatedVisibility(visible = abierto, enter = fadeIn(), exit = fadeOut()) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().background(CremaMarfil),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                item {
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Master Martini Chile", color = VerdePino, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(nombreUsuario, color = TextoSecundario, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                        IconButton(onClick = onCerrarMenu) {
                            Icon(Icons.Default.Close, contentDescription = "Cerrar menú", tint = VerdePino)
                        }
                    }
                    HorizontalDivider(modifier = Modifier.padding(top = 5.dp, bottom = 2.dp), color = BordeLino)
                }
                items(opciones.filter { it != "Mi cuenta" }, key = { it }) { opcion ->
                    val grupo = when (opcion) {
                        "Resumen" -> "PANEL GENERAL"
                        "Recetas" -> "CONTENIDOS"
                        "Productos" -> "CATÁLOGO"
                        "Usuarios" -> "CUENTAS Y EMPRESAS"
                        "Novedades" -> "COMUNICACIÓN"
                        else -> ""
                    }
                    if (grupo.isNotBlank()) {
                        Text(grupo, modifier = Modifier.padding(top = 13.dp, bottom = 6.dp),
                            color = TextoSecundario, style = androidx.compose.material3.MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                    OpcionDelMenuGestion(opcion, opcion == seleccionada) { onSeleccionar(opcion) }
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
                        HorizontalDivider(
                            modifier = Modifier.padding(top = 8.dp, bottom = 8.dp),
                            color = BordeLino
                        )
                        if ("Mi cuenta" in opciones) {
                            OpcionDelMenuGestion("Mi cuenta", seleccionada == "Mi cuenta") { onSeleccionar("Mi cuenta") }
                        }
                        OpcionDelMenuGestion("Explorar", false, onExplorar)
                        OpcionDelMenuGestion("Notificaciones", false) { onCerrarMenu(); onNotificationsClick() }
                        OpcionDelMenuGestion("Cerrar sesión", false) { onCerrarMenu(); onCerrarSesion() }
                    }
                }
            }
        }
    }
}

@Composable
private fun OpcionDelMenuGestion(titulo: String, seleccionada: Boolean, onClick: () -> Unit) {
    val colorTexto = when {
        seleccionada -> VerdePino
        else -> TextoPrincipal
    }
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 46.dp)
            .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
            .background(if (seleccionada) VerdePinoContenedor else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 0.dp, vertical = 10.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(iconoGestion(titulo), contentDescription = null, tint = colorTexto,
            modifier = Modifier.size(23.dp).alinearPrimeraLinea(20.sp, 23.dp))
        Text(titulo, color = colorTexto, fontSize = 14.sp, fontWeight = if (seleccionada) FontWeight.Bold else FontWeight.Normal,
            maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f).padding(start = 8.dp))
    }
}

private fun iconoGestion(titulo: String): ImageVector {
    return when (titulo) {
        "Resumen", "Panel" -> Icons.Default.Dashboard
        "Recetas" -> Icons.AutoMirrored.Filled.MenuBook
        "Cursos" -> Icons.Default.School
        "Videos" -> Icons.Default.PlayCircle
        "Novedades" -> Icons.Default.Campaign
        "Categorías de recetas", "Categorías de productos", "Categorías de cursos", "Categorías de videos" -> Icons.Default.Category
        "Productos", "Productos por empresa" -> Icons.Default.Inventory2
        "Usuarios" -> Icons.Default.Person
        "Empresas" -> Icons.Default.Business
        "Puntos de venta" -> Icons.Default.Storefront
        "Mi cuenta" -> Icons.Default.AccountCircle
        "Explorar" -> Icons.Default.Explore
        "Notificaciones" -> Icons.Default.Notifications
        "Cerrar sesión" -> Icons.AutoMirrored.Filled.ExitToApp
        else -> Icons.AutoMirrored.Filled.ListAlt
    }
}
