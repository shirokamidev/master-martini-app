package cl.duoc.mastermartini.data.local.room.entity

import androidx.room.Entity
import androidx.room.Index

@Entity(tableName = "identificador_remoto", primaryKeys = ["recurso", "idRemoto"], indices = [Index(value = ["recurso", "idLocal"], unique = true)])
data class IdentificadorRemotoEntity(
    val recurso: String,
    val idRemoto: String,
    val idLocal: Int
)
