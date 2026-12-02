package cl.duoc.mastermartini.data.local.room

import cl.duoc.mastermartini.data.local.room.entity.ProductoEmpresaEntity
import kotlinx.coroutines.flow.first

object OfertasIniciales {
    suspend fun cargar(database: BaseDatosAplicacion) {
        val dao = database.productoEmpresaDao()
        val empresa = database.usuarioDao().buscarPorEmail("contacto@pasteleriabellaitalia.cl") ?: return
        if (dao.obtenerTodos().first().any { it.empresaId == empresa.id }) return
        val ofertas = listOf(
            Triple("SKU-MM-1042", 12500, "Cobertura para bombonería y pastelería."),
            Triple("SKU-MM-2015", 7800, "Formato para decoración y rellenos."),
            Triple("SKU-MM-3088", 13900, "Laminado y elaboración de croissants.")
        )
        ofertas.forEach { (sku, precio, descripcion) ->
            val producto = database.productoDao().buscarPorSku(sku)
            if (producto != null) {
                dao.guardar(ProductoEmpresaEntity(
                    empresaId = empresa.id,
                    productoId = producto.id,
                    precioReferencial = precio,
                    observaciones = descripcion
                ))
            }
        }
    }
}
