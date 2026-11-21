package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.RetrofitInstance
import com.google.gson.JsonObject
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class RecursosRemotosTest {
    @Test
    fun correctaActualizaConElIdentificadorMongo() = runTest {
        MockWebServer().use { servidor ->
            val id = "507f1f77bcf86cd799439011"
            servidor.enqueue(MockResponse().setResponseCode(200).setBody("{\"id\":\"$id\"}"))
            val api = RetrofitInstance.crear(servidor.url("/").toString()) { "token-prueba" }
            val datos = JsonObject().apply { addProperty("completado", true) }
            val resultado = RecursosRemotos(api).guardar("progreso-modulos", datos, id)
            val solicitud = servidor.takeRequest()
            assertEquals(id, resultado.idMongo())
            assertEquals("PUT", solicitud.method)
            assertEquals("/api/v1/progreso-modulos/$id", solicitud.path)
            assertEquals("Bearer token-prueba", solicitud.getHeader("Authorization"))
        }
    }

    @Test
    fun incorrectaNoAceptaIdentificadorRoomEnLaRuta() = runTest {
        MockWebServer().use { servidor ->
            val api = RetrofitInstance.crear(servidor.url("/").toString()) { null }
            var rechazada = false
            try {
                RecursosRemotos(api).eliminar("productos", "1")
            } catch (error: java.io.IOException) {
                rechazada = true
            }
            assertTrue(rechazada)
            assertEquals(0, servidor.requestCount)
        }
    }
}
