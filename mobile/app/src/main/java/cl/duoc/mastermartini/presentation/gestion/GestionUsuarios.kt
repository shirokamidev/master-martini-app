package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.ui.components.OpcionSeleccion
import cl.duoc.mastermartini.ui.components.SelectorUbicacion
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
internal fun GestionUsuarios(datos: DatosGestion, viewModel: GestionViewModel, soloEmpresas: Boolean) {
    val mensaje by viewModel.mensaje.collectAsState()
    var formulario by rememberSaveable { mutableStateOf(false) }
    var actualId by rememberSaveable { mutableStateOf<Int?>(null) }
    val actual = datos.usuarios.firstOrNull { it.id == actualId }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var rolFiltro by rememberSaveable { mutableStateOf(if (soloEmpresas) "EMPRESA" else "TODOS") }
    var primerNombre by rememberSaveable { mutableStateOf("") }
    var segundoNombre by rememberSaveable { mutableStateOf("") }
    var primerApellido by rememberSaveable { mutableStateOf("") }
    var segundoApellido by rememberSaveable { mutableStateOf("") }
    var razonSocial by rememberSaveable { mutableStateOf("") }
    var correo by rememberSaveable { mutableStateOf("") }
    var clave by remember { mutableStateOf("") }
    var telefono by rememberSaveable { mutableStateOf("") }
    var rut by rememberSaveable { mutableStateOf("") }
    var region by rememberSaveable { mutableStateOf("") }
    var comuna by rememberSaveable { mutableStateOf("") }
    var rol by rememberSaveable { mutableStateOf("PERSONA") }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    LaunchedEffect(mensaje) {
        if (formulario && (isManagementSaveSuccessful(mensaje) || mensaje == "Usuario eliminado.")) {
            if (mensaje != "Usuario eliminado.") avisoGuardado?.mostrar(mensaje, actual?.id?.let { "usuario:" + it })
            busqueda = ""
            formulario = false
        }
    }

    var firmaInicial by rememberSaveable { mutableStateOf("") }
    fun firmaActual(): String = listOf(primerNombre,segundoNombre,primerApellido,segundoApellido,razonSocial,correo,clave.isNotEmpty().toString(),telefono,rut,region,comuna,rol).joinToString("\u0002")

    fun iniciar(usuario: UsuarioEntity?) {
        viewModel.limpiarMensaje()
        actualId = usuario?.id
        val partes = if (usuario != null && usuario.primerNombre.isBlank() && usuario.tipoCuenta != "EMPRESA") {
            cl.duoc.mastermartini.domain.model.NombresPersona.separar(usuario.nombre)
        } else {
            listOf(usuario?.primerNombre.orEmpty(), usuario?.segundoNombre.orEmpty(),
                usuario?.primerApellido.orEmpty(), usuario?.segundoApellido.orEmpty())
        }
        primerNombre = partes[0]
        segundoNombre = partes[1]
        primerApellido = partes[2]
        segundoApellido = partes[3]
        razonSocial = if (usuario?.tipoCuenta == "EMPRESA") usuario.razonSocial ?: usuario.nombre else ""
        correo = usuario?.email ?: ""
        clave = ""
        telefono = usuario?.telefono ?: ""
        rut = usuario?.rutEmpresa.orEmpty()
        region = usuario?.region.orEmpty()
        comuna = usuario?.comuna.orEmpty()
        rol = usuario?.tipoCuenta ?: if (soloEmpresas) "EMPRESA" else "PERSONA"
        firmaInicial = firmaActual()
        formulario = true
    }

    RegistrarCrearGestion("Crear", visible = !formulario) { iniciar(null) }
    TituloGestion(
        if (formulario && actual == null) {
            if (soloEmpresas) "Crear empresa" else "Crear usuario"
        } else if (formulario) {
            if (soloEmpresas) "Editar empresa" else "Editar usuario"
        } else if (soloEmpresas) {
            "Empresas registradas"
        } else {
            "Usuarios y perfiles"
        }
    )
    if (!formulario) {
        Text(if (soloEmpresas) "Revisa las empresas registradas y administra sus datos." else "Consulta los perfiles de las cuentas registradas y sus permisos.",
            color = TextoSecundario, style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
        InstruccionSeleccionGestion("Toca una o varias tarjetas para seleccionarlas. Puedes editar una o borrar las seleccionadas con los botones inferiores.")
    }
    if (formulario) {
        BotonVolverGestion("Volver al listado", { formulario = false }, hayCambios = firmaInicial != firmaActual())
        PanelGestion {
            if (rol == "EMPRESA") {
                CampoGestion("Razón social *", razonSocial) { razonSocial = it }
                Text("Datos de contacto de la empresa (Opcional)", color = cl.duoc.mastermartini.ui.theme.TextoPrincipal)
            }
            CampoGestion(if (rol == "EMPRESA") "Primer nombre (Opcional)" else "Primer nombre *", primerNombre) { primerNombre = it }
            CampoGestion("Segundo nombre (Opcional)", segundoNombre) { segundoNombre = it }
            CampoGestion(if (rol == "EMPRESA") "Primer apellido (Opcional)" else "Primer apellido *", primerApellido) { primerApellido = it }
            CampoGestion("Segundo apellido (Opcional)", segundoApellido) { segundoApellido = it }
            CampoGestion("Correo electrónico *", correo) { correo = it }
            CampoGestion("RUT *", rut) { rut = it }
            CampoGestion(if (actual == null) "Contraseña *" else "Nueva contraseña (Opcional)", clave) { clave = it }
            CampoGestion("Teléfono *", telefono) { telefono = it }
            SelectorUbicacion(
                region = region,
                comuna = comuna,
                onRegionChange = { region = it },
                onComunaChange = { comuna = it },
                errorRegion = LocalErroresGestion.current["Región de residencia *"],
                errorComuna = LocalErroresGestion.current["Comuna *"],
                mostrarIconos = false
            )
            cl.duoc.mastermartini.ui.design.foundations.EtiquetaFormulario("Tipo de cuenta *")
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf(
                    "PERSONA" to "Persona natural",
                    "EMPRESA" to "Empresa / Negocio",
                    "CHEF_INTERNO" to "Chef asesor",
                    "MARKETING" to "Marketing",
                    "ADMIN" to "Administrador"
                ).forEach { opcion ->
                    OpcionSeleccion(
                        selected = rol == opcion.first,
                        onClick = { rol = opcion.first },
                        label = { Text(opcion.second) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            BotonGestion(
                if (actual == null) {
                    if (soloEmpresas) "Crear empresa" else "Crear usuario"
                } else {
                    if (soloEmpresas) "Guardar empresa" else "Guardar usuario"
                }
            ) {
                viewModel.guardarCuenta(
                    datos.cuenta, actual, primerNombre, segundoNombre, primerApellido,
                    segundoApellido, razonSocial, correo, clave, telefono, comuna, rol, region, rut
                )
            }
            actual?.let { usuario ->
                BotonEliminarEdicionGestion(
                    clave = "usuario:${usuario.id}", titulo = usuario.nombre,
                    etiqueta = if (soloEmpresas) "Eliminar empresa" else "Eliminar usuario",
                    alEliminar = { viewModel.eliminarUsuario(datos.cuenta, usuario) }
                )
            }
            BotonCancelarGestion { formulario = false }
        }
    } else {
        AvisoEliminacionGestion()
        BusquedaGestion(
            texto = busqueda,
            onTextoChange = { busqueda = it },
            descripcion = if (soloEmpresas) "empresas" else "usuarios",
            mostrarRoles = !soloEmpresas,
            rol = rolFiltro,
            onRolChange = { rolFiltro = it }
        )
        val usuariosFiltrados = datos.usuarios.filter { usuario ->
            val rolCoincide = if (soloEmpresas) usuario.tipoCuenta == "EMPRESA"
                else rolFiltro == "TODOS" || usuario.tipoCuenta == rolFiltro
            rolCoincide && (
                usuario.nombre.contains(busqueda, true) ||
                usuario.email.contains(busqueda, true) ||
                usuario.comuna.contains(busqueda, true) ||
                usuario.giroComercial.orEmpty().contains(busqueda, true) ||
                usuario.interesesContenido.contains(busqueda, true) ||
                usuario.tamanoNegocio.contains(busqueda, true)
            )
        }
        CuadriculaTarjetasGestion(usuariosFiltrados.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) },
            claveRegistro = { "usuario:" + it.id }, tituloRegistro = { it.nombre },
            onEditar = { iniciar(it) }, onEliminar = { viewModel.eliminarUsuario(datos.cuenta, it) }) { usuario ->
            PanelGestion() {
                val context = LocalContext.current.applicationContext
                val preferences = remember(context) { cl.duoc.mastermartini.data.local.datastore.PreferenciasUsuario(context) }
                val photo by remember(usuario.id) { preferences.obtenerFotoPerfil(usuario.id) }.collectAsState(initial = "")
                EncabezadoRegistroGestion(
                    title = usuario.nombre,
                    recordKey = "usuario:${usuario.id}",
                    category = cl.duoc.mastermartini.domain.model.RolesCuenta.nombre(usuario.tipoCuenta),
                    imageUri = photo,
                    placeholderIcon = androidx.compose.material.icons.Icons.Default.Person,
                    onEliminar = null
                )
                Text(usuario.email, color = TextoSecundario, maxLines = 1,
                    softWrap = false, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)

            }
        }
    }
}
