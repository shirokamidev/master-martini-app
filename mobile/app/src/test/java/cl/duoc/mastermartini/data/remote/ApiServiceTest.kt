package cl.duoc.mastermartini.data.remote

import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class ApiServiceTest {
    @Test
    fun servicioDesconectadoNoDevuelveDatosLocales() = runTest {
        MockWebServer().use { servidor ->
            servidor.enqueue(MockResponse().setResponseCode(503).setBody("{\"error\":\"Servicio no disponible\"}"))
            val conexion = RetrofitInstance.crear(servidor.url("/").toString()) { null }
            val respuesta = conexion.listar("recetas")

            assertEquals(503, respuesta.code())
            assertNull(respuesta.body())
        }
    }

    @Test
    fun adjuntaElJwtEnLaCabeceraDeLasSolicitudes() = runTest {
        MockWebServer().use { servidor ->
            servidor.enqueue(MockResponse().setResponseCode(200).setBody("[]"))
            val conexion = RetrofitInstance.crear(servidor.url("/").toString()) { "token-de-prueba" }

            val respuesta = conexion.listar("recetas")
            val solicitud = servidor.takeRequest()

            assertEquals(200, respuesta.code())
            assertEquals("Bearer token-de-prueba", solicitud.getHeader("Authorization"))
            assertEquals("/api/v1/recetas", solicitud.path)
        }
    }

    @Test
    fun permiteConsultarRecursosPublicosSinJwt() = runTest {
        MockWebServer().use { servidor ->
            servidor.enqueue(MockResponse().setResponseCode(200).setBody("[]"))
            val conexion = RetrofitInstance.crear(servidor.url("/").toString()) { null }

            val respuesta = conexion.listar("productos")
            val solicitud = servidor.takeRequest()

            assertEquals(200, respuesta.code())
            assertNull(solicitud.getHeader("Authorization"))
        }
    }

    @Test
    fun muestraElMensajeDelServidorCuandoLosDatosSonInvalidos() = runTest {
        MockWebServer().use { servidor ->
            servidor.enqueue(MockResponse().setResponseCode(422).setBody("{\"error\":\"Falta el nombre\"}"))
            val conexion = RetrofitInstance.crear(servidor.url("/").toString()) { null }
            val respuesta = conexion.crear("productos", com.google.gson.JsonObject())

            assertEquals(422, respuesta.code())
            assertEquals("Falta el nombre", respuesta.mensajeError("Datos inválidos"))
        }
    }

    @Test
    fun iniciaSesionEnLaRutaDeAccesosSinEnviarUnTokenAnterior() = runTest {
        MockWebServer().use { servidor ->
            servidor.enqueue(MockResponse().setResponseCode(401).setBody("{\"error\":\"Credenciales incorrectas\"}"))
            val conexion = RetrofitInstance.crear(servidor.url("/").toString()) { "token-anterior" }

            val respuesta = conexion.entrar(LoginDTO("persona@ejemplo.cl", "claveincorrecta"))
            val solicitud = servidor.takeRequest()

            assertEquals(401, respuesta.code())
            assertEquals("POST", solicitud.method)
            assertEquals("/api/v1/accesos/login", solicitud.path)
            assertNull(solicitud.getHeader("Authorization"))
        }
    }
}
