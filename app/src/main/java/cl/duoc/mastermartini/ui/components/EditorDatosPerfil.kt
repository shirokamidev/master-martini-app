package cl.duoc.mastermartini.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Business
import androidx.compose.material3.Icon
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.CampoEntradaTexto
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.TextoPrincipal


@Composable
fun EditorDatosPerfil(cuenta: UsuarioEntity, contenidoViewModel: ContenidoViewModel) {
    var editar by rememberSaveable(cuenta.id) { mutableStateOf(false) }
    var nombre by rememberSaveable(cuenta.id) {
        mutableStateOf(if (cuenta.esEmpresa) cuenta.razonSocial ?: cuenta.nombre else cuenta.nombre)
    }
    var nombres by rememberSaveable(cuenta.id, saver = Saver<MutableState<NombresPerfil>, List<String>>(
        save = { listOf(it.value.primerNombre, it.value.segundoNombre, it.value.primerApellido, it.value.segundoApellido) },
        restore = { mutableStateOf(NombresPerfil(it[0], it[1], it[2], it[3])) }
    )) { mutableStateOf(obtenerNombresPerfil(cuenta)) }
    var intentoGuardar by rememberSaveable(cuenta.id) { mutableStateOf(false) }
    var telefono by rememberSaveable(cuenta.id) { mutableStateOf(cuenta.telefono) }
    var correo by rememberSaveable(cuenta.id) { mutableStateOf(cuenta.email) }
    var rut by rememberSaveable(cuenta.id) { mutableStateOf(cuenta.rutEmpresa.orEmpty()) }
    var errorCorreo by rememberSaveable(cuenta.id) { mutableStateOf<String?>(null) }
    var errorRut by rememberSaveable(cuenta.id) { mutableStateOf<String?>(null) }
    var region by rememberSaveable(cuenta.id) { mutableStateOf(cuenta.region) }
    var comuna by rememberSaveable(cuenta.id) { mutableStateOf(cuenta.comuna) }
    var mensaje by rememberSaveable(cuenta.id) { mutableStateOf("") }
    var procesando by androidx.compose.runtime.remember(cuenta.id) { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
        colors = CardDefaults.cardColors(containerColor = CremaTarjeta)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            cl.duoc.mastermartini.ui.design.atoms.TituloSeccion("Mis datos personales")
            if (!editar) {
                Text("Correo: ${cuenta.email}", color = TextoPrincipal)
                if (!cuenta.rutEmpresa.isNullOrBlank()) Text("RUT: ${cuenta.rutEmpresa}", color = TextoPrincipal)
            }
            if (!editar) {
                Text("${if (cuenta.esEmpresa) "Razón social" else "Nombre"}: $nombre")
                Text("Teléfono: ${cuenta.telefono}")
                Text("Ubicación: ${cuenta.comuna}, ${cuenta.region}")
                Button(onClick = { editar = true }, modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)) {
                    Text("Editar mis datos")
                }
            } else {
                if (cuenta.tipoCuenta == "ADMIN") {
                    CampoEntradaTexto("Correo electrónico *", correo, {
                        correo = it
                        errorCorreo = null
                    }, 100, error = errorCorreo, iconoInicio = Icons.Default.Email)
                    CampoEntradaTexto("RUT *", rut, {
                        rut = cl.duoc.mastermartini.domain.usecase.validation.LimitesEntrada.rut(it)
                        errorRut = null
                    }, 9, error = errorRut, iconoInicio = Icons.Default.Badge)
                }
                if (cuenta.esEmpresa) {
                    cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Razón social *")
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it.take(100); mensaje = "" },
                        label = null,
                        placeholder = { Text(cl.duoc.mastermartini.ui.design.foundations.referenciaCampoFormulario("Razón social")) },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Default.Business, contentDescription = null, tint = cl.duoc.mastermartini.ui.theme.VerdePino) },
                        trailingIcon = { IconoEstadoCampo(nombre, "Razón social") }
                    )
                } else {
                    CamposNombrePerfil(
                        nombres = nombres,
                        onCambiar = { nombres = it; mensaje = "" },
                        mostrarErrores = intentoGuardar
                    )
                }
                cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Teléfono *")
                OutlinedTextField(
                    value = telefono,
                    onValueChange = { valor ->
                        telefono = valor.filter { it.isDigit() || it == '+' }.take(12)
                        mensaje = ""
                    },
                    label = null,
                    placeholder = { Text(cl.duoc.mastermartini.ui.design.foundations.referenciaCampoFormulario("Teléfono")) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, tint = cl.duoc.mastermartini.ui.theme.VerdePino) },
                    trailingIcon = { IconoEstadoCampo(telefono, "Teléfono") }
                )
                SelectorUbicacion(
                    region = region,
                    comuna = comuna,
                    onRegionChange = { region = it; mensaje = "" },
                    onComunaChange = { comuna = it; mensaje = "" },
                    errorRegion = if (mensaje.contains("región", ignoreCase = true)) "Selecciona una región." else null,
                    errorComuna = if (mensaje.contains("comuna", ignoreCase = true)) "Selecciona una comuna." else null
                )
                if (mensaje.isNotBlank()) {
                    MensajeFormulario(mensaje, esMensajeCorrecto(mensaje))
                }
                Button(
                    onClick = {
                        intentoGuardar = true
                        if (cuenta.tipoCuenta == "ADMIN") {
                            val validacionCorreo = cl.duoc.mastermartini.domain.usecase.validation.ValidarCorreoUseCase()(correo)
                            val validacionRut = cl.duoc.mastermartini.domain.usecase.validation.ValidarRutUseCase()(rut)
                            errorCorreo = if (validacionCorreo.esValido) null else validacionCorreo.mensajeError ?: "Ingresa un correo válido."
                            errorRut = if (validacionRut.esValido) null else validacionRut.mensajeError ?: "Ingresa un RUT válido."
                        }
                        val datosIguales = telefono == cuenta.telefono && region == cuenta.region && comuna == cuenta.comuna &&
                            (if (cuenta.esEmpresa) nombre == (cuenta.razonSocial ?: cuenta.nombre)
                             else nombres == obtenerNombresPerfil(cuenta)) &&
                            (cuenta.tipoCuenta != "ADMIN" || (correo == cuenta.email && rut == cuenta.rutEmpresa.orEmpty()))
                        if (datosIguales) {
                            mensaje = "No se efectuaron cambios porque los datos siguen iguales."
                        } else if (errorCorreo == null && errorRut == null) {
                            procesando = true
                            mensaje = ""
                            contenidoViewModel.actualizarDatosPerfil(
                                cuenta, if (cuenta.esEmpresa) nombre else nombres.primerNombre, telefono, region, comuna,
                                nombres = if (cuenta.esEmpresa) null else nombres,
                                correoAdministrador = if (cuenta.tipoCuenta == "ADMIN") correo else null,
                                rutAdministrador = if (cuenta.tipoCuenta == "ADMIN") rut else null
                            ) { resultado ->
                                mensaje = resultado
                                procesando = false
                            }
                        }
                    },
                    enabled = !procesando,
                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = cl.duoc.mastermartini.ui.theme.VerdePino, disabledContainerColor = cl.duoc.mastermartini.ui.theme.VerdePino),
                    modifier = Modifier.fillMaxWidth().heightIn(min = Dimensiones.altoBotonMinimo), shape = RoundedCornerShape(Dimensiones.radioBoton)
                ) { TextoBotonOperacion("Guardar cambios", procesando) }
                androidx.compose.material3.TextButton(
                    enabled = !procesando,
                    onClick = {
                        editar = false
                        mensaje = ""
                        nombre = if (cuenta.esEmpresa) cuenta.razonSocial ?: cuenta.nombre else cuenta.nombre
                        nombres = obtenerNombresPerfil(cuenta)
                        telefono = cuenta.telefono
                        region = cuenta.region
                        comuna = cuenta.comuna
                        correo = cuenta.email
                        rut = cuenta.rutEmpresa.orEmpty()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Cancelar", color = cl.duoc.mastermartini.ui.theme.VerdePino, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold) }
            }
            if (cuenta.tipoCuenta != "ADMIN") {
                Text("Para cambiar tu correo o RUT, utiliza el formulario de contacto.", color = TextoSecundario)
            }
        }
    }
}
