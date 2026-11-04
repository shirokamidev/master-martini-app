package cl.duoc.mastermartini.presentation.gestion

import cl.duoc.mastermartini.data.local.room.entity.CategoriaRecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEmpresaEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.PuntoVentaEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import cl.duoc.mastermartini.data.local.room.entity.UsuarioEntity


data class DatosGestion(
    val cuenta: UsuarioEntity,
    val usuarios: List<UsuarioEntity>,
    val productos: List<ProductoEntity>,
    val recetas: List<RecetaEntity>,
    val contenidosTecnicos: List<ContenidoTecnicoEntity>,
    val categorias: List<CategoriaRecetaEntity>,
    val puntosVenta: List<PuntoVentaEntity>,
    val productosEmpresa: List<ProductoEmpresaEntity>
)
