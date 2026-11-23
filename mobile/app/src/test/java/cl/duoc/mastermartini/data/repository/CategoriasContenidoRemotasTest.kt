package cl.duoc.mastermartini.data.repository

import com.google.gson.JsonObject
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class CategoriasContenidoRemotasTest {
    private fun categoria(id: String, nombre: String, tipo: String? = null): JsonObject {
        return JsonObject().apply {
            addProperty("id", id)
            addProperty("nombre", nombre)
            if (tipo != null) {
                addProperty("tipo", tipo)
            }
        }
    }

    @Test
    fun aceptaCategoriaInicialCompartidaParaCursosYVideos() {
        val compartida = categoria("1", "Chocolatería")
        assertEquals(compartida, resolverCategoriaContenido(listOf(compartida), "Chocolatería", "VIDEO"))
        assertEquals(compartida, resolverCategoriaContenido(listOf(compartida), "Chocolatería", "CURSO"))
    }

    @Test
    fun priorizaLaCategoriaDelTipoSeleccionado() {
        val compartida = categoria("1", "Bollería")
        val video = categoria("2", "Bollería", "VIDEO")
        val curso = categoria("3", "Bollería", "CURSO")
        assertEquals(video, resolverCategoriaContenido(listOf(compartida, curso, video), " bollería ", "VIDEO"))
        assertEquals(curso, resolverCategoriaContenido(listOf(compartida, curso, video), "Bollería", "CURSO"))
    }

    @Test
    fun noSeleccionaCategoriaExclusivaDelOtroTipo() {
        val curso = categoria("3", "Pastelería", "CURSO")
        assertNull(resolverCategoriaContenido(listOf(curso), "Pastelería", "VIDEO"))
    }
}
