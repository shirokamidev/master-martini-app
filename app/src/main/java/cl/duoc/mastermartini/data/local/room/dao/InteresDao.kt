package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import cl.duoc.mastermartini.data.local.room.entity.InteresEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioInteresEntity
import kotlinx.coroutines.flow.Flow

data class UserInterestLabel(val usuarioId: Int, val nombre: String)

@Dao
interface InteresDao {
    @Query("SELECT * FROM interes")
    suspend fun obtenerTodos(): List<InteresEntity>

    @Query("INSERT OR IGNORE INTO usuario_interes (usuarioId, interesId) SELECT usuarioId, :nuevoInteresId FROM usuario_interes WHERE interesId = :anteriorInteresId")
    suspend fun transferirSeguimientos(anteriorInteresId: Int, nuevoInteresId: Int)

    @Query("DELETE FROM usuario_interes WHERE interesId = :interesId")
    suspend fun eliminarVinculosPorInteres(interesId: Int)

    @Query("UPDATE interes SET activo = 0 WHERE id = :interesId")
    suspend fun desactivarPorId(interesId: Int)

    @Query("SELECT * FROM interes WHERE activo = 1 ORDER BY nombre COLLATE NOCASE")
    fun observarDisponibles(): Flow<List<InteresEntity>>

    @Query("SELECT u.usuarioId AS usuarioId, i.nombre AS nombre FROM usuario_interes u INNER JOIN interes i ON i.id = u.interesId WHERE i.activo = 1")
    fun observarUsuariosIntereses(): Flow<List<UserInterestLabel>>

    @Query("SELECT i.nombre FROM usuario_interes u INNER JOIN interes i ON i.id = u.interesId WHERE u.usuarioId = :usuarioId AND i.activo = 1 ORDER BY i.nombre COLLATE NOCASE")
    suspend fun obtenerNombres(usuarioId: Int): List<String>

    @Query("SELECT DISTINCT ui.usuarioId FROM usuario_interes ui INNER JOIN interes i ON i.id = ui.interesId WHERE LOWER(i.nombre) = LOWER(:nombre) AND i.activo = 1")
    suspend fun obtenerUsuariosQueSiguen(nombre: String): List<Int>

    @Query("SELECT id FROM interes WHERE LOWER(nombre) = LOWER(:nombre) AND activo = 1 LIMIT 1")
    suspend fun buscarIdDisponible(nombre: String): Int?

    @Query("SELECT id FROM interes WHERE LOWER(nombre) = LOWER(:nombre) LIMIT 1")
    suspend fun buscarId(nombre: String): Int?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarInteres(interes: InteresEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarVinculo(vinculo: UsuarioInteresEntity): Long

    @Query("UPDATE interes SET activo = 1 WHERE LOWER(nombre) = LOWER(:nombre)")
    suspend fun activar(nombre: String): Int

    @Query("UPDATE interes SET activo = 0 WHERE LOWER(nombre) = LOWER(:nombre)")
    suspend fun desactivar(nombre: String): Int

    @Query("DELETE FROM usuario_interes WHERE interesId IN (SELECT id FROM interes WHERE LOWER(nombre) = LOWER(:nombre))")
    suspend fun eliminarVinculosGlobales(nombre: String): Int

    @Query("DELETE FROM usuario_interes WHERE usuarioId = :usuarioId")
    suspend fun eliminarVinculos(usuarioId: Int)

    @Transaction
    suspend fun guardarNombres(usuarioId: Int, nombres: Collection<String>) {
        if (usuarioId <= 0) return
        val limpios = nombres.map { it.trim() }.filter { it.isNotBlank() }.distinctBy { it.lowercase() }
        val relaciones = mutableListOf<UsuarioInteresEntity>()
        for (nombre in limpios) {
            val interesId = buscarIdDisponible(nombre)
            if (interesId != null) relaciones.add(UsuarioInteresEntity(usuarioId = usuarioId, interesId = interesId))
        }
        eliminarVinculos(usuarioId)
        relaciones.forEach { insertarVinculo(it) }
    }
}
