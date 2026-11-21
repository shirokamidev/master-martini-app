package cl.duoc.mastermartini.data.remote

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import java.io.IOException

class IdentificadorMongoTest {
    @Test
    fun correctaConservaIdentificadorCompleto() {
        assertEquals("507f1f77bcf86cd799439011", IdentificadorMongo.validar("507F1F77BCF86CD799439011"))
    }

    @Test
    fun incorrectaRechazaIdentificadorLocal() {
        assertThrows(IOException::class.java) { IdentificadorMongo.validar("12") }
    }

    @Test
    fun incorrectaRechazaCaracteresNoHexadecimales() {
        assertThrows(IOException::class.java) { IdentificadorMongo.validar("507f1f77bcf86cd79943901z") }
    }

    @Test
    fun correctaDistingueLosRecursosDeFavoritos() {
        assertEquals("productos", IdentificadorMongo.recursoFavorito("PRODUCTO"))
        assertEquals("recetas", IdentificadorMongo.recursoFavorito("RECETA"))
        assertEquals("contenidos", IdentificadorMongo.recursoFavorito("CURSO"))
        assertEquals("contenidos", IdentificadorMongo.recursoFavorito("VIDEO"))
    }
}
