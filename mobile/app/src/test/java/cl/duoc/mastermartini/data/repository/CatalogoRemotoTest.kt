package cl.duoc.mastermartini.data.repository

import cl.duoc.mastermartini.data.remote.RetrofitInstance
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.IOException

class CatalogoRemotoTest {
    @Test
    fun correctaCreaCategoriaEnElServidor() = runTest {
        MockWebServer().use { servidor ->
            servidor.enqueue(MockResponse().setResponseCode(200).setBody("[]"))
            servidor.enqueue(MockResponse().setResponseCode(201).setBody("{\"id\":\"categoria-prueba\",\"nombre\":\"Chocolates\"}"))
            val api = RetrofitInstance.crear(servidor.url("/").toString()) { "token-prueba" }

            CatalogoRemoto(api).guardarCategoria("Chocolates")

            assertEquals("GET", servidor.takeRequest().method)
            val solicitud = servidor.takeRequest()
            assertEquals("POST", solicitud.method)
            assertEquals("/api/v1/categorias-productos", solicitud.path)
            assertEquals("Bearer token-prueba", solicitud.getHeader("Authorization"))
            assertTrue(solicitud.body.readUtf8().contains("Chocolates"))
        }
    }

    @Test
    fun incorrectaDevuelveElConflictoDelServidor() = runTest {
        MockWebServer().use { servidor ->
            servidor.enqueue(MockResponse().setResponseCode(200).setBody("[]"))
            servidor.enqueue(MockResponse().setResponseCode(409).setBody("{\"error\":\"La categoría ya existe\"}"))
            val api = RetrofitInstance.crear(servidor.url("/").toString()) { "token-prueba" }
            var mensaje = ""

            try {
                CatalogoRemoto(api).guardarCategoria("Chocolates")
            } catch (error: IOException) {
                mensaje = error.message.orEmpty()
            }

            assertEquals("La categoría ya existe", mensaje)
        }
    }
}
