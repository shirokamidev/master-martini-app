package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import cl.duoc.mastermartini.data.local.room.entity.ValoracionRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ValoracionContenidoDao {
    @Query("""
        SELECT id, 'RECETA' AS tipo, recetaId AS contenidoId, usuarioId, puntuacion FROM valoracion_receta
        UNION ALL
        SELECT v.id, c.tipo, v.contenidoTecnicoId AS contenidoId, v.usuarioId, v.puntuacion
        FROM valoracion_contenido_tecnico v INNER JOIN contenido_tecnico c ON c.id = v.contenidoTecnicoId
    """)
    fun observarTodas(): Flow<List<ValoracionContenidoEntity>>

    @Query("UPDATE valoracion_receta SET puntuacion = :puntuacion WHERE recetaId = :contenidoId AND usuarioId = :usuarioId")
    suspend fun actualizarReceta(contenidoId: Int, usuarioId: Int, puntuacion: Int): Int

    @Query("UPDATE valoracion_contenido_tecnico SET puntuacion = :puntuacion WHERE contenidoTecnicoId = :contenidoId AND usuarioId = :usuarioId")
    suspend fun actualizarContenido(contenidoId: Int, usuarioId: Int, puntuacion: Int): Int

    @Query("SELECT tipo FROM contenido_tecnico WHERE id = :id LIMIT 1")
    suspend fun tipoContenido(id: Int): String?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarReceta(valoracion: ValoracionRecetaEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarContenido(valoracion: ValoracionContenidoTecnicoEntity): Long

    @Transaction
    suspend fun guardar(valoracion: ValoracionContenidoEntity) {
        if (valoracion.usuarioId <= 0 || valoracion.contenidoId <= 0) return
        if (valoracion.tipo == "RECETA") {
            if (valoracion.puntuacion !in 1..5) return
            if (actualizarReceta(valoracion.contenidoId, valoracion.usuarioId, valoracion.puntuacion) == 0) {
                insertarReceta(ValoracionRecetaEntity(usuarioId = valoracion.usuarioId, recetaId = valoracion.contenidoId, puntuacion = valoracion.puntuacion))
            }
            return
        }
        if (valoracion.tipo !in listOf("VIDEO", "CURSO") || tipoContenido(valoracion.contenidoId) != valoracion.tipo) return
        if (valoracion.tipo == "VIDEO" && valoracion.puntuacion !in listOf(-1, 1)) return
        if (valoracion.tipo == "CURSO" && valoracion.puntuacion !in 1..5) return
        if (actualizarContenido(valoracion.contenidoId, valoracion.usuarioId, valoracion.puntuacion) == 0) {
            insertarContenido(ValoracionContenidoTecnicoEntity(usuarioId = valoracion.usuarioId, contenidoTecnicoId = valoracion.contenidoId, puntuacion = valoracion.puntuacion))
        }
    }

    @Query("DELETE FROM valoracion_receta WHERE usuarioId = :usuarioId")
    suspend fun quitarRecetasPorUsuario(usuarioId: Int)

    @Query("DELETE FROM valoracion_contenido_tecnico WHERE usuarioId = :usuarioId")
    suspend fun quitarContenidosPorUsuario(usuarioId: Int)

    @Query("DELETE FROM valoracion_receta WHERE recetaId = :contenidoId AND usuarioId = :usuarioId")
    suspend fun quitarReceta(contenidoId: Int, usuarioId: Int)

    @Query("DELETE FROM valoracion_contenido_tecnico WHERE contenidoTecnicoId = :contenidoId AND usuarioId = :usuarioId")
    suspend fun quitarContenido(contenidoId: Int, usuarioId: Int)

    @Transaction
    suspend fun quitar(tipo: String, contenidoId: Int, usuarioId: Int) {
        if (tipo == "RECETA") quitarReceta(contenidoId, usuarioId)
        if (tipo == "CURSO" || tipo == "VIDEO") {
            if (tipoContenido(contenidoId) == tipo) quitarContenido(contenidoId, usuarioId)
        }
    }
}
