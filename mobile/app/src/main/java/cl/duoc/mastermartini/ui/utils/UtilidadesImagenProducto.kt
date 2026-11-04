package cl.duoc.mastermartini.ui.utils

import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity


object UtilidadesImagenProducto {
    fun obtenerUrl(producto: ProductoEntity, esDetalle: Boolean = false): String {
        val imagen = when {
            producto.nombre.contains("Croissant", ignoreCase = true) -> "photo-1555507036-ab1f4038808a"
            producto.nombre.contains("Vita Frit", ignoreCase = true) -> "photo-1509440159596-0249088772ff"
            producto.linea.contains("Chocolate", ignoreCase = true) ||
                producto.nombre.contains("Bitter", ignoreCase = true) -> "photo-1511381939415-e44015466834"
            producto.linea.contains("Crema", ignoreCase = true) -> "photo-1587314168485-3236d6710814"
            producto.linea.contains("Margarina", ignoreCase = true) -> "photo-1555507036-ab1f4038808a"
            else -> "photo-1501443762994-82bd5dace89a"
        }
        if (producto.imagenUri.isNotBlank() &&
            !producto.imagenUri.contains("photo-1563805042-7684c019e1cb") &&
            !producto.nombre.contains("Croissant", ignoreCase = true) &&
            !producto.nombre.contains("Vita Frit", ignoreCase = true)
        ) return producto.imagenUri
        val ancho = if (esDetalle) 1600 else 900
        return "https://images.unsplash.com/$imagen?auto=format&fit=crop&w=$ancho&q=85"
    }
}
