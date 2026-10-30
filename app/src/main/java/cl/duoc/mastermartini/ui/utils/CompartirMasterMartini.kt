package cl.duoc.mastermartini.ui.utils

import android.content.Context
import android.content.Intent
import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity
import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity


object CompartirMasterMartini {
    fun abrir(contexto: Context, asunto: String, texto: String) {
        val compartir = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, asunto)
            putExtra(Intent.EXTRA_TEXT, texto.trim())
        }
        contexto.startActivity(Intent.createChooser(compartir, "Compartir con"))
    }

    fun producto(producto: ProductoEntity): String = """
        📋 FICHA TÉCNICA MASTER MARTINI CHILE

        Product: ${producto.nombre}
        Línea: ${producto.linea}
        Formato: ${producto.formato}
        Punto de Fusión: ${producto.puntoFusion}
        Fluidez Técnica: ${producto.fluidez}/5
        Código EAN: ${producto.codigoBarras}

        Descubre más productos italianos en la App Oficial de Master Martini.
    """.trimIndent()

    fun receta(receta: RecetaEntity): String = """
        🍰 RECETA DEL ATELIER · MASTER MARTINI CHILE

        ${receta.titulo}
        Especialidad: ${receta.categoria}
        Duración: ${receta.duracionMinutos} minutos
        Nivel: ${receta.dificultad}

        ${receta.descripcion.ifBlank { "Consulta la preparación detallada en la aplicación." }}

        Product maestro: ${receta.productoEstrella}
        Ingredientes: ${receta.ingredientes}

        Descubre el paso a paso en Master Martini Chile.
    """.trimIndent()

    fun contenido(contenido: ContenidoTecnicoEntity): String {
        val tipo = if (contenido.tipo == "CURSO") "CURSO TÉCNICO" else "VIDEO TÉCNICO"
        return """
            🎓 $tipo · MASTER MARTINI CHILE

            ${contenido.titulo}
            Especialidad: ${contenido.categoria}
            Duración: ${contenido.duracionMinutos} minutos
            Nivel: ${contenido.dificultad}

            ${contenido.descripcion}

            Descubre más contenidos profesionales en Master Martini Chile.
        """.trimIndent()
    }
}
