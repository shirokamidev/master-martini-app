package cl.duoc.mastermartini.ui.components

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
fun EnlacesSocialesMasterMartini() {
    val contexto = LocalContext.current
    fun abrir(direccion: String) {
        try {
            contexto.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(direccion)))
        } catch (excepcion: Exception) {
            Toast.makeText(contexto, "No se pudo abrir el enlace.", Toast.LENGTH_SHORT).show()
        }
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioContenido),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Contacto y redes sociales", fontWeight = FontWeight.Bold, color = VerdePino)
            RedSocialItem(
                icono = { Icon(Icons.Default.Email, null, tint = VerdePino) },
                titulo = "Correo electrónico",
                descripcion = "clientes@mastermartini.cl",
                onClick = { abrir("mailto:clientes@mastermartini.cl") }
            )
            RedSocialItem(
                icono = { Icon(Icons.Default.Phone, null, tint = VerdePino) },
                titulo = "Teléfono",
                descripcion = "+56 2 2661 1700",
                onClick = { abrir("tel:+56226611700") }
            )
            RedSocialItem(
                icono = { IconoInstagram() },
                titulo = "Instagram",
                descripcion = "@mastermartinichile",
                onClick = { abrir("https://www.instagram.com/mastermartinichile/") }
            )
            RedSocialItem(
                icono = {
                    Box(modifier = Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                        Text("f", fontSize = EscalaTexto.destacado, fontWeight = FontWeight.Black, color = VerdePino)
                    }
                },
                titulo = "Facebook",
                descripcion = "Master Martini Chile",
                onClick = { abrir("https://www.facebook.com/search/top?q=Master%20Martini%20Chile") }
            )
        }
    }
}

@Composable
private fun RedSocialItem(
    icono: @Composable () -> Unit,
    titulo: String,
    descripcion: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp)
            .clickable(onClick = onClick).padding(vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(modifier = Modifier.size(24.dp).alinearPrimeraLinea(24.sp, 24.dp), contentAlignment = Alignment.Center) {
            icono()
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(titulo, fontWeight = FontWeight.SemiBold, color = VerdePino, maxLines = 1)
            Text(descripcion, color = TextoSecundario, maxLines = 2, overflow = TextOverflow.Ellipsis)
        }
    }
}

@Composable
private fun IconoInstagram() {
    Canvas(modifier = Modifier.size(23.dp)) {
        val anchoTrazo = 2.dp.toPx()
        val margen = 2.dp.toPx()
        drawRoundRect(
            color = VerdePino,
            topLeft = androidx.compose.ui.geometry.Offset(margen, margen),
            size = androidx.compose.ui.geometry.Size(size.width - 2 * margen, size.height - 2 * margen),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(5.dp.toPx()),
            style = Stroke(width = anchoTrazo)
        )
        drawCircle(VerdePino, radius = size.minDimension * 0.21f,
            style = Stroke(width = anchoTrazo))
        drawCircle(VerdePino, radius = 1.8.dp.toPx(),
            center = androidx.compose.ui.geometry.Offset(size.width * 0.73f, size.height * 0.28f))
    }
}
