package cl.duoc.mastermartini.domain.model

import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.ValoracionProductoEntity


object ResumenValoracionProducto {
    fun calcular(producto: ProductoEntity, valoraciones: List<ValoracionProductoEntity>): Float {
        val votosProducto = valoraciones.filter { it.productoId == producto.id }
        val cantidad = producto.votosBase + votosProducto.size
        if (cantidad == 0) return producto.valoracionBase
        val sumaInicial = producto.valoracionBase * producto.votosBase
        return (sumaInicial + votosProducto.sumOf { it.puntuacion }) / cantidad
    }

    fun contar(producto: ProductoEntity, valoraciones: List<ValoracionProductoEntity>): Int =
        producto.votosBase + valoraciones.count { it.productoId == producto.id }
}
