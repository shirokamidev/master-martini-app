package cl.duoc.mastermartini.data.local.room.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface UsuarioDao {

    @Query("SELECT * FROM usuario WHERE esSesionActiva = 1 LIMIT 1")
    fun obtenerUsuario(): Flow<UsuarioEntity?>

    @Query("SELECT * FROM usuario WHERE LOWER(email) = LOWER(:email) LIMIT 1")
    suspend fun buscarPorEmail(email: String): UsuarioEntity?

    @Query("SELECT * FROM usuario WHERE UPPER(COALESCE(rutNumero, '') || COALESCE(rutDv, '')) = UPPER(:rutNormalizado) LIMIT 1")
    suspend fun buscarPorRutNormalizado(rutNormalizado: String): UsuarioEntity?

    @Query("SELECT * FROM usuario WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): UsuarioEntity?

    @Upsert
    suspend fun guardarUsuario(usuario: UsuarioEntity): Long

    @Query("UPDATE usuario SET esSesionActiva = 1 WHERE id = :usuarioId")
    suspend fun activarSesion(usuarioId: Int): Int

    @Query("UPDATE usuario SET esSesionActiva = 0")
    suspend fun desactivarSesiones(): Int

    @androidx.room.Transaction
    suspend fun activarSesionUnica(usuarioId: Int): Int {
        desactivarSesiones()
        return activarSesion(usuarioId)
    }

    @Query("UPDATE usuario SET esSesionActiva = 0")
    suspend fun cerrarTodasLasSesiones(): Int

    @Query("UPDATE usuario SET esSesionActiva = 0")
    suspend fun cerrarSesion(): Int
    @Query("SELECT * FROM usuario ORDER BY id DESC")
    fun obtenerTodos(): Flow<List<UsuarioEntity>>

    @Query("DELETE FROM favorito_producto WHERE usuarioId = :id")
    suspend fun eliminarFavoritosProductos(id: Int)

    @Query("DELETE FROM favorito_receta WHERE usuarioId = :id")
    suspend fun eliminarFavoritosRecetas(id: Int)

    @Query("DELETE FROM favorito_curso WHERE usuarioId = :id")
    suspend fun eliminarFavoritosCursos(id: Int)

    @Query("DELETE FROM favorito_video WHERE usuarioId = :id")
    suspend fun eliminarFavoritosVideos(id: Int)

    suspend fun eliminarFavoritosCuenta(id: Int) {
        eliminarFavoritosProductos(id)
        eliminarFavoritosRecetas(id)
        eliminarFavoritosCursos(id)
        eliminarFavoritosVideos(id)
    }

    @Query("DELETE FROM notificacion WHERE usuarioId = :id")
    suspend fun eliminarNotificacionesCuenta(id: Int)

    @Query("DELETE FROM progreso_modulo WHERE usuarioId = :id")
    suspend fun eliminarProgresoCuenta(id: Int)

    @Query("DELETE FROM consulta_contacto WHERE usuarioId = :id")
    suspend fun eliminarConsultasCuenta(id: Int)

    @Query("DELETE FROM producto_empresa WHERE empresaId = :id")
    suspend fun eliminarProductosEmpresaCuenta(id: Int)

    @Query("DELETE FROM punto_venta WHERE empresaId = :id")
    suspend fun eliminarPuntosVentaCuenta(id: Int)

    @Query("UPDATE receta SET autorUsuarioId = NULL WHERE autorUsuarioId = :id")
    suspend fun anonimizarRecetas(id: Int)

    @Query("UPDATE contenido_tecnico SET autorUsuarioId = NULL WHERE autorUsuarioId = :id")
    suspend fun anonimizarContenidos(id: Int)

    @androidx.room.Transaction
    suspend fun eliminarCuentaCompleta(id: Int) {
        eliminarFavoritosCuenta(id)
        eliminarNotificacionesCuenta(id)
        eliminarProgresoCuenta(id)
        eliminarConsultasCuenta(id)
        eliminarProductosEmpresaCuenta(id)
        eliminarPuntosVentaCuenta(id)
        anonimizarRecetas(id)
        anonimizarContenidos(id)
        eliminar(id)
    }

    @Query("UPDATE usuario SET activa = :activa WHERE id = :id")
    suspend fun marcarActiva(id: Int, activa: Boolean)

    @Query("DELETE FROM usuario WHERE id = :id")
    suspend fun eliminar(id: Int)

    @Query("UPDATE usuario SET tamanoNegocio = :tamano WHERE id = :id")
    suspend fun guardarTamanoNegocio(id: Int, tamano: String)

}
