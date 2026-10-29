package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Upsert
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Transaction
import cl.duoc.mastermartini.data.local.room.entity.FavoritoProductoEntity
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface ProductoDao {
    @Query("SELECT COUNT(*) FROM producto WHERE linea = :linea")
    suspend fun contarPorLinea(linea: String): Int

    @Query("SELECT * FROM producto")
    suspend fun obtenerTodosUnaVez(): List<cl.duoc.mastermartini.data.local.room.entity.ProductoEntity>
    @Query("UPDATE producto SET linea = :nuevaLinea WHERE linea = :lineaAnterior")
    suspend fun renombrarLinea(lineaAnterior: String, nuevaLinea: String)


    @Query("SELECT * FROM producto")
    fun obtenerTodos(): Flow<List<ProductoEntity>>

    @Query("SELECT p.* FROM producto p INNER JOIN favorito_producto f ON p.id = f.productoId INNER JOIN usuario u ON u.id = f.usuarioId WHERE u.esSesionActiva = 1")
    fun obtenerFavoritos(): Flow<List<ProductoEntity>>

    @Query("SELECT * FROM producto WHERE linea = :linea")
    fun obtenerPorLinea(linea: String): Flow<List<ProductoEntity>>

    @Query("SELECT * FROM producto WHERE id = :id")
    suspend fun obtenerPorId(id: Int): ProductoEntity?

    @Query("SELECT * FROM producto WHERE sku = :sku LIMIT 1")
    suspend fun buscarPorSku(sku: String): ProductoEntity?

    @Query("SELECT * FROM producto WHERE codigoBarras = :codigo")
    suspend fun buscarPorCodigoBarras(codigo: String): ProductoEntity?

    @Query("SELECT id FROM usuario WHERE esSesionActiva = 1 LIMIT 1")
    suspend fun usuarioActivoId(): Int?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun agregarFavorito(favorito: FavoritoProductoEntity): Long

    @Query("DELETE FROM favorito_producto WHERE usuarioId = :usuarioId AND productoId = :productoId")
    suspend fun quitarFavorito(usuarioId: Int, productoId: Int): Int

    @Transaction
    suspend fun actualizarFavorito(id: Int, esFavorito: Boolean): Int {
        val usuarioId = usuarioActivoId() ?: return 0
        if (esFavorito) {
            return if (agregarFavorito(FavoritoProductoEntity(usuarioId = usuarioId, productoId = id)) > 0) 1 else 0
        }
        return quitarFavorito(usuarioId, id)
    }


    @Query("SELECT COUNT(*) FROM producto")
    suspend fun contar(): Int

    @Upsert
    suspend fun insertarTodos(productos: List<ProductoEntity>): List<Long>
    @Upsert
    suspend fun guardar(producto: ProductoEntity): Long

    @Query("DELETE FROM producto WHERE id = :id")
    suspend fun eliminar(id: Int)
}
