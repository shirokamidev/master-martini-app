package cl.duoc.mastermartini.data.remote

import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import java.io.IOException
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.Response

class AccesoRemotoKotestTest : StringSpec({
    "Correcta: devuelve la sesión entregada por la API" {
        val api = mockk<ApiService>()
        val sesion = SesionDTO("token-de-prueba", "id-prueba", "Persona", "persona@ejemplo.cl", "PERSONA")
        coEvery { api.entrar(any()) } returns Response.success(sesion)

        AccesoRemoto(api).iniciarSesion("persona@ejemplo.cl", "clave-de-prueba") shouldBe sesion
        coVerify(exactly = 1) { api.entrar(any()) }
    }

    "Incorrecta: las credenciales inválidas no generan una sesión" {
        val api = mockk<ApiService>()
        coEvery { api.entrar(any()) } returns Response.error(401, "".toResponseBody())

        AccesoRemoto(api).iniciarSesion("persona@ejemplo.cl", "clave-incorrecta") shouldBe null
    }

    "Incorrecta: la indisponibilidad no se confunde con una sesión válida" {
        val api = mockk<ApiService>()
        coEvery { api.entrar(any()) } returns Response.error(503, "".toResponseBody())

        shouldThrow<IOException> {
            AccesoRemoto(api).iniciarSesion("persona@ejemplo.cl", "clave-de-prueba")
        }
    }
})
