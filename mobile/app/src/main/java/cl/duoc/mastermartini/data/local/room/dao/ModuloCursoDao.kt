package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Upsert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity
import cl.duoc.mastermartini.data.local.room.entity.ProgresoModuloEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ModuloCursoDao {
    @Query("SELECT * FROM modulo_curso WHERE cursoId = :cursoId ORDER BY orden")
    fun observarModulos(cursoId: Int): Flow<List<ModuloCursoEntity>>

    @Query("SELECT * FROM progreso_modulo WHERE usuarioId = :usuarioId")
    fun observarProgreso(usuarioId: Int): Flow<List<ProgresoModuloEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarProgreso(progreso: ProgresoModuloEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarModulos(modulos: List<ModuloCursoEntity>)

    @Query("""UPDATE modulo_curso SET imagenUri = :urlNueva
        WHERE cursoId = :cursoId AND orden = :orden
        AND (imagenUri = '' OR imagenUri LIKE 'https://images.unsplash.com/photo-%?w=1200&q=85')""")
    suspend fun actualizarPortadaInicial(cursoId: Int, orden: Int, urlNueva: String): Int

    @Query("DELETE FROM progreso_modulo WHERE usuarioId = :usuarioId")
    suspend fun borrarProgresoPorUsuario(usuarioId: Int)

    @Query("SELECT COUNT(*) FROM modulo_curso WHERE cursoId = :cursoId")
    suspend fun contarModulos(cursoId: Int): Int

    @Upsert
    suspend fun guardarModulo(modulo: ModuloCursoEntity)

    @Query("DELETE FROM progreso_modulo WHERE moduloId = :moduloId")
    suspend fun borrarProgresoPorModulo(moduloId: Int)

    @Query("DELETE FROM modulo_curso WHERE id = :moduloId")
    suspend fun eliminarModulo(moduloId: Int)

    @Query("UPDATE modulo_curso SET orden = orden - 1 WHERE cursoId = :cursoId AND orden > :ordenEliminado")
    suspend fun compactarOrden(cursoId: Int, ordenEliminado: Int)

    @Query("DELETE FROM progreso_modulo WHERE moduloId IN (SELECT id FROM modulo_curso WHERE cursoId = :cursoId)")
    suspend fun borrarProgresoPorCurso(cursoId: Int)

    @Query("DELETE FROM modulo_curso WHERE cursoId = :cursoId")
    suspend fun eliminarPorCurso(cursoId: Int)
}
