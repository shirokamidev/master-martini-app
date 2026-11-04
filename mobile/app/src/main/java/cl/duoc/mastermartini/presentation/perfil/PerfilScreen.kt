package cl.duoc.mastermartini.presentation.perfil

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import cl.duoc.mastermartini.ui.components.ProfilePhotoEditState
import cl.duoc.mastermartini.ui.components.dismissProfilePhotoEditOnOutsideTouch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.ui.components.PreferenciasAccesibilidad
import cl.duoc.mastermartini.ui.components.alinearPrimeraLinea
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.OutlinedButton
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaCampo
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.EscalaEspaciadoLetras
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoContenedor
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro
import cl.duoc.mastermartini.ui.theme.VerdeWhatsapp


@Composable
fun PerfilScreen(
    onCerrarSesion: () -> Unit,
    onNavigateToRegistro: () -> Unit = {},
    onNavigateToFavoritosProductos: () -> Unit = {},
    onNavigateToFavoritosRecetas: () -> Unit = {},
    onNavigateToFavoritosCursos: () -> Unit = {},
    onNavigateToFavoritosVideos: () -> Unit = {},
    onNavigateToFavoritosPuntos: () -> Unit = {},
    onNavigateToGestion: () -> Unit = {},
    onNavigateToContacto: () -> Unit = {},
    onCambiarContrasena: () -> Unit = {},
    onEliminarCuenta: () -> Unit = {}
) {
    val context = LocalContext.current

    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))

    val usuarioEntity by contenidoViewModel.usuarioActual.collectAsState(initial = null)
    val usuarioId = usuarioEntity?.id ?: 0
    val photoEditState = remember(usuarioId) { ProfilePhotoEditState() }
    val esInvitado = usuarioEntity == null || usuarioEntity?.tipoCuenta.equals("INVITADO", ignoreCase = true)

    val fontScale by contenidoViewModel.escalaFuente(usuarioId).collectAsState(initial = 1.0f)
    val altoContraste by contenidoViewModel.altoContraste(usuarioId).collectAsState(initial = false)
    val vibracionActiva by contenidoViewModel.vibracion(usuarioId).collectAsState(initial = true)

    val avisosNovedades by contenidoViewModel.notificationNews(usuarioId).collectAsState(initial = true)
    val avisosIntereses by contenidoViewModel.notificationInterests(usuarioId).collectAsState(initial = true)


    val cardBorder = if (altoContraste) BorderStroke(2.dp, VerdePinoOscuro) else BorderStroke(1.dp, BordeLino)

    fun abrirEnlaceExterno(url: String, mensajeError: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        try {
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, mensajeError, Toast.LENGTH_SHORT).show()
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .dismissProfilePhotoEditOnOutsideTouch(photoEditState)
            .background(CremaMarfil),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        if (cl.duoc.mastermartini.domain.model.PermisosCuenta.tienePanel(usuarioEntity?.tipoCuenta)) {
            item {
                Button(
                    onClick = onNavigateToGestion,
                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                    colors = ButtonDefaults.buttonColors(containerColor = VerdePino),
                    shape = RoundedCornerShape(Dimensiones.radioBoton)
                ) { Text("GESTIONAR CONTENIDOS Y DATOS", color = Color.White) }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioAmpliado),
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                border = cardBorder,
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    if (esInvitado) {
                        Box(
                            modifier = Modifier.size(104.dp).clip(CircleShape).background(VerdePino),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = "Perfil de invitado",
                                modifier = Modifier.size(64.dp),
                                tint = Color.White
                            )
                        }
                    } else {
                        cl.duoc.mastermartini.ui.components.EditorFotoPerfil(usuarioId, contenidoViewModel, photoEditState)
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    if (esInvitado) {

                        Text(
                            text = "Perfil de invitado",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            fontSize = EscalaTexto.subtituloGrande,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Gotham,
                            color = TextoPrincipal
                        )
                        Text(
                            text = "Explora Master Martini sin una cuenta",
                            fontSize = EscalaTexto.secundario,
                            color = TextoSecundario
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                                .background(VerdePinoContenedor)
                                .padding(horizontal = 14.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = "MODO INVITADO",
                                fontSize = EscalaTexto.pequeno,
                                fontWeight = FontWeight.Bold,
                                color = VerdePinoOscuro,
                                letterSpacing = EscalaEspaciadoLetras.valor0_8
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                            colors = CardDefaults.cardColors(containerColor = CremaCampo),
                            border = BorderStroke(1.dp, DoradoCaramelo)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "Estás navegando como invitado. Inicia sesión o regístrate para guardar favoritos y personalizar tu experiencia.",
                                    fontSize = EscalaTexto.secundario,
                                    color = TextoPrincipal,
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    fontWeight = FontWeight.Medium
                                )
                                Button(
                                    onClick = { contenidoViewModel.cerrarSesion(onCerrarSesion) },
                                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                                    shape = RoundedCornerShape(Dimensiones.radioBoton),
                                    colors = ButtonDefaults.buttonColors(containerColor = VerdePino)
                                ) { Text("Iniciar sesión", maxLines = 1) }
                                cl.duoc.mastermartini.ui.design.atoms.OutlinedButton(
                                    onClick = onNavigateToRegistro,
                                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                                    shape = RoundedCornerShape(Dimensiones.radioBoton)
                                ) { Text("Registrarse", maxLines = 1) }
                            }
                        }
                    } else {

                        val nombreMostrar = if (usuarioEntity?.tipoCuenta.equals("EMPRESA", ignoreCase = true)) {
                            usuarioEntity?.razonSocial ?: usuarioEntity?.nombre ?: "Empresa"
                        } else {
                            usuarioEntity?.nombre ?: "Chef"
                        }

                        Text(
                            text = nombreMostrar,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            fontSize = EscalaTexto.subtituloGrande,
                            fontWeight = FontWeight.Bold,
                            fontFamily = Gotham,
                            color = TextoPrincipal
                        )

                        Text(
                            text = usuarioEntity?.email ?: usuarioEntity?.correo ?: "",
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            fontSize = EscalaTexto.secundario,
                            color = TextoSecundario
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        val textoBadge = if (usuarioEntity?.tipoCuenta.equals("EMPRESA", ignoreCase = true)) {
                            "EMPRESA / NEGOCIO"
                        } else {
                            "PERSONA NATURAL"
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                                .background(VerdePinoContenedor)
                                .padding(horizontal = 14.dp, vertical = 5.dp)
                        ) {
                            Text(
                                text = textoBadge,
                                fontSize = EscalaTexto.pequeno,
                                fontWeight = FontWeight.Bold,
                                color = VerdePinoOscuro,
                                letterSpacing = EscalaEspaciadoLetras.valor0_8
                            )
                        }

                    }
                }
            }
        }

        if (!esInvitado && usuarioEntity != null) {
            item {
                val cuenta = usuarioEntity
                if (cuenta != null) {
                    cl.duoc.mastermartini.ui.components.EditorDatosPerfil(cuenta, contenidoViewModel)
                }
            }
        }

        if (usuarioEntity?.tipoCuenta == "EMPRESA" && usuarioId > 0) {
            item { ProductosComercializadosPerfil(usuarioId) }
        }

        if (!esInvitado && usuarioEntity != null) {
            item {
                val usuario = usuarioEntity
                if (usuario != null) InteresesPerfil(usuario, contenidoViewModel)
            }
        }

        if (!esInvitado && usuarioId > 0) {
            item {
                cl.duoc.mastermartini.ui.components.PanelPreferenciasNotificaciones(

                    novedades = avisosNovedades,
                    intereses = avisosIntereses,

                    onNovedades = { contenidoViewModel.changeNotificationNews(usuarioId, it) },
                    onIntereses = { contenidoViewModel.changeNotificationInterests(usuarioId, it) }
                )
            }
        }

        item {
            PreferenciasAccesibilidad(
                escalaFuente = fontScale,
                altoContraste = altoContraste,
                vibracionActiva = vibracionActiva,
                onCambiarEscala = { contenidoViewModel.actualizarEscalaFuente(usuarioId, it) },
                onCambiarContraste = { contenidoViewModel.actualizarAltoContraste(usuarioId, it) },
                onCambiarVibracion = { contenidoViewModel.actualizarVibracion(usuarioId, it) },
                onRestablecer = { contenidoViewModel.restablecerAccesibilidad(usuarioId) }
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                border = cardBorder
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = null,
                            tint = DoradoCaramelo,
                            modifier = Modifier.size(20.dp).alinearPrimeraLinea(22.sp, 20.dp)
                        )
                        Text(
                            text = "Mi Selección Guardada",
                            fontSize = EscalaTexto.cuerpoReducido,
                            lineHeight = EspaciadoLineasTexto.linea22,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal
                        )
                    }
                    Text(
                        text = "Accede directamente a tus productos, recetas, cursos, videos y puntos de venta guardados en el obrador.",
                        fontSize = EscalaTexto.detalle,
                        color = TextoSecundario
                    )
                    cl.duoc.mastermartini.ui.components.AccesoFavoritosPerfil(
                        "Mis Productos Guardados", "Chocolates Caravella, cremas UHT y margarinas",
                        Icons.Default.Inventory2, onNavigateToFavoritosProductos, DoradoCaramelo
                    )
                    cl.duoc.mastermartini.ui.components.AccesoFavoritosPerfil(
                        "Mis Recetas Guardadas", "Técnicas de pastelería y masterclasses del Atelier",
                        Icons.Default.RestaurantMenu, onNavigateToFavoritosRecetas, VerdePino
                    )
                    cl.duoc.mastermartini.ui.components.AccesoFavoritosPerfil(
                        "Mis Cursos Guardados", "Capacitaciones y módulos de especialidad del Atelier",
                        Icons.Default.School, onNavigateToFavoritosCursos, DoradoCaramelo
                    )
                    cl.duoc.mastermartini.ui.components.AccesoFavoritosPerfil(
                        "Mis Videos Guardados", "Técnicas audiovisuales de nuestros chefs asesores",
                        Icons.Default.PlayCircle, onNavigateToFavoritosVideos, VerdePino
                    )
                    cl.duoc.mastermartini.ui.components.AccesoFavoritosPerfil(
                        "Mis Puntos de Venta Guardados", "Supermercados y distribuidores de tu selección",
                        Icons.Default.Place, onNavigateToFavoritosPuntos, DoradoCaramelo
                    )
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                colors = CardDefaults.cardColors(containerColor = CremaCampo),
                border = cardBorder
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SupportAgent,
                            contentDescription = "Soporte Técnico",
                            tint = VerdePino,
                            modifier = Modifier.size(20.dp).alinearPrimeraLinea(22.sp, 20.dp)
                        )
                        Text(
                            text = "Asesoría Técnica con Maestros Pasteleros",
                            fontSize = EscalaTexto.cuerpoReducido,
                            lineHeight = EspaciadoLineasTexto.linea22,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal
                        )
                    }

                    Text(
                        text = "¿Tienes dudas sobre curvas de templado, estabilidad de cremas o formulaciones para tu negocio? Nuestros Chefs Asesores te atienden por WhatsApp.",
                        fontSize = EscalaTexto.detalle,
                        color = TextoSecundario,
                        lineHeight = EspaciadoLineasTexto.linea17
                    )

                    Button(
                        onClick = {
                            abrirEnlaceExterno(
                                url = "https://api.whatsapp.com/send/?phone=56944570770&text=Hola+Master+Martini%2C+tengo+una+consulta...&type=phone_number&app_absent=0",
                                mensajeError = "No se pudo abrir WhatsApp en el dispositivo."
                            )
                        },
                        shape = RoundedCornerShape(Dimensiones.radioBoton),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VerdeWhatsapp,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                        contentPadding = PaddingValues(vertical = 11.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.SupportAgent,
                            contentDescription = "WhatsApp",
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Contactar asesor técnico",
                            fontSize = EscalaTexto.secundario,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                border = cardBorder
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Contacto oficial en Chile", fontWeight = FontWeight.Bold, color = VerdePino)
                    Text("Av. Américo Vespucio 1385, Centro SpacioFlex, Módulo 3, Quilicura, Santiago.")
                    Text("Atención de lunes a viernes de 09:00 a 18:00 horas.")
                    Text("+56 2 2661 1700", color = VerdePino, modifier = Modifier.clickable {
                        abrirEnlaceExterno("tel:+56226611700", "No se encontró una aplicación para llamar.")
                    })
                    Text("clientes@mastermartini.cl", color = VerdePino, modifier = Modifier.clickable {
                        abrirEnlaceExterno("mailto:clientes@mastermartini.cl", "No se encontró una aplicación de correo.")
                    })
                }
            }
        }

        item {
            cl.duoc.mastermartini.ui.components.EnlacesSocialesMasterMartini()
        }

        item {
            Button(
                onClick = onNavigateToContacto,
                modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo),
                colors = ButtonDefaults.buttonColors(containerColor = VerdePino), shape = RoundedCornerShape(Dimensiones.radioBoton)
            ) {
                Text(
                    "Formulario de contacto e historial",
                    color = Color.White,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        if (!esInvitado) {
            item {
                cl.duoc.mastermartini.ui.components.SeguridadCuenta(
                    onCambiarContrasena = onCambiarContrasena,
                    onEliminarCuenta = onEliminarCuenta
                )
            }
        }


    }
}
