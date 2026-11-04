package cl.duoc.mastermartini.presentation.scanner

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.ExperimentalGetImage
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FlashOff
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.VideocamOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInRoot
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.zIndex
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModelFactory
import cl.duoc.mastermartini.ui.components.IconoEstadoCampo
import cl.duoc.mastermartini.ui.design.atoms.Button
import cl.duoc.mastermartini.ui.design.atoms.IconButton
import cl.duoc.mastermartini.ui.design.atoms.OutlinedTextField
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.BordeLino
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.theme.CremaTarjeta
import cl.duoc.mastermartini.ui.theme.DoradoCaramelo
import cl.duoc.mastermartini.ui.theme.EscalaTexto
import cl.duoc.mastermartini.ui.theme.Gotham
import cl.duoc.mastermartini.ui.theme.EspaciadoLineasTexto
import cl.duoc.mastermartini.ui.theme.TextoPrincipal
import cl.duoc.mastermartini.ui.theme.TextoSecundario
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.theme.VerdePinoOscuro
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage
import kotlinx.coroutines.launch


@OptIn(ExperimentalGetImage::class)
@Composable
fun EscanerScreen(
    onBack: () -> Unit,
    onProductoDetectado: (Int) -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val coroutineScope = rememberCoroutineScope()
    val contenidoViewModel: ContenidoViewModel = viewModel(factory = ContenidoViewModelFactory(context.applicationContext))

    val barcodeScanner = remember { BarcodeScanning.getClient() }
    var cameraControlInstance by remember { mutableStateOf<Camera?>(null) }
    DisposableEffect(context) {
        val cameraProvider = ProcessCameraProvider.getInstance(context)
        onDispose {
            cameraControlInstance?.cameraControl?.enableTorch(false)
            cameraProvider.addListener({
                try {
                    cameraProvider.get().unbindAll()
                } catch (excepcion: Exception) {
                    android.util.Log.w("ScannerScreen", "No se pudo liberar la cámara", excepcion)
                }
            }, ContextCompat.getMainExecutor(context))
            barcodeScanner.close()
        }
    }

    val productosDisponibles by contenidoViewModel.productos.collectAsState(initial = emptyList())

    var tienePermisoCamara by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    var isFlashActivo by remember { mutableStateOf(false) }

    var codigoNoRegistrado by remember { mutableStateOf<String?>(null) }
    var yaEscaneado by remember { mutableStateOf(false) }

    var codigoManual by remember { mutableStateOf("") }
    var codigoDetectadoExitoso by remember { mutableStateOf<String?>(null) }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { concedido ->
        tienePermisoCamara = concedido
        if (!concedido) {
            Toast.makeText(
                context,
                "Permite el acceso a la cámara para escanear productos.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    LaunchedEffect(Unit) {
        if (!tienePermisoCamara) {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    fun procesarCodigoEan(codigo: String) {
        coroutineScope.launch {
            val producto = contenidoViewModel.buscarProductoPorCodigo(codigo.trim())
            if (producto != null) {
                yaEscaneado = true
                codigoDetectadoExitoso = producto.nombre
                Toast.makeText(context, "✓ Producto identificado: ${producto.nombre}", Toast.LENGTH_SHORT).show()
                onProductoDetectado(producto.id)
            } else {
                yaEscaneado = true
                codigoNoRegistrado = codigo.trim()
            }
        }
    }

    val transition = rememberInfiniteTransition(label = "laser_animation")
    val laserPosition by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "laser_y"
    )

    val tecladoVisible = WindowInsets.ime.getBottom(LocalDensity.current) > 0
    val orientacionHorizontal = LocalConfiguration.current.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
    val densidad = LocalDensity.current
    val escalaFuente = densidad.fontScale
    val alturaPantalla = LocalConfiguration.current.screenHeightDp.toFloat()
    val alturaPanelMaxima = (alturaPantalla - 70f).coerceAtLeast(160f)
    val alturaInicial = when {
        escalaFuente >= 1.25f -> 300f
        escalaFuente > 1.05f -> 270f
        else -> 250f
    }.coerceAtMost(alturaPanelMaxima)
    var alturaPanel by rememberSaveable(orientacionHorizontal, escalaFuente) {
        mutableFloatStateOf(alturaInicial)
    }
    var alturaApertura by rememberSaveable(orientacionHorizontal, escalaFuente) {
        mutableFloatStateOf(alturaInicial)
    }
    var alturaCalculada by rememberSaveable(orientacionHorizontal, escalaFuente) {
        mutableStateOf(false)
    }
    var inicioPanel by remember(orientacionHorizontal, escalaFuente) {
        mutableFloatStateOf(-1f)
    }
    val panelContraido = alturaPanel <= 90f && !tecladoVisible

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        Surface(
            color = Color(0xFF002B24),
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .zIndex(10f)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioCompacto))
                        .clickable { onBack() }
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Volver",
                        fontSize = EscalaTexto.etiqueta,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }

                Text(
                    text = "Escanear producto",
                    fontSize = EscalaTexto.cuerpo,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                if (tienePermisoCamara) {
                    IconButton(
                        onClick = {
                            val nuevoEstado = !isFlashActivo
                            isFlashActivo = nuevoEstado
                            cameraControlInstance?.cameraControl?.enableTorch(nuevoEstado)
                        },
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = if (isFlashActivo) Icons.Default.FlashOn else Icons.Default.FlashOff,
                            contentDescription = "Linterna",
                            tint = if (isFlashActivo) DoradoCaramelo else Color.White,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.size(40.dp))
                }
            }
        }

        if (!tecladoVisible) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .clipToBounds(),
            contentAlignment = Alignment.Center
        ) {
            if (tienePermisoCamara) {

                AndroidView(
                    modifier = Modifier
                        .fillMaxSize()
                        .clipToBounds(),
                    factory = { ctx ->
                        val previewView = PreviewView(ctx).apply {
                            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                            scaleType = PreviewView.ScaleType.FILL_CENTER
                        }
                        val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)

                        cameraProviderFuture.addListener({
                            try {
                                val cameraProvider = cameraProviderFuture.get()
                                val preview = Preview.Builder().build().also {
                                    it.setSurfaceProvider(previewView.surfaceProvider)
                                }
                                val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

                                val imageAnalysis = ImageAnalysis.Builder()
                                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                                    .build()

                                imageAnalysis.setAnalyzer(ContextCompat.getMainExecutor(ctx)) { imageProxy ->
                                    val mediaImage = imageProxy.image
                                    if (mediaImage != null && !yaEscaneado) {
                                        val inputImage = InputImage.fromMediaImage(
                                            mediaImage,
                                            imageProxy.imageInfo.rotationDegrees
                                        )
                                        barcodeScanner.process(inputImage)
                                            .addOnSuccessListener { barcodes ->
                                                val barcode = barcodes.firstOrNull()?.rawValue
                                                if (!barcode.isNullOrBlank() && !yaEscaneado) {
                                                    yaEscaneado = true
                                                    coroutineScope.launch {
                                                        val producto = contenidoViewModel.buscarProductoPorCodigo(barcode.trim())
                                                        if (producto != null) {
                                                            codigoDetectadoExitoso = producto.nombre
                                                            Toast.makeText(context, "✓ Producto identificado: ${producto.nombre}", Toast.LENGTH_SHORT).show()
                                                            onProductoDetectado(producto.id)
                                                        } else {
                                                            codigoNoRegistrado = barcode.trim()
                                                        }
                                                    }
                                                }
                                            }
                                            .addOnCompleteListener {
                                                imageProxy.close()
                                            }
                                    } else {
                                        imageProxy.close()
                                    }
                                }

                                cameraProvider.unbindAll()
                                val camera = cameraProvider.bindToLifecycle(
                                    lifecycleOwner,
                                    cameraSelector,
                                    preview,
                                    imageAnalysis
                                )
                                cameraControlInstance = camera
                            } catch (_: Exception) {

                            }
                        }, ContextCompat.getMainExecutor(ctx))

                        previewView
                    }
                )

                SuperposicionEscanerLaser(
                    laserProgress = laserPosition,
                    modifier = Modifier.size(260.dp, 190.dp)
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                        .clip(RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioComun))
                        .background(Color.Black.copy(alpha = 0.75f))
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "Apunta el visor al código de barras del producto",
                        color = Color.White,
                        fontSize = EscalaTexto.pequeno,
                        fontWeight = FontWeight.Medium
                    )
                }
            } else {

                Card(
                    modifier = Modifier
                        .fillMaxWidth(0.88f)
                        .padding(16.dp),
                    shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioPanel),
                    colors = CardDefaults.cardColors(containerColor = CremaTarjeta),
                    border = BorderStroke(1.dp, BordeLino)
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VideocamOff,
                            contentDescription = null,
                            tint = DoradoCaramelo,
                            modifier = Modifier.size(42.dp)
                        )
                        Text(
                            text = "Acceso a Cámara Desactivado",
                            fontSize = EscalaTexto.cuerpo,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                        Text(
                            text = "Habilita la cámara para escanear productos o escribe su código en el campo inferior.",
                            fontSize = EscalaTexto.detalle,
                            color = TextoSecundario,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                        Button(
                            onClick = { cameraPermissionLauncher.launch(Manifest.permission.CAMERA) },
                            shape = RoundedCornerShape(Dimensiones.radioBoton),
                            colors = ButtonDefaults.buttonColors(containerColor = VerdePino), modifier = Modifier.heightIn(min = Dimensiones.altoBotonMinimo)
                        ) {
                            Text("HABILITAR CÁMARA", fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        }

        Surface(
            color = CremaMarfil,
            shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
            modifier = Modifier.fillMaxWidth()
                .onGloballyPositioned { coordenadas ->
                    inicioPanel = coordenadas.positionInRoot().y
                }
                .then(
                    if (tecladoVisible) Modifier.weight(1f)
                    else Modifier.height(alturaPanel.coerceIn(60f, alturaPanelMaxima).dp)
                )
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .pointerInput(densidad, orientacionHorizontal) {
                            detectVerticalDragGestures { cambio, desplazamiento ->
                                cambio.consume()
                                val desplazamientoDp = with(densidad) { desplazamiento.toDp().value }
                                alturaPanel = (alturaPanel - desplazamientoDp).coerceIn(60f, alturaPanelMaxima)
                            }
                        }
                        .clickable {
                            alturaPanel = if (panelContraido) alturaApertura else 60f
                        }
                        .padding(horizontal = 16.dp, vertical = 9.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier.width(110.dp).height(5.dp)
                                .clip(RoundedCornerShape(Dimensiones.radioFiltro))
                                .background(VerdePino)
                        )
                    }
                }
                if (!panelContraido || tecladoVisible) {
            Column(
                modifier = Modifier.fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (!orientacionHorizontal) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Buscar producto por código",
                            fontSize = EscalaTexto.secundario,
                            fontWeight = FontWeight.Bold,
                            color = TextoPrincipal
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = codigoManual,
                        onValueChange = { nuevoCodigo -> codigoManual = nuevoCodigo.filter { it.isDigit() }.take(13) },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Ingresa los 13 dígitos", fontSize = EscalaTexto.detalle) },
                        trailingIcon = { IconoEstadoCampo(codigoManual, "Código de barras") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done),
                        shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioFiltro),
                        colors = cl.duoc.mastermartini.ui.design.foundations.coloresCampoFormulario(
                            bordeSinFoco = if (cl.duoc.mastermartini.ui.components.campoCumpleFormato(codigoManual, "Código de barras")) VerdePino else BordeLino
                        )
                    )

                    Button(
                        onClick = {
                            if (codigoManual.isNotBlank()) {
                                procesarCodigoEan(codigoManual)
                            }
                        },
                        shape = RoundedCornerShape(Dimensiones.radioBoton),
                        colors = ButtonDefaults.buttonColors(containerColor = VerdePino),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 13.dp), modifier = Modifier.heightIn(min = Dimensiones.altoBotonMinimo)
                    ) {
                        Text("Consultar", fontSize = EscalaTexto.detalle, fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }

                Text(
                    text = "Productos disponibles (${productosDisponibles.size}):",
                    fontSize = EscalaTexto.pequeno,
                    color = TextoSecundario
                )

                productosDisponibles.forEachIndexed { indice, producto ->
                    if (indice > 0) {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    EtiquetaProductoDisponible(
                        producto = producto,
                        onClick = { procesarCodigoEan(producto.codigoBarras) },
                        modifier = if (indice == 0) Modifier.onGloballyPositioned { coordenadas ->
                            if (!alturaCalculada && inicioPanel >= 0f && !tecladoVisible) {
                                val alturaVisible = with(densidad) {
                                    (coordenadas.positionInRoot().y + coordenadas.size.height - inicioPanel).toDp().value
                                } + 10f
                                if (alturaVisible > 80f) {
                                    val alturaAjustada = alturaVisible.coerceIn(60f, alturaPanelMaxima)
                                    alturaPanel = alturaAjustada
                                    alturaApertura = alturaAjustada
                                    alturaCalculada = true
                                }
                            }
                        } else Modifier
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
                }
            }
        }
    }

    if (codigoNoRegistrado != null) {
        AlertDialog(
            properties = cl.duoc.mastermartini.ui.components.propiedadesDialogoAdaptable(),
            modifier = cl.duoc.mastermartini.ui.components.anchoDialogoAdaptable(),
            onDismissRequest = {
                codigoNoRegistrado = null
                yaEscaneado = false
            },
            containerColor = CremaTarjeta,
            shape = RoundedCornerShape(cl.duoc.mastermartini.ui.design.foundations.Dimensiones.radioAmpliado),
            icon = {
                Icon(
                    imageVector = Icons.Default.QrCodeScanner,
                    contentDescription = "Producto no encontrado",
                    tint = VerdePino,
                    modifier = Modifier.size(32.dp)
                )
            },
            title = {
                Text(
                    text = "Producto no encontrado",
                    fontSize = EscalaTexto.subtitulo,
                    fontWeight = FontWeight.Bold,
                    fontFamily = Gotham,
                    color = VerdePinoOscuro
                )
            },
            text = {
                Text(
                    text = "El código $codigoNoRegistrado no está asociado a un producto del catálogo.",
                    fontSize = EscalaTexto.secundario,
                    color = TextoPrincipal,
                    lineHeight = EspaciadoLineasTexto.linea18
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        codigoNoRegistrado = null
                        yaEscaneado = false
                    },
                    shape = RoundedCornerShape(Dimensiones.radioBoton),
                    colors = ButtonDefaults.buttonColors(containerColor = VerdePino), modifier = Modifier.heightIn(min = Dimensiones.altoBotonMinimo)
                ) {
                    Text(
                        text = "Escanear otro producto",
                        fontSize = EscalaTexto.secundario,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        )
    }
}
