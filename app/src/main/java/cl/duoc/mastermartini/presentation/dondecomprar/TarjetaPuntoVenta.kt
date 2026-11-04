package cl.duoc.mastermartini.presentation.dondecomprar

import cl.duoc.mastermartini.ui.theme.DoradoBoton
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mastermartini.domain.model.DistanciaRuta
import cl.duoc.mastermartini.ui.components.BotonFavorito
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.DoradoOcre
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro


@Composable
fun TarjetaPuntoVenta(
    tienda: AlmacenProductos,
    distanciaRuta: DistanciaRuta?,
    onComoLlegarClick: () -> Unit,
    onLlamarClick: () -> Unit,
    esFavorito: Boolean = false,
    onFavorito: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val esCasaMatriz = tienda.cadena.contains("Distribuidor Central", ignoreCase = true)
    var lineasNombre by remember(tienda.nombre) { mutableIntStateOf(1) }
    val lineasDireccion = if (lineasNombre > 1) 1 else 2

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
        border = BorderStroke(1.dp, BordeLino),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        cl.duoc.mastermartini.ui.design.organisms.TarjetaConPie(
            contenido = {
                Column(modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 16.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .widthIn(max = 224.dp)
                                    .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                                    .background(if (esCasaMatriz) DoradoOcre.copy(alpha = 0.15f) else VerdePinoOscuro)
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Icon(
                                    imageVector = when {
                                        esCasaMatriz -> Icons.Default.Verified
                                        !tienda.esDistribuidorMayorista -> Icons.Default.ShoppingCart
                                        else -> Icons.Default.Store
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(13.dp),
                                    tint = if (esCasaMatriz) DoradoOcre else Color.White
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = when {
                                        esCasaMatriz -> "CASA MATRIZ OFICIAL"
                                        !tienda.esDistribuidorMayorista -> "SUPERMERCADO RETAIL"
                                        else -> "DISTRIBUIDOR MAYORISTA"
                                    },
                                    fontSize = EscalaTexto.minimo,
                                    fontWeight = FontWeight.Bold,
                                    color = if (esCasaMatriz) DoradoOcre else Color.White,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            BotonFavorito(esFavorito = esFavorito, onClick = onFavorito)
                        }

                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Default.NearMe,
                                contentDescription = null,
                                modifier = Modifier.size(14.dp),
                                tint = VerdePino
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (distanciaRuta != null) {
                                    "%.1f km por carretera · %d min aprox.".format(
                                        java.util.Locale.forLanguageTag("es-CL"),
                                        distanciaRuta.kilometros,
                                        distanciaRuta.minutos
                                    )
                                } else {
                                    "Consulta el recorrido en Google Maps"
                                },
                                fontSize = EscalaTexto.detalle,
                                fontWeight = FontWeight.Bold,
                                color = VerdePino,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Column {
                        Text(
                            text = tienda.nombre,
                            fontSize = EscalaTexto.cuerpo,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal,
                            lineHeight = EspaciadoLineasTexto.linea21,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            onTextLayout = { resultado -> lineasNombre = resultado.lineCount }
                        )
                        Text(
                            text = tienda.cadena,
                            fontSize = EscalaTexto.detalle,
                            color = DoradoCaramelo,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = EspaciadoLineasTexto.linea20,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp).alinearPrimeraLinea(20.sp, 16.dp),
                            tint = TextoSecundario
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (lineasNombre > 1) {
                                "${tienda.direccion}, ${tienda.comuna}, Santiago"
                            } else {
                                "${tienda.direccion}\n${tienda.comuna}, Santiago"
                            },
                            fontSize = EscalaTexto.secundario,
                            lineHeight = EspaciadoLineasTexto.linea21,
                            fontWeight = FontWeight.Medium,
                            color = TextoPrincipal,
                            minLines = lineasDireccion,
                            maxLines = lineasDireccion,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.Schedule,
                            contentDescription = null,
                            modifier = Modifier.size(15.dp).alinearPrimeraLinea(19.sp, 15.dp),
                            tint = DoradoCaramelo
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = tienda.horario,
                            fontSize = EscalaTexto.detalle,
                            color = TextoSecundario,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = null,
                            modifier = Modifier.size(15.dp).alinearPrimeraLinea(19.sp, 15.dp),
                            tint = VerdePino
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = tienda.telefono,
                            fontSize = EscalaTexto.detalle,
                            color = TextoSecundario,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                }
            },
            pie = {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, bottom = 16.dp, top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = onComoLlegarClick,
                        modifier = Modifier.weight(1f).heightIn(min = Dimensiones.altoBotonMinimo),
                        shape = RoundedCornerShape(Dimensiones.radioBoton),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdePino,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 9.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Directions,
                            contentDescription = "Cómo Llegar",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Cómo Llegar",
                            fontSize = EscalaTexto.detalle,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Button(
                        onClick = onLlamarClick,
                        shape = RoundedCornerShape(Dimensiones.radioBoton),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DoradoBoton,
                            contentColor = Color.White
                        ),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 9.dp), modifier = Modifier.heightIn(min = Dimensiones.altoBotonMinimo)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = "Llamar",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Llamar",
                            fontSize = EscalaTexto.detalle,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
            }
                }
        )
    }
}
