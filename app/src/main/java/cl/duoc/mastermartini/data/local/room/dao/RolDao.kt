package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.RolEntity

@Dao
interface RolDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertar(roles: List<RolEntity>)

    @Query("SELECT * FROM rol ORDER BY id")
    suspend fun obtenerTodos(): List<RolEntity>
}
