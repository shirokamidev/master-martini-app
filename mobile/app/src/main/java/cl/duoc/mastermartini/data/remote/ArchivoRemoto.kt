package cl.duoc.mastermartini.data.remote

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import android.webkit.MimeTypeMap
import cl.duoc.mastermartini.BuildConfig
import java.io.ByteArrayOutputStream
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody

class ArchivoRemoto(
    private val context: Context,
    private val api: ApiService = RetrofitInstance.api
) {
    suspend fun publicar(ruta: String): String = withContext(Dispatchers.IO) {
        val direccion = relativa(ruta)
        if (direccion.isBlank() || direccion.startsWith("/api/v1/archivos/") ||
            direccion.startsWith("https://") || direccion.startsWith("http://")) {
            return@withContext direccion
        }
        val uri = if (File(direccion).isAbsolute) Uri.fromFile(File(direccion)) else Uri.parse(direccion)
        val nombre = nombreArchivo(uri)
        val extension = nombre.substringAfterLast('.', "").lowercase()
        val tipoDeclarado = context.contentResolver.getType(uri)
        val tipo = if (tipoDeclarado.isNullOrBlank() || tipoDeclarado == "application/octet-stream") {
            tipoPorExtension(extension)
                ?: throw ErrorServicio("No se pudo identificar el formato del archivo seleccionado.")
        } else {
            tipoDeclarado
        }
        if (tipo.lowercase() !in formatosPermitidos) {
            throw ErrorServicio("Selecciona una imagen JPG, PNG, GIF o WebP, o un video compatible.")
        }
        val datos = context.contentResolver.openInputStream(uri)?.use { entrada ->
            val salida = ByteArrayOutputStream()
            val buffer = ByteArray(8192)
            var leidos = entrada.read(buffer)
            while (leidos != -1) {
                if (salida.size() + leidos > 19 * 1024 * 1024) {
                    throw ErrorServicio("El archivo no debe superar los 19 MB.")
                }
                salida.write(buffer, 0, leidos)
                leidos = entrada.read(buffer)
            }
            salida.toByteArray()
        } ?: throw ErrorServicio("No se pudo abrir el archivo seleccionado.")
        if (datos.isEmpty()) throw ErrorServicio("El archivo está vacío.")
        val sufijo = MimeTypeMap.getSingleton().getExtensionFromMimeType(tipo) ?: "bin"
        val nombreEnvio = if (nombre.isBlank() || extension.isBlank()) "archivo.$sufijo" else nombre
        val parte = MultipartBody.Part.createFormData("archivo", nombreEnvio, datos.toRequestBody(tipo.toMediaType()))
        val respuesta = api.subirArchivo(parte)
        if (!respuesta.isSuccessful) throw ErrorServicio(respuesta.mensajeError("No se pudo subir el archivo."))
        val url = respuesta.body()?.url ?: throw ErrorServicio("El servidor no devolvió la dirección del archivo.")
        if (!url.startsWith("/api/v1/archivos/")) throw ErrorServicio("La dirección del archivo no es válida.")
        url
    }

    private fun nombreArchivo(uri: Uri): String {
        if (uri.scheme == "content") {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    return cursor.getString(0).orEmpty()
                }
            }
        }
        return uri.lastPathSegment.orEmpty()
    }

    companion object {
        private val formatosPermitidos = setOf(
            "image/jpeg", "image/png", "image/gif", "image/webp",
            "video/mp4", "video/quicktime", "video/x-matroska", "video/webm",
            "video/3gpp", "video/3gpp2", "video/x-msvideo", "video/mpeg", "video/mp2t"
        )

        internal fun tipoPorExtension(extension: String): String? {
            return when (extension.lowercase()) {
                "mp4", "m4v" -> "video/mp4"
                "mov", "qt" -> "video/quicktime"
                "mkv" -> "video/x-matroska"
                "webm" -> "video/webm"
                "3gp" -> "video/3gpp"
                "3g2" -> "video/3gpp2"
                "avi" -> "video/x-msvideo"
                "mpg", "mpeg" -> "video/mpeg"
                "ts", "mts", "m2ts" -> "video/mp2t"
                else -> MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension.lowercase())
            }
        }

        fun relativa(ruta: String): String {
            val base = BuildConfig.MARTINI_API_URL.trimEnd('/')
            return if (ruta.startsWith("$base/api/v1/archivos/")) ruta.removePrefix(base) else ruta
        }

        fun publica(ruta: String): String {
            return if (ruta.startsWith("/api/v1/archivos/")) BuildConfig.MARTINI_API_URL.trimEnd('/') + ruta else ruta
        }
    }
}
