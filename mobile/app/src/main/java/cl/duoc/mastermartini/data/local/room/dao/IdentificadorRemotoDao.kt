package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.IdentificadorRemotoEntity

@Dao
interface IdentificadorRemotoDao {
    @Query("SELECT * FROM identificador_remoto WHERE recurso = :recurso AND idRemoto = :idRemoto")
    suspend fun buscarRemoto(recurso: String, idRemoto: String): IdentificadorRemotoEntity?

    @Query("SELECT * FROM identificador_remoto WHERE recurso = :recurso AND idLocal = :idLocal")
    suspend fun buscarLocal(recurso: String, idLocal: Int): IdentificadorRemotoEntity?

    @Query("SELECT * FROM identificador_remoto WHERE recurso = :recurso")
    suspend fun listar(recurso: String): List<IdentificadorRemotoEntity>

    @Insert
    suspend fun guardar(identificador: IdentificadorRemotoEntity)

    @Query("DELETE FROM identificador_remoto WHERE recurso = :recurso AND idRemoto = :idRemoto")
    suspend fun eliminar(recurso: String, idRemoto: String)
}
