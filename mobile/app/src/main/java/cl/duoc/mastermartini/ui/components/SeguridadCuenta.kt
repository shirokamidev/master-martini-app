package cl.duoc.mastermartini.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.ErrorRojo


@Composable
fun SeguridadCuenta(onCambiarContrasena: () -> Unit, onEliminarCuenta: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            cl.duoc.mastermartini.ui.design.atoms.TituloSeccion("Seguridad y privacidad")
            Text("Puedes cambiar tu contraseña o eliminar tu cuenta y sus datos guardados en este dispositivo.")
            cl.duoc.mastermartini.ui.design.atoms.BotonAccion(
                texto = "Cambiar contraseña",
                onClick = onCambiarContrasena
            )
            Text("Para cambiar tu correo o identificador, comunícate mediante el formulario de contacto.")
            Button(
                onClick = onEliminarCuenta,
                modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                shape = RoundedCornerShape(Dimensiones.radioBoton),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = ErrorRojo, contentColor = Color.White
                )
            ) {
                Text("Eliminar mi cuenta", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}
