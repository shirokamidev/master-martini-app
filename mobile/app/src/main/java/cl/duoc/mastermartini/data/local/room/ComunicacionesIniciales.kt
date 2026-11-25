package cl.duoc.mastermartini.data.local.room

import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.NotificacionEntity
import cl.duoc.mastermartini.data.notification.TipoNotificacion

object ComunicacionesIniciales {
    suspend fun cargar(database: BaseDatosAplicacion) {
        val persona = database.usuarioDao().buscarPorEmail("matias.reyes@tallerlavina.cl")
        val empresa = database.usuarioDao().buscarPorEmail("contacto@pasteleriabellaitalia.cl")
        database.withTransaction {
            val contacts = database.consultaContactoDao()
            if (contacts.contar() == 0) {
                if (persona != null) contacts.guardar(ConsultaContactoEntity(
                    usuarioId = persona.id,
                    asunto = "Consulta sobre crema vegetal",
                    mensaje = "Quisiera conocer los formatos disponibles de Decor Up para una pastelería pequeña.",
                    fecha = 1790701620000L
                ))
                if (empresa != null) contacts.guardar(ConsultaContactoEntity(
                    usuarioId = empresa.id,
                    asunto = "Distribución para mi negocio",
                    mensaje = "Necesito información sobre puntos de venta y disponibilidad de coberturas Caravella.",
                    fecha = 1792244580000L
                ))
            }
            val notifications = database.notificacionDao()
            if (notifications.contarComunicados() == 0) {
                notifications.guardar(NotificacionEntity(
                    usuarioId = null,
                    titulo = "Nuevas preparaciones del Atelier",
                    descripcion = "Descubre las recetas y los cursos técnicos disponibles en el recetario de demostración.",
                    tipo = TipoNotificacion.NOVEDADES,
                    fecha = 1791472380000L, rutaDestino = "recetas"
                ))
                notifications.guardar(NotificacionEntity(
                    usuarioId = null,
                    titulo = "Conoce nuestras líneas profesionales",
                    descripcion = "Explora productos de chocolatería, panadería y pastelería en el catálogo Master Martini.",
                    tipo = TipoNotificacion.NOVEDADES,
                    fecha = 1793129220000L, rutaDestino = "catalogo"
                ))
            }
        }
    }
}
