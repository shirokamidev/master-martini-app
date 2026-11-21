package cl.duoc.mastermartini.data.remote


object IdentificadorMongo {
    fun validar(id: String): String {
        if (!id.matches(Regex("[0-9a-fA-F]{24}"))) {
            throw ErrorServicio("Identificador de MongoDB no válido.")
        }
        return id.lowercase()
    }

    fun recursoFavorito(tipo: String): String {
        return when (tipo) {
            "PRODUCTO" -> "productos"
            "RECETA" -> "recetas"
            "CURSO", "VIDEO" -> "contenidos"
            else -> throw ErrorServicio("Tipo de favorito no válido.")
        }
    }
}
