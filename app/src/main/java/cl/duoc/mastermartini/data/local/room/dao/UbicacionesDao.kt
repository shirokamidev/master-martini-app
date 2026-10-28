package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import cl.duoc.mastermartini.data.local.room.entity.ComunaEntity
import cl.duoc.mastermartini.data.local.room.entity.RegionEntity

@Dao
interface UbicacionesDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun guardarRegiones(regiones: List<RegionEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun guardarComunas(comunas: List<ComunaEntity>)

    @Query("SELECT COUNT(*) FROM region")
    suspend fun contarRegiones(): Int

    @Query("SELECT COUNT(*) FROM comuna")
    suspend fun contarComunas(): Int

    @Query("SELECT * FROM comuna WHERE regionId = :regionId ORDER BY nombre")
    suspend fun comunasPorRegion(regionId: Int): List<ComunaEntity>
}
