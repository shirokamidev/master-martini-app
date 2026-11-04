package cl.duoc.mastermartini.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.changedToDownIgnoreConsumed
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.layout.positionInWindow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import cl.duoc.mastermartini.ui.design.atoms.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import cl.duoc.mastermartini.presentation.contenido.ContenidoViewModel
import cl.duoc.mastermartini.ui.theme.CremaMarfil
import cl.duoc.mastermartini.ui.design.foundations.Dimensiones
import cl.duoc.mastermartini.ui.theme.VerdePino
import cl.duoc.mastermartini.ui.utils.UtilidadesFotoPerfil

class ProfilePhotoEditState {
    var isEditing by mutableStateOf(false)
    var photoBounds: Rect = Rect.Zero
    var containerOrigin: Offset = Offset.Zero
}

fun Modifier.dismissProfilePhotoEditOnOutsideTouch(state: ProfilePhotoEditState): Modifier = this
    .onGloballyPositioned { state.containerOrigin = it.positionInWindow() }
    .pointerInput(state) {
        awaitPointerEventScope {
            while (true) {
                val event = awaitPointerEvent(PointerEventPass.Initial)
                val pointer = event.changes.firstOrNull { it.changedToDownIgnoreConsumed() }
                if (pointer != null && state.isEditing) {
                    val position = pointer.position + state.containerOrigin
                    if (!state.photoBounds.contains(position)) state.isEditing = false
                }
            }
        }
    }

@Composable
fun EditorFotoPerfil(
    usuarioId: Int,
    contenidoViewModel: ContenidoViewModel,
    editState: ProfilePhotoEditState? = null
) {
    val context = LocalContext.current
    val foto by contenidoViewModel.fotoPerfil(usuarioId).collectAsState(initial = "")
    var mostrarDialogo by remember(usuarioId) { mutableStateOf(false) }
    var procesando by remember(usuarioId) { mutableStateOf(false) }
    var errorFoto by remember(usuarioId) { mutableStateOf("") }
    fun guardarFoto(ruta: String) {
        if (procesando) return
        procesando = true
        errorFoto = ""
        contenidoViewModel.guardarFotoPerfil(usuarioId, ruta) { resultado ->
            errorFoto = resultado
            procesando = false
        }
    }
    val localSelection = remember(usuarioId) { ProfilePhotoEditState() }
    val selection = editState ?: localSelection

    val camara = rememberLauncherForActivityResult(ActivityResultContracts.TakePicturePreview()) { imagen ->
        if (imagen != null) {
            val ruta = UtilidadesFotoPerfil.guardarDesdeCamara(context, usuarioId, imagen)
            if (ruta != null) guardarFoto(ruta) else errorFoto = "No se pudo leer la foto seleccionada."
        }
    }
    val permiso = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { concedido ->
        if (concedido) camara.launch(null)
        else Toast.makeText(context, "Autoriza el uso de la cámara.", Toast.LENGTH_SHORT).show()
    }
    val galeria = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { imagen ->
        if (imagen != null) {
            val ruta = UtilidadesFotoPerfil.guardarDesdeGaleria(context, usuarioId, imagen)
            if (ruta != null) guardarFoto(ruta) else errorFoto = "No se pudo leer la foto seleccionada."
        }
    }
    val abrirCamara = {
        val autorizado = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        if (autorizado) camara.launch(null) else permiso.launch(Manifest.permission.CAMERA)
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            modifier = Modifier.size(112.dp)
                .onGloballyPositioned { selection.photoBounds = it.boundsInWindow() }
                .clip(CircleShape)
                .clickable(enabled = !procesando) {
                    if (selection.isEditing) mostrarDialogo = true else selection.isEditing = true
                },
            contentAlignment = Alignment.Center
        ) {
            if (procesando) {
                Box(modifier = Modifier.size(112.dp).background(VerdePino), contentAlignment = Alignment.Center) {
                    IndicadorOperacion()
                }
            } else if (selection.isEditing) {
                Box(modifier = Modifier.size(112.dp).background(VerdePino), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar foto de perfil", tint = Color.White, modifier = Modifier.size(56.dp))
                }
            } else if (foto.isNotBlank()) {
                ImagenEnCarga(
                    model = foto,
                    contentDescription = "Foto de perfil. Toca para editar",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(112.dp).clip(CircleShape)
                )
            } else {
                Box(modifier = Modifier.size(112.dp).background(VerdePino), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Person, contentDescription = "Foto de perfil sin configurar", tint = Color.White, modifier = Modifier.size(70.dp))
                }
            }
        }
        Text("Foto de perfil (Opcional)")
        if (errorFoto.isNotBlank() && !mostrarDialogo) MensajeFormulario(errorFoto, correcto = false)
    }

    if (mostrarDialogo) {
        Dialog(onDismissRequest = { mostrarDialogo = false; selection.isEditing = false }, properties = propiedadesDialogoAdaptable()) {
            Surface(
                modifier = anchoDialogoAdaptable(Modifier.fillMaxWidth()),
                color = CremaMarfil,
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .heightIn(max = (LocalConfiguration.current.screenHeightDp * 0.83f).dp)
                        .verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Foto de mi perfil", color = VerdePino, fontWeight = FontWeight.Bold)
                    if (foto.isNotBlank()) {
                        ImagenEnCarga(
                            model = foto,
                            contentDescription = "Vista previa de mi foto",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxWidth()
                                .height((LocalConfiguration.current.screenHeightDp * 0.35f).dp)
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxWidth().height(170.dp).clip(RoundedCornerShape(12.dp))
                                .background(VerdePino), contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.Person, contentDescription = "Sin foto", tint = Color.White, modifier = Modifier.size(96.dp))
                        }
                    }
                    if (errorFoto.isNotBlank()) MensajeFormulario(errorFoto, correcto = false)
                    if (procesando) {
                        Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(disabledContainerColor = VerdePino)) {
                            TextoBotonOperacion("Actualizando foto", true)
                        }
                    } else {
                    BotonPerfil("Cámara", onClick = abrirCamara, modifier = Modifier.fillMaxWidth())
                    BotonPerfil("Galería", onClick = { galeria.launch("image/*") }, modifier = Modifier.fillMaxWidth())
                    if (foto.isNotBlank()) {
                        BotonPerfil("Quitar foto", onClick = {
                            guardarFoto("")
                        }, modifier = Modifier.fillMaxWidth())
                    }
                    }
                    Button(
                        enabled = !procesando,
                        onClick = { mostrarDialogo = false; selection.isEditing = false },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = VerdePino),
                        shape = RoundedCornerShape(Dimensiones.radioBoton)
                    ) { Text("Cerrar", color = Color.White) }
                }
            }
        }
    }
}
