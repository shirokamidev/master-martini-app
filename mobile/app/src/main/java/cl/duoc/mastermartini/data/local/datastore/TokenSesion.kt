package cl.duoc.mastermartini.data.local.datastore

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

object TokenSesion {
    private const val ALIAS = "mastermartini_sesion"

    private fun clave(): SecretKey {
        val almacen = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        val existente = almacen.getKey(ALIAS, null) as? SecretKey
        if (existente != null) return existente
        val generador = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        generador.init(KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build())
        return generador.generateKey()
    }

    private fun archivo(context: Context) = java.io.File(context.noBackupFilesDir, "sesion.jwt")

    fun guardar(context: Context, token: String?) {
        val destino = archivo(context)
        if (token.isNullOrBlank()) {
            destino.delete()
            return
        }
        val cifrado = Cipher.getInstance("AES/GCM/NoPadding")
        cifrado.init(Cipher.ENCRYPT_MODE, clave())
        val iv = Base64.encodeToString(cifrado.iv, Base64.NO_WRAP)
        val datos = Base64.encodeToString(cifrado.doFinal(token.toByteArray(Charsets.UTF_8)), Base64.NO_WRAP)
        val temporal = java.io.File(context.noBackupFilesDir, "sesion.jwt.tmp")
        temporal.writeText("$iv:$datos")
        if (!temporal.renameTo(destino)) {
            temporal.delete()
            throw java.io.IOException("No se pudo conservar la sesión.")
        }
    }

    fun recuperar(context: Context): String? {
        return try {
            val partes = archivo(context).readText().split(":")
            val cifrado = Cipher.getInstance("AES/GCM/NoPadding")
            cifrado.init(Cipher.DECRYPT_MODE, clave(), GCMParameterSpec(128, Base64.decode(partes[0], Base64.NO_WRAP)))
            val token = String(cifrado.doFinal(Base64.decode(partes[1], Base64.NO_WRAP)), Charsets.UTF_8)
            if (vigente(token)) token else null
        } catch (error: Exception) {
            null
        }
    }

    fun vigente(token: String): Boolean {
        return try {
            val datos = String(Base64.decode(token.split('.')[1], Base64.URL_SAFE or Base64.NO_WRAP), Charsets.UTF_8)
            val expiracion = org.json.JSONObject(datos).getLong("exp")
            System.currentTimeMillis() / 1000 < expiracion
        } catch (error: Exception) {
            false
        }
    }
}
