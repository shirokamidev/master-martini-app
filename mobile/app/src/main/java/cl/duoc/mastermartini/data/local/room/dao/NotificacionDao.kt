package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.NotificacionEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface NotificacionDao {
    @Query("""SELECT n.id, n.usuarioId, n.titulo, n.descripcion, n.tipo, n.fecha, n.rutaDestino, n.ocultaHistorialPublicacion,
        CASE WHEN n.usuarioId IS NULL THEN COALESCE(l.leida, 0) ELSE n.leida END AS leida,
        CASE WHEN n.usuarioId IS NULL THEN COALESCE(l.entregadaSistema, 0) ELSE n.entregadaSistema END AS entregadaSistema
        FROM notificacion n
        LEFT JOIN notificacion_lectura l ON l.notificacionId = n.id AND l.usuarioId = :usuarioId
        WHERE (n.usuarioId = :usuarioId OR n.usuarioId IS NULL) AND COALESCE(l.oculta, 0) = 0 AND n.ocultaHistorialPublicacion = 0 AND n.tipo != 'FAVORITOS'
        ORDER BY n.fecha DESC LIMIT 40""")
    fun observar(usuarioId: Int): Flow<List<NotificacionEntity>>

    @Query("""SELECT n.id, n.usuarioId, n.titulo, n.descripcion, n.tipo, n.fecha, n.leida, n.entregadaSistema, n.rutaDestino, n.ocultaHistorialPublicacion
        FROM notificacion n
        WHERE n.usuarioId = :usuarioId AND n.ocultaHistorialPublicacion = 0 AND n.tipo != 'FAVORITOS' AND n.leida = 0 AND n.entregadaSistema = 0 AND NOT EXISTS (SELECT 1 FROM notificacion_lectura l WHERE l.usuarioId = :usuarioId AND l.notificacionId = n.id AND l.oculta = 1)
        UNION ALL
        SELECT n.id, n.usuarioId, n.titulo, n.descripcion, n.tipo, n.fecha,
            COALESCE(l.leida, 0) AS leida, COALESCE(l.entregadaSistema, 0) AS entregadaSistema, n.rutaDestino, n.ocultaHistorialPublicacion
        FROM notificacion n
        LEFT JOIN notificacion_lectura l ON l.notificacionId = n.id AND l.usuarioId = :usuarioId
        WHERE n.usuarioId IS NULL AND n.ocultaHistorialPublicacion = 0 AND n.tipo != 'FAVORITOS' AND COALESCE(l.leida, 0) = 0 AND COALESCE(l.entregadaSistema, 0) = 0 AND COALESCE(l.oculta, 0) = 0
        ORDER BY fecha ASC, id ASC LIMIT 100""")
    suspend fun pendientesSistema(usuarioId: Int): List<NotificacionEntity>

    @Query("""SELECT COUNT(*) FROM notificacion n
        LEFT JOIN notificacion_lectura l ON l.notificacionId = n.id AND l.usuarioId = :usuarioId
        WHERE n.id = :notificacionId AND (n.usuarioId = :usuarioId OR n.usuarioId IS NULL)
          AND COALESCE(l.oculta, 0) = 0 AND n.ocultaHistorialPublicacion = 0 AND n.tipo != 'FAVORITOS'
          AND (CASE WHEN n.usuarioId IS NULL THEN COALESCE(l.leida, 0) ELSE n.leida END) = 0
          AND (CASE WHEN n.usuarioId IS NULL THEN COALESCE(l.entregadaSistema, 0) ELSE n.entregadaSistema END) = 0""")
    suspend fun siguePendiente(usuarioId: Int, notificacionId: Int): Int

    @Query("UPDATE notificacion SET entregadaSistema = 1 WHERE id = :notificacionId AND usuarioId = :usuarioId")
    suspend fun registrarEntregaPersonal(usuarioId: Int, notificacionId: Int)

    @Query("INSERT OR IGNORE INTO notificacion_lectura (usuarioId, notificacionId, leida, entregadaSistema) VALUES (:usuarioId, :notificacionId, 0, 1)")
    suspend fun registrarEntregaGeneral(usuarioId: Int, notificacionId: Int)

    @Query("UPDATE notificacion_lectura SET entregadaSistema = 1 WHERE usuarioId = :usuarioId AND notificacionId = :notificacionId")
    suspend fun actualizarEntregaGeneral(usuarioId: Int, notificacionId: Int)

    @androidx.room.Transaction
    suspend fun registrarEntregaSistema(usuarioId: Int, aviso: NotificacionEntity) {
        if (aviso.usuarioId == null) {
            registrarEntregaGeneral(usuarioId, aviso.id)
            actualizarEntregaGeneral(usuarioId, aviso.id)
        } else if (aviso.usuarioId == usuarioId) {
            registrarEntregaPersonal(usuarioId, aviso.id)
        }
    }

    @androidx.room.Transaction
    suspend fun reservarNotificaciones(usuarioId: Int, avisos: List<NotificacionEntity>): List<NotificacionEntity> {
        val reservados = mutableListOf<NotificacionEntity>()
        for (aviso in avisos) {
            if (siguePendiente(usuarioId, aviso.id) > 0) {
                registrarEntregaSistema(usuarioId, aviso)
                reservados.add(aviso)
            }
        }
        return reservados
    }

    @Query("SELECT COUNT(*) FROM notificacion WHERE tipo = 'NOVEDADES' AND usuarioId IS NULL")
    suspend fun contarComunicados(): Int

    @Query("SELECT * FROM notificacion WHERE tipo = 'NOVEDADES' AND ocultaHistorialPublicacion = 0 GROUP BY titulo, descripcion ORDER BY MAX(fecha) DESC")
    fun observarComunicados(): Flow<List<NotificacionEntity>>

    @Query("UPDATE notificacion SET ocultaHistorialPublicacion = 1 WHERE tipo = 'NOVEDADES'")
    suspend fun ocultarHistorialPublicaciones()

    @Query("UPDATE notificacion SET ocultaHistorialPublicacion = 1 WHERE tipo = 'NOVEDADES' AND titulo = :titulo AND descripcion = :descripcion")
    suspend fun ocultarPublicacion(titulo: String, descripcion: String)

    @Query("DELETE FROM notificacion WHERE id = :id")
    suspend fun eliminarRemota(id: Int)

    @androidx.room.Upsert
    suspend fun guardar(notificacion: NotificacionEntity): Long

    @Query("INSERT OR IGNORE INTO notificacion_lectura (usuarioId, notificacionId, leida) VALUES (:usuarioId, :notificacionId, 1)")
    suspend fun registrarLectura(usuarioId: Int, notificacionId: Int)

    @Query("UPDATE notificacion_lectura SET leida = 1 WHERE usuarioId = :usuarioId AND notificacionId = :notificacionId")
    suspend fun marcarLectura(usuarioId: Int, notificacionId: Int)

    @Query("UPDATE notificacion SET leida = 1 WHERE usuarioId = :usuarioId AND leida = 0")
    suspend fun marcarPersonalesComoLeidas(usuarioId: Int)

    @Query("INSERT OR IGNORE INTO notificacion_lectura (usuarioId, notificacionId, leida) SELECT :usuarioId, id, 1 FROM notificacion WHERE usuarioId IS NULL")
    suspend fun registrarLecturasGenerales(usuarioId: Int)

    @Query("UPDATE notificacion_lectura SET leida = 1 WHERE usuarioId = :usuarioId AND leida = 0")
    suspend fun marcarGeneralesComoLeidas(usuarioId: Int)

    @androidx.room.Transaction
    suspend fun marcarLeidas(usuarioId: Int) {
        marcarPersonalesComoLeidas(usuarioId)
        registrarLecturasGenerales(usuarioId)
        marcarGeneralesComoLeidas(usuarioId)
    }

    @Query("DELETE FROM notificacion WHERE id = :id AND usuarioId = :usuarioId")
    suspend fun eliminarPersonal(id: Int, usuarioId: Int)

    @Query("INSERT OR IGNORE INTO notificacion_lectura (usuarioId, notificacionId, oculta) VALUES (:usuarioId, :notificacionId, 1)")
    suspend fun registrarOculta(usuarioId: Int, notificacionId: Int)

    @Query("UPDATE notificacion_lectura SET oculta = 1 WHERE usuarioId = :usuarioId AND notificacionId = :notificacionId")
    suspend fun marcarOculta(usuarioId: Int, notificacionId: Int)

    @Query("SELECT * FROM notificacion WHERE id = :id LIMIT 1")
    suspend fun buscarNotificacion(id: Int): NotificacionEntity?

    @androidx.room.Transaction
    suspend fun ocultarParaUsuario(usuarioId: Int, id: Int) {
        if (usuarioId <= 0) return
        val aviso = buscarNotificacion(id) ?: return
        if (aviso.usuarioId == null) {
            registrarOculta(usuarioId, id)
            marcarOculta(usuarioId, id)
        } else if (aviso.usuarioId == usuarioId) {
            eliminarPersonal(id, usuarioId)
        }
    }

    @Query("INSERT OR IGNORE INTO notificacion_lectura (usuarioId, notificacionId, oculta) SELECT :usuarioId, id, 1 FROM notificacion WHERE usuarioId IS NULL")
    suspend fun registrarTodasOcultas(usuarioId: Int)

    @Query("UPDATE notificacion_lectura SET oculta = 1 WHERE usuarioId = :usuarioId AND notificacionId IN (SELECT id FROM notificacion WHERE usuarioId IS NULL)")
    suspend fun marcarTodasOcultas(usuarioId: Int)

    @Query("DELETE FROM notificacion WHERE usuarioId = :usuarioId")
    suspend fun eliminarPorUsuario(usuarioId: Int)

    @androidx.room.Transaction
    suspend fun ocultarTodasParaUsuario(usuarioId: Int) {
        if (usuarioId <= 0) return
        registrarTodasOcultas(usuarioId)
        marcarTodasOcultas(usuarioId)
        eliminarPorUsuario(usuarioId)
    }

}
