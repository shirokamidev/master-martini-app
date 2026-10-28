package cl.duoc.mastermartini.data.local.room

import androidx.room.withTransaction
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.NotificacionEntity
import cl.duoc.mastermartini.data.notification.TipoNotificacion

object ComunicacionesIniciales {
    suspend fun cargarConsultaInvitada(database: BaseDatosAplicacion) {
        val administrador = database.usuarioDao().buscarPorEmail("benjamin.aliste@mastermartini.cl") ?: return
        database.withTransaction {
            val dao = database.consultaInvitadoDao()
            val codigo = "D3A0B2C4E6F819203A4B5C6D"
            if (dao.buscarPorCodigo(codigo) == null) {
                val contactoId = dao.guardarContacto(cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity(
                    primerNombre = "Camila", segundoNombre = "Isabel", primerApellido = "Contreras",
                    segundoApellido = "Mella", correo = "camila.contreras@dulcearrayan.cl", telefono = "+56968423715",
                    razonSocial = "Pastelería Dulce Arrayán SpA", codigoPostal = "7750000",
                    region = "Región Metropolitana de Santiago", comunicaciones = true
                )).toInt()
                val consultaId = dao.guardarConsulta(cl.duoc.mastermartini.data.local.room.entity.ConsultaInvitadoEntity(
                    contactoId = contactoId, asunto = "Información de productos", actividad = "Pastelería",
                    mensaje = "Buenos días. Elaboro bombones y tortas para mi emprendimiento en Ñuñoa. Quisiera conocer el formato de la cobertura Caravella Dark Disc 60% y saber dónde puedo consultar distribuidores para comprarla.",
                    fecha = 1793129220000L, estado = "Respondida", codigo = codigo
                )).toInt()
                dao.guardarRespuesta(cl.duoc.mastermartini.data.local.room.entity.RespuestaConsultaInvitadoEntity(
                    consultaId = consultaId, administradorId = administrador.id,
                    texto = "Estimada Camila, la cobertura Caravella Dark Disc 60% figura en nuestro catálogo en caja de 10 unidades de 1 kg. Puedes revisar su ficha técnica y buscar distribuidores en la sección Puntos de venta. Te recomendamos confirmar directamente con el distribuidor la disponibilidad y las condiciones de compra. Saludos cordiales.",
                    fecha = 1793133720000L
                ))
            }
        }
    }

    suspend fun cargar(database: BaseDatosAplicacion) {
        cargarConsultaInvitada(database)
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
