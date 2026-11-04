package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Upsert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ContenidoTecnicoDao {
    @Query("SELECT * FROM contenido_tecnico ORDER BY id DESC")
    fun observarTodos(): Flow<List<ContenidoTecnicoEntity>>

    @Query("SELECT * FROM contenido_tecnico WHERE id = :id LIMIT 1")
    fun observarPorId(id: Int): Flow<ContenidoTecnicoEntity?>

    @Query("SELECT * FROM contenido_tecnico WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): ContenidoTecnicoEntity?

    @Query("SELECT * FROM contenido_tecnico WHERE tipo = :tipo AND LOWER(titulo) = LOWER(:titulo) LIMIT 1")
    suspend fun buscarDuplicado(tipo: String, titulo: String): ContenidoTecnicoEntity?

    @Query("SELECT COUNT(*) FROM contenido_tecnico")
    suspend fun contar(): Int

    @Upsert
    suspend fun guardar(contenido: ContenidoTecnicoEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarIniciales(contenidos: List<ContenidoTecnicoEntity>)

    @Query("SELECT COUNT(*) FROM contenido_tecnico WHERE tipo = :tipo AND LOWER(categoria) = LOWER(:nombre)")
    suspend fun contarPorCategoria(tipo: String, nombre: String): Int

    @Query("UPDATE contenido_tecnico SET categoria = :nueva WHERE tipo = :tipo AND LOWER(categoria) = LOWER(:anterior)")
    suspend fun renombrarCategoria(tipo: String, anterior: String, nueva: String)

    @Query("DELETE FROM contenido_tecnico WHERE id = :id")
    suspend fun eliminar(id: Int)
}
