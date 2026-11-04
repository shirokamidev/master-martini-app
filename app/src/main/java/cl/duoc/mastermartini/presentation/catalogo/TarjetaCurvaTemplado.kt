package cl.duoc.mastermartini.presentation.catalogo

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.DeviceThermostat
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.AzulInformativo
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.RojoInformativo
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TarjetaCurvaTemplado(producto: ProductoEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaCampo),
        border = BorderStroke(1.5.dp, DoradoCaramelo)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = DoradoCaramelo,
                    modifier = Modifier.size(18.dp).alinearPrimeraLinea(20.sp, 18.dp)
                )
                Text(
                    text = if (producto.linea.contains("Chocolate", ignoreCase = true))
                        "Curva de Templado y Cristalización Térmica"
                    else
                        "Parámetros Técnicos de Aplicación Profesional",
                    fontSize = EscalaTexto.secundario,
                    fontWeight = FontWeight.Bold,
                    color = DoradoCaramelo,
                    letterSpacing = EscalaEspaciadoLetras.valor0_5
                )
            }

            if (producto.linea.contains("Chocolate", ignoreCase = true)) {
                Text(
                    text = "Para obtener brillo espejo y un quiebre crocante perfecto en la Cobertura Caravella, sigue estrictamente las tres etapas térmicas:",
                    fontSize = EscalaTexto.detalle,
                    color = TextoSecundario,
                    lineHeight = EspaciadoLineasTexto.linea17
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    maxItemsInEachRow = if (LocalDensity.current.fontScale >= 1.15f) 1 else 3,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val anchoEtapa = if (LocalDensity.current.fontScale >= 1.15f) 1f else 0.31f
                    ElementoEtapaTermica(
                        etapa = "1. Fusión",
                        temperatura = "45°C - 50°C",
                        descripcion = "Disolver cristales a baño María",
                        icono = Icons.Default.LocalFireDepartment,
                        iconoColor = RojoInformativo,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                    ElementoEtapaTermica(
                        etapa = "2. Enfriamiento",
                        temperatura = "27°C - 28°C",
                        descripcion = "Semillado o sobre mármol frío",
                        icono = Icons.Default.AcUnit,
                        iconoColor = AzulInformativo,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                    ElementoEtapaTermica(
                        etapa = "3. Aplicación",
                        temperatura = "30°C - 32°C",
                        descripcion = "Brillo y contracción para moldeo",
                        icono = Icons.Default.AutoAwesome,
                        iconoColor = DoradoCaramelo,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                }
            } else if (producto.linea.contains("Crema", ignoreCase = true)) {
                Text(
                    text = "Recomendaciones del Maestro Pastelero para el batido y estabilidad de Cremas Decor Up:",
                    fontSize = EscalaTexto.detalle,
                    color = TextoSecundario,
                    lineHeight = EspaciadoLineasTexto.linea17
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    maxItemsInEachRow = if (LocalDensity.current.fontScale >= 1.15f) 1 else 3,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val anchoEtapa = if (LocalDensity.current.fontScale >= 1.15f) 1f else 0.31f
                    ElementoEtapaTermica(
                        etapa = "1. Frío Previo",
                        temperatura = "4°C - 6°C",
                        descripcion = "Refrigerar mínimo 12 h antes de usar",
                        icono = Icons.Default.AcUnit,
                        iconoColor = AzulInformativo,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                    ElementoEtapaTermica(
                        etapa = "2. Batido",
                        temperatura = "Vel. Media",
                        descripcion = "Hasta consistencia firme y sedosa",
                        icono = Icons.Default.WaterDrop,
                        iconoColor = VerdePino,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                    ElementoEtapaTermica(
                        etapa = "3. Rendimiento",
                        temperatura = "+300% Vol.",
                        descripcion = "No se agrieta ni pierde volumen",
                        icono = Icons.Default.Star,
                        iconoColor = DoradoCaramelo,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                }
            } else {
                Text(
                    text = "Instrucciones de trabajo para masas hojaldradas y pastelería fina con Margarinas Máster:",
                    fontSize = EscalaTexto.detalle,
                    color = TextoSecundario,
                    lineHeight = EspaciadoLineasTexto.linea17
                )

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    maxItemsInEachRow = if (LocalDensity.current.fontScale >= 1.15f) 1 else 3,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val anchoEtapa = if (LocalDensity.current.fontScale >= 1.15f) 1f else 0.31f
                    ElementoEtapaTermica(
                        etapa = "1. Plasticidad",
                        temperatura = "16°C - 18°C",
                        descripcion = "Temperatura óptima de laminado",
                        icono = Icons.Default.DeviceThermostat,
                        iconoColor = VerdePino,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                    ElementoEtapaTermica(
                        etapa = "2. Reposo",
                        temperatura = "30 min frío",
                        descripcion = "Descanso entre cada vuelta simple",
                        icono = Icons.Default.AcUnit,
                        iconoColor = AzulInformativo,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                    ElementoEtapaTermica(
                        etapa = "3. Horneado",
                        temperatura = "190°C - 200°C",
                        descripcion = "Capas definidas y crocancia",
                        icono = Icons.Default.LocalFireDepartment,
                        iconoColor = RojoInformativo,
                        modifier = Modifier.fillMaxWidth(anchoEtapa)
                    )
                }
            }
        }
    }
}
