package cl.duoc.mastermartini.presentation.gestion

import androidx.compose.material.icons.filled.Business

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino


@Composable
internal fun GestionProductosEmpresa(datos: DatosGestion, viewModel: GestionViewModel) {
    val esAdmin = datos.cuenta.tipoCuenta == "ADMIN"
    val empresas = datos.usuarios.filter { it.tipoCuenta == "EMPRESA" }
        .sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) }
    var empresaId by rememberSaveable { mutableStateOf(if (esAdmin) 0 else datos.cuenta.id) }
    var productoEditarId by rememberSaveable { mutableStateOf<Int?>(null) }
    val productoEditar = datos.productos.firstOrNull { it.id == productoEditarId }
    var asociacionNueva by rememberSaveable { mutableStateOf(false) }
    var precio by rememberSaveable { mutableStateOf("0") }
    var intentoGuardarPrecio by rememberSaveable { mutableStateOf(false) }
    var observaciones by rememberSaveable { mutableStateOf("") }
    var busqueda by rememberSaveable { mutableStateOf("") }
    val mensaje by viewModel.mensaje.collectAsState()
    val empresaActual = empresas.firstOrNull { it.id == empresaId }
    val aviso = LocalEstadoAvisoGuardadoGestion.current
    LaunchedEffect(mensaje) {
        if (productoEditar != null && (mensaje == "Oferta actualizada correctamente." || mensaje == "Producto retirado de la empresa.")) {
            if (mensaje != "Producto retirado de la empresa.") aviso?.mostrar(mensaje, "asociacion:${empresaId}:${productoEditar?.id}")
            productoEditarId = null
            asociacionNueva = false
            busqueda = ""
            viewModel.limpiarMensaje()
        }
    }

    if (esAdmin && empresaId == 0) {
        TituloGestion("Empresas registradas")
        Text("Selecciona una empresa para consultar y administrar sus productos comercializados.", color = TextoSecundario)
        BusquedaGestion(busqueda, { busqueda = it }, "empresas")
        CuadriculaTarjetasGestion(empresas.filter { it.nombre.contains(busqueda, true) || it.email.contains(busqueda, true) }) { empresa ->
            PanelGestion {
                EncabezadoRegistroGestion(
                    title = empresa.nombre,
                    category = "Empresa",
                    placeholderIcon = androidx.compose.material.icons.Icons.Default.Business
                )
                Text(empresa.email, color = TextoSecundario, maxLines = 1,
                    softWrap = false, overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis)
                val irArriba = LocalAbrirFormularioGestion.current
                BotonGestion("Ver productos de la empresa") {
                    empresaId = empresa.id
                    busqueda = ""
                    irArriba?.invoke()
                }
            }
        }
        return
    }

    EncabezadoSeccionGestion(
        "Productos de ${empresaActual?.razonSocial ?: empresaActual?.nombre ?: "la empresa"}",
        "Estas asociaciones aparecen en el perfil de Empresa y en la ficha pública de cada producto.",
        datos.productosEmpresa.count { it.empresaId == empresaId },
        mostrarDeslizamiento = esAdmin && productoEditar == null
    )
    if (esAdmin) {
        val asociacionEditada = datos.productosEmpresa.firstOrNull { it.empresaId == empresaId && it.productoId == productoEditar?.id }
        val ofertaModificada = productoEditar != null && (precio != (asociacionEditada?.precioReferencial?.toString() ?: "") || observaciones != asociacionEditada?.observaciones.orEmpty())
        BotonVolverGestion(if (productoEditar == null) "Volver a empresas" else "Volver a ofertas", {
            if (productoEditar != null) productoEditarId = null else { empresaId = 0; busqueda = "" }
        }, hayCambios = ofertaModificada)
    }
    val productoActual = productoEditar
    if (productoActual != null) {
        val asociacion = datos.productosEmpresa.firstOrNull {
            it.empresaId == empresaId && it.productoId == productoActual.id
        }
        PanelGestion {
            Text(if (asociacionNueva) "Asociar ${productoActual.nombre}" else "Editar oferta de ${productoActual.nombre}", fontWeight = FontWeight.Bold, color = TextoPrincipal)
            Text("El precio indicado es referencial y no constituye una compra.", color = TextoSecundario)
            val precioValido = precio.toIntOrNull()?.let { it >= 0 } == true
            CampoGestion("Precio referencial *", precio,
                errorExplicito = if (intentoGuardarPrecio && !precioValido) "Ingresa un precio válido, sin valores negativos." else null
            ) {
                precio = it.filter { caracter -> caracter.isDigit() }.take(9)
                intentoGuardarPrecio = false
            }
            CampoGestion("Observaciones", observaciones, 2) { observaciones = it }
            BotonGestion("Guardar oferta", mensajeErrorLocal = intentoGuardarPrecio && !precioValido) {
                intentoGuardarPrecio = true
                if (precioValido) {
                    if (!asociacionNueva && asociacion != null &&
                        asociacion.precioReferencial == precio.toIntOrNull() &&
                        asociacion.observaciones == observaciones.trim()) {
                        aviso?.mostrar(MENSAJE_SIN_CAMBIOS, "asociacion:${empresaId}:${productoActual.id}")
                        productoEditarId = null
                    } else {
                        viewModel.guardarOfertaEmpresa(datos.cuenta, empresaId, productoActual.id, precio, observaciones)
                    }
                }
            }
            if (!asociacionNueva) {
                BotonEliminarEdicionGestion(
                    clave = "asociacion:${empresaId}:${productoActual.id}", titulo = productoActual.nombre,
                    etiqueta = "Eliminar oferta",
                    alEliminar = { viewModel.cambiarProductoEmpresa(datos.cuenta, empresaId, productoActual.id, true) }
                )
            }
            BotonCancelarGestion { productoEditarId = null }
        }
        return
    }

    BusquedaGestion(busqueda, { busqueda = it }, "productos")
    AvisoEliminacionGestion()
    Text("Productos comercializados", color = VerdePino, fontWeight = FontWeight.Bold)
    val asociaciones = datos.productosEmpresa.filter { it.empresaId == empresaId }
    val idsOfrecidos = asociaciones.map { it.productoId }.toSet()
    val productosFiltrados = datos.productos.filter {
        it.nombre.contains(busqueda, true) || it.sku.contains(busqueda, true) || it.linea.contains(busqueda, true)
    }.sortedWith { a, b -> ordenAlfabeticoGestion.compare(a.nombre, b.nombre) }
    val ofrecidos = productosFiltrados.filter { it.id in idsOfrecidos }
    if (ofrecidos.isEmpty()) {
        Text(if (busqueda.isBlank()) "Esta empresa todavía no tiene productos asociados." else
            "No hay productos asociados que coincidan con la búsqueda.", color = TextoSecundario)
    } else {
        Text("Esta empresa está ofreciendo algunos de los siguientes productos del catálogo.", color = TextoSecundario)
    }
    CuadriculaTarjetasGestion(ofrecidos, claveRegistro = { "asociacion:${empresaId}:${it.id}" },
        tituloRegistro = { it.nombre },
        onEditar = { producto: ProductoEntity ->
            val oferta = asociaciones.first { it.productoId == producto.id }
            productoEditarId = producto.id
            intentoGuardarPrecio = false
            asociacionNueva = false
            precio = oferta.precioReferencial.toString()
            observaciones = oferta.observaciones
        },
        onEliminar = { producto: ProductoEntity -> viewModel.cambiarProductoEmpresa(datos.cuenta, empresaId, producto.id, true) }) { producto ->
        val oferta = asociaciones.first { it.productoId == producto.id }
        PanelGestion {
            EncabezadoRegistroGestion(
                title = producto.nombre,
                recordKey = "asociacion:${empresaId}:${producto.id}",
                category = producto.linea,
                imageUri = cl.duoc.mastermartini.ui.utils.UtilidadesImagenProducto.obtenerUrl(producto),
                details = "Precio referencial: $${String.format(java.util.Locale.forLanguageTag("es-CL"), "%,d", oferta.precioReferencial)}",
                showDetails = true,
                reserveTwoTitleLines = false,
                onEliminar = null
            )
            ManagementRecordDescription(producto.descripcion)
            if (oferta.observaciones.isNotBlank()) {
                ManagementRecordDescription(oferta.observaciones, lineas = 1)
            }


        }
    }
    TituloGestion("Asociar productos del catálogo")
    Text(
        "Selecciona productos existentes. Aparecerán asociados a la empresa, sin crear pedidos ni registrar ventas.",
        color = TextoSecundario
    )
    CuadriculaTarjetasGestion(productosFiltrados.filter { it.id !in idsOfrecidos }) { producto ->
        PanelGestion {
            EncabezadoRegistroGestion(
                title = producto.nombre,
                category = producto.linea,
                imageUri = cl.duoc.mastermartini.ui.utils.UtilidadesImagenProducto.obtenerUrl(producto),
                details = producto.sku
            )
            ManagementRecordDescription(producto.descripcion)
            BotonGestion("Asociar a esta empresa") {
                productoEditarId = producto.id
                intentoGuardarPrecio = false
                asociacionNueva = true
                precio = ""
                observaciones = ""
            }
        }
    }
}
