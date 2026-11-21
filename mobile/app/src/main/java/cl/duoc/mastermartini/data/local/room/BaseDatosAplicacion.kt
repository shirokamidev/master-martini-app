package cl.duoc.mastermartini.data.local.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import cl.duoc.mastermartini.data.local.room.dao.IdentificadorRemotoDao
import cl.duoc.mastermartini.data.local.room.entity.IdentificadorRemotoEntity
import cl.duoc.mastermartini.data.local.room.dao.CategoriaContenidoDao
import cl.duoc.mastermartini.data.local.room.dao.CategoriaProductoDao
import cl.duoc.mastermartini.data.local.room.dao.CategoriaRecetaDao
import cl.duoc.mastermartini.data.local.room.dao.ConsultaContactoDao
import cl.duoc.mastermartini.data.local.room.dao.ConsultaInvitadoDao
import cl.duoc.mastermartini.data.local.room.dao.ContenidoTecnicoDao
import cl.duoc.mastermartini.data.local.room.dao.FavoritoDao
import cl.duoc.mastermartini.data.local.room.dao.ModuloCursoDao
import cl.duoc.mastermartini.data.local.room.dao.InteresDao
import cl.duoc.mastermartini.data.local.room.dao.NotificacionDao
import cl.duoc.mastermartini.data.local.room.dao.ProductoDao
import cl.duoc.mastermartini.data.local.room.dao.ProductoEmpresaDao
import cl.duoc.mastermartini.data.local.room.dao.PuntoVentaDao
import cl.duoc.mastermartini.data.local.room.dao.RecetaDao
import cl.duoc.mastermartini.data.local.room.dao.RolDao
import cl.duoc.mastermartini.data.local.room.dao.SuscripcionDao
import cl.duoc.mastermartini.data.local.room.dao.UsuarioDao
import cl.duoc.mastermartini.data.local.room.dao.UbicacionesDao
import cl.duoc.mastermartini.data.local.room.dao.ValoracionContenidoDao
import cl.duoc.mastermartini.data.local.room.dao.ValoracionProductoDao
import cl.duoc.mastermartini.data.local.room.entity.FavoritoProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoCursoEntity
import cl.duoc.mastermartini.data.local.room.entity.FavoritoVideoEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.CategoriaContenidoEntity
import cl.duoc.mastermartini.data.local.room.entity.CategoriaProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.CategoriaRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.ComunaEntity
import cl.duoc.mastermartini.data.local.room.entity.RegionEntity
import cl.duoc.mastermartini.data.local.room.entity.RolEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaContactoEntity
import cl.duoc.mastermartini.data.local.room.entity.ContactoInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.RespuestaConsultaInvitadoEntity
import cl.duoc.mastermartini.data.local.room.entity.ConsultaMensajeEntity
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity
import cl.duoc.mastermartini.data.local.room.entity.InteresEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioInteresEntity
import cl.duoc.mastermartini.data.local.room.entity.NotificacionEntity
import cl.duoc.mastermartini.data.local.room.entity.NotificacionLecturaEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEmpresaEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.ProgresoModuloEntity
import cl.duoc.mastermartini.data.local.room.entity.PuntoVentaEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.SuscripcionEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionProductoEntity


@Database(
    entities = [
        RegionEntity::class,
        ComunaEntity::class,
        RolEntity::class,
        UsuarioEntity::class,
        InteresEntity::class,
        UsuarioInteresEntity::class,
        ProductoEntity::class,
        RecetaEntity::class,
        FavoritoProductoEntity::class,
        FavoritoRecetaEntity::class,
        FavoritoCursoEntity::class,
        FavoritoVideoEntity::class,
        PuntoVentaEntity::class,
        ProductoEmpresaEntity::class,
        NotificacionEntity::class,
        NotificacionLecturaEntity::class,
        CategoriaRecetaEntity::class,
        ContenidoTecnicoEntity::class,
        ModuloCursoEntity::class,
        ProgresoModuloEntity::class,
        ConsultaContactoEntity::class,
        ConsultaMensajeEntity::class,
        ContactoInvitadoEntity::class,
        ConsultaInvitadoEntity::class,
        RespuestaConsultaInvitadoEntity::class,
        SuscripcionEntity::class,
        CategoriaProductoEntity::class,
        CategoriaContenidoEntity::class,
        ValoracionProductoEntity::class,
        ValoracionRecetaEntity::class,
        ValoracionContenidoTecnicoEntity::class,
        IdentificadorRemotoEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class BaseDatosAplicacion : RoomDatabase() {

    abstract fun identificadorRemotoDao(): IdentificadorRemotoDao
    abstract fun rolesDao(): RolDao
    abstract fun interesesDao(): InteresDao
    abstract fun ubicacionesDao(): UbicacionesDao
    abstract fun productoDao(): ProductoDao
    abstract fun valoracionProductoDao(): ValoracionProductoDao
    abstract fun valoracionContenidoDao(): ValoracionContenidoDao
    abstract fun recetaDao(): RecetaDao
    abstract fun usuarioDao(): UsuarioDao
    abstract fun favoritoDao(): FavoritoDao
    abstract fun puntoVentaDao(): PuntoVentaDao
    abstract fun productoEmpresaDao(): ProductoEmpresaDao
    abstract fun notificacionDao(): NotificacionDao
    abstract fun categoriaRecetaDao(): CategoriaRecetaDao
    abstract fun contenidoTecnicoDao(): ContenidoTecnicoDao
    abstract fun moduloCursoDao(): ModuloCursoDao
    abstract fun consultaContactoDao(): ConsultaContactoDao
    abstract fun consultaInvitadoDao(): ConsultaInvitadoDao
    abstract fun suscripcionDao(): SuscripcionDao
    abstract fun categoriaProductoDao(): CategoriaProductoDao
    abstract fun categoriaContenidoDao(): CategoriaContenidoDao

    companion object {
        private val MIGRACION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("CREATE TABLE IF NOT EXISTS identificador_remoto (recurso TEXT NOT NULL, idRemoto TEXT NOT NULL, idLocal INTEGER NOT NULL, PRIMARY KEY(recurso, idRemoto))")
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS index_identificador_remoto_recurso_idLocal ON identificador_remoto (recurso, idLocal)")
            }
        }

        private val MIGRACION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE usuario ADD COLUMN activa INTEGER NOT NULL DEFAULT 1")
            }
        }

        @Volatile
        private var INSTANCE: BaseDatosAplicacion? = null

        fun obtener(context: Context): BaseDatosAplicacion {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BaseDatosAplicacion::class.java,
                    "master_martini"
                )
                    .addMigrations(MIGRACION_1_2, MIGRACION_2_3)
                    .addCallback(CallbackBaseDatos(context.applicationContext))
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
