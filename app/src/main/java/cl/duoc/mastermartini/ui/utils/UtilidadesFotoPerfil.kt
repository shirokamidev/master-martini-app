package cl.duoc.mastermartini.ui.utils

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import java.io.File
import java.io.FileOutputStream


object UtilidadesFotoPerfil {
    fun guardarDesdeCamara(context: Context, usuarioId: Int, foto: Bitmap): String? {
        return try {
            val archivo = File(context.filesDir, "foto_perfil_${usuarioId}_${System.currentTimeMillis()}.jpg")
            FileOutputStream(archivo).use { salida ->
                foto.compress(Bitmap.CompressFormat.JPEG, 90, salida)
            }
            Uri.fromFile(archivo).toString()
        } catch (_: Exception) { null }
    }

    fun guardarDesdeGaleria(context: Context, usuarioId: Int, uri: Uri): String? {
        return try {
            val archivo = File(context.filesDir, "foto_perfil_${usuarioId}_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { entrada ->
                archivo.outputStream().use { salida -> entrada.copyTo(salida) }
            } ?: return null
            Uri.fromFile(archivo).toString()
        } catch (_: Exception) { null }
    }
}
