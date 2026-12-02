package cl.duoc.mastermartini.presentation.gestion

import cl.duoc.mastermartini.domain.model.MENSAJE_CAMPOS_PENDIENTES
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class EstadoOperacionesGestionTest {
    @Test
    fun mantieneLaCargaHastaQueFinalizaLaOperacion() = runTest {
        val permiso = CompletableDeferred<Unit>()
        val trabajo = lanzarOperacionGestion(TipoOperacionGestion.GUARDAR, alError = { throw it }) {
            permiso.await()
        }
        assertEquals(listOf(TipoOperacionGestion.GUARDAR), EstadoOperacionesGestion.operaciones.value)
        permiso.complete(Unit)
        trabajo.join()
        assertTrue(EstadoOperacionesGestion.operaciones.value.isEmpty())
    }

    @Test
    fun liberaLaCargaCuandoFallaUnaOperacion() = runTest {
        var mensaje = ""
        val trabajo = lanzarOperacionGestion(TipoOperacionGestion.ELIMINAR, alError = { mensaje = it.message.orEmpty() }) {
            throw IllegalStateException("El registro ya no está disponible.")
        }
        trabajo.join()
        assertEquals("El registro ya no está disponible.", mensaje)
        assertTrue(EstadoOperacionesGestion.operaciones.value.isEmpty())
    }

    @Test
    fun distingueErroresDeCamposYErroresDelServidor() {
        val errorRemoto = "La categoría seleccionada ya no está disponible."
        assertEquals(errorRemoto, mensajeFormularioGestion(false, errorRemoto))
        assertEquals(MENSAJE_CAMPOS_PENDIENTES, mensajeFormularioGestion(true, errorRemoto))
        assertEquals("", mensajeFormularioGestion(false, "Contenido creado correctamente."))
        assertEquals("", mensajeFormularioGestion(false, MENSAJE_CAMPOS_PENDIENTES))
        assertEquals("", mensajeFormularioGestion(false, "Revisa los campos señalados."))
    }
}
