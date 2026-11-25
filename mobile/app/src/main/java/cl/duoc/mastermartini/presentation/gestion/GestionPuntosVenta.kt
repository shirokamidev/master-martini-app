package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.material.icons.filled.Place

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.unit.dp
import cl.duoc.mastermartini.data.local.room.entity.PuntoVentaEntity
import cl.duoc.mastermartini.ui.components.OpcionSeleccion
import cl.duoc.mastermartini.ui.components.SelectorCoordenadas
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario


@Composable
internal fun GestionPuntosVenta(datos: DatosGestion, viewModel: GestionViewModel) {
    val esAdmin = datos.cuenta.tipoCuenta == "ADMIN"
    val mensaje by viewModel.mensaje.collectAsState()
    val empresas = datos.usuarios.filter { it.tipoCuenta == "EMPRESA" }
    var formulario by rememberSaveable { mutableStateOf(false) }
    var puntoEditarId by rememberSaveable { mutableStateOf<Int?>(null) }
    val puntoEditar = datos.puntosVenta.firstOrNull { it.id == puntoEditarId }
    var busqueda by rememberSaveable { mutableStateOf("") }
    var empresaId by rememberSaveable { mutableStateOf(datos.cuenta.id) }
    var nombre by rememberSaveable { mutableStateOf("") }
    var direccion by rememberSaveable { mutableStateOf("") }
    var comuna by rememberSaveable { mutableStateOf("") }
    var latitud by rememberSaveable { mutableStateOf("") }
    var longitud by rememberSaveable { mutableStateOf("") }
    var telefono by rememberSaveable { mutableStateOf("") }
    var ubicacionConfirmada by rememberSaveable { mutableStateOf(false) }
    var empresaSinSeleccionar by rememberSaveable { mutableStateOf(false) }
    var puntoIndependiente by rememberSaveable { mutableStateOf(false) }
    val avisoGuardado = LocalEstadoAvisoGuardadoGestion.current
    LaunchedEffect(mensaje) {
        if (formulario && (isManagementSaveSuccessful(mensaje) || mensaje == "Punto de venta eliminado.")) {
            if (mensaje != "Punto de venta eliminado.") avisoGuardado?.mostrar(mensaje, puntoEditar?.id?.let { "punto:" + it })
            busqueda = ""
            formulario = false
        }
    }

    var firmaInicial by rememberSaveable { mutableStateOf("") }
    fun firmaActual(): String = listOf(empresaId.toString(),puntoIndependiente.toString(),nombre,direccion,comuna,latitud,longitud,telefono).joinToString("\u0002")

    fun iniciar(punto: PuntoVentaEntity?) {
        viewModel.limpiarMensaje()
        puntoEditarId = punto?.id
        empresaId = punto?.empresaId ?: if (esAdmin) 0 else datos.cuenta.id
        empresaSinSeleccionar = false
        puntoIndependiente = punto == null || punto.empresaId == null
        nombre = punto?.nombre ?: ""
        direccion = punto?.direccion ?: ""
        comuna = punto?.comuna ?: ""
        latitud = punto?.latitud?.toString() ?: ""
        longitud = punto?.longitud?.toString() ?: ""
        telefono = punto?.telefono ?: ""
        ubicacionConfirmada = false
        firmaInicial = firmaActual()
        formulario = true
    }
    RegistrarCrearGestion("Crear", visible = !formulario) { iniciar(null) }
    TituloGestion(if (formulario && puntoEditar == null) "Crear punto de venta" else if (formulario) "Editar punto de venta" else "Puntos de venta")
    if (!formulario) {
        Text("Administra locales, direcciones y vínculos con las empresas registradas.",
            color = TextoSecundario, style = androidx.compose.material3.MaterialTheme.typography.bodyMedium)
        InstruccionSeleccionGestion("Toca una o varias tarjetas para seleccionarlas. Puedes editar una o borrar las seleccionadas con los botones inferiores.")
    }
    if (formulario) {
        BotonVolverGestion("Volver a locales", { formulario = false }, hayCambios = firmaInicial != firmaActual())
        PanelGestion {
            if (esAdmin) {
                Text("Vinculación del local *", color = TextoPrincipal)
                OpcionSeleccion(
                    selected = puntoIndependiente,
                    onClick = {
                        puntoIndependiente = true
                        empresaId = 0
                        empresaSinSeleccionar = false
                        viewModel.limpiarErrorCampo("Vinculación del local *")
                    },
                    label = { Text("Local externo, sin cuenta registrada") }
                )
                if (empresas.isNotEmpty()) {
                    androidx.compose.foundation.lazy.LazyRow(
                        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp)
                    ) {
                        items(empresas.size) { indice ->
                            val empresa = empresas[indice]
                            OpcionSeleccion(
                                selected = !puntoIndependiente && empresaId == empresa.id,
                                onClick = {
                                    empresaId = empresa.id
                                    puntoIndependiente = false
                                    empresaSinSeleccionar = false
                                    viewModel.limpiarErrorCampo("Vinculación del local *")
                                },
                                label = { Text(empresa.nombre) }
                            )
                        }
                    }
                }
                if (empresaSinSeleccionar || LocalErroresGestion.current.containsKey("Vinculación del local *")) {
                    cl.duoc.mastermartini.ui.components.TextoErrorCampo(
                        "Selecciona una empresa registrada o marca local externo."
                    )
                }
            }
            CampoGestion("Nombre del local *", nombre) { nombre = it }
            CampoGestion("Dirección *", direccion) { direccion = it; ubicacionConfirmada = false }
            CampoGestion("Comuna *", comuna) { comuna = it; ubicacionConfirmada = false }
            CampoGestion("Latitud *", latitud) { latitud = it; ubicacionConfirmada = false }
            CampoGestion("Longitud *", longitud) { longitud = it; ubicacionConfirmada = false }
            Text(
                "Ubicación del local: ${direccion.ifBlank { "Sin dirección" }}, ${comuna.ifBlank { "sin comuna" }}",
                color = TextoSecundario
            )
            SelectorCoordenadas(
                latitud = latitud,
                longitud = longitud,
                referenciaLocal = if (direccion.isNotBlank() && comuna.isNotBlank()) "$direccion, $comuna" else "",
                onUbicacionElegida = { nuevaLatitud, nuevaLongitud ->
                    latitud = nuevaLatitud.toString()
                    longitud = nuevaLongitud.toString()
                    ubicacionConfirmada = true
                }
            )
            CampoGestion("Teléfono", telefono) { telefono = it }
            if (ubicacionConfirmada) {
                cl.duoc.mastermartini.ui.components.MensajeFormulario(
                    "Ubicación seleccionada. Verifica el nombre y la dirección antes de guardar.",
                    correcto = true
                )
            }
            BotonGestion(
                if (puntoEditar == null) "Agregar punto de venta" else "Guardar punto de venta",
                mensajeErrorLocal = empresaSinSeleccionar
            ) {
                empresaSinSeleccionar = esAdmin && !puntoIndependiente && empresaId <= 0
                if (empresaSinSeleccionar) return@BotonGestion
                viewModel.guardarPunto(
                    datos.cuenta, nombre, direccion, comuna, latitud, longitud,
                    telefono, puntoEditar, if (puntoIndependiente) null else empresaId
                )
            }
            puntoEditar?.let { punto ->
                BotonEliminarEdicionGestion(
                    clave = "punto:${punto.id}", titulo = punto.nombre,
                    etiqueta = "Eliminar punto de venta",
                    alEliminar = { viewModel.eliminarPunto(datos.cuenta, punto) }
                )
            }
            BotonCancelarGestion { formulario = false }
        }
    } else {
        AvisoEliminacionGestion()
        BusquedaGestion(busqueda, { busqueda = it }, "puntos de venta")
        val puntos = if (esAdmin) datos.puntosVenta else datos.puntosVenta.filter { it.empresaId == datos.cuenta.id }
        val filtrados = puntos.filter {
            it.nombre.contains(busqueda, true) || it.comuna.contains(busqueda, true) || it.direccion.contains(busqueda, true)
        }.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) }
        CuadriculaTarjetasGestion(filtrados, claveRegistro = { "punto:" + it.id },
            tituloRegistro = { it.nombre }, onEditar = { iniciar(it) },
            onEliminar = { viewModel.eliminarPunto(datos.cuenta, it) }) { punto ->
            PanelGestion() {
                EncabezadoRegistroGestion(
                    title = punto.nombre,
                    recordKey = "punto:${punto.id}",
                    category = punto.comuna,
                    placeholderIcon = androidx.compose.material.icons.Icons.Default.Place,
                    onEliminar = null
                )
                Text(punto.direccion, color = TextoSecundario, maxLines = 1,
                    softWrap = false, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)

            }
        }
    }
}
