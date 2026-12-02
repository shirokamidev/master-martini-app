package cl.duoc.mastermartini.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.widget.Toast
import androidx.core.content.FileProvider
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity
import java.io.File
import java.io.FileOutputStream


object GeneradorPdfReceta {
    private const val ANCHO = 595
    private const val ALTO = 842
    private const val MARGEN = 42f
    private const val LIMITE = 790f
    private val VERDE = Color.rgb(0, 71, 62)
    private val DORADO = Color.rgb(190, 159, 83)
    private val CREMA = Color.rgb(246, 242, 235)
    private val TEXTO = Color.rgb(35, 35, 35)

    fun exportarPdfReceta(context: Context, receta: RecetaEntity) {
        val documento = PdfDocument()
        val pintura = Paint(Paint.ANTI_ALIAS_FLAG)
        var numeroPagina = 0
        lateinit var pagina: PdfDocument.Page
        lateinit var canvas: Canvas
        var posicion = 94f

        fun color(color: Int, tamano: Float, negrita: Boolean = false) {
            pintura.color = color
            pintura.style = Paint.Style.FILL
            pintura.textSize = tamano
            pintura.typeface = Typeface.create(Typeface.SANS_SERIF,
                if (negrita) Typeface.BOLD else Typeface.NORMAL)
        }

        fun separar(texto: String, anchoDisponible: Float): List<String> {
            val lineas = mutableListOf<String>()
            var linea = ""
            for (palabra in texto.trim().split(Regex("\\s+"))) {
                if (palabra.isBlank()) continue
                val propuesta = if (linea.isBlank()) palabra else "$linea $palabra"
                if (pintura.measureText(propuesta) <= anchoDisponible) {
                    linea = propuesta
                } else {
                    if (linea.isNotBlank()) lineas.add(linea)
                    linea = palabra
                }
            }
            if (linea.isNotBlank()) lineas.add(linea)
            return lineas
        }

        fun abrirPagina() {
            if (numeroPagina > 0) documento.finishPage(pagina)
            numeroPagina++
            pagina = documento.startPage(PdfDocument.PageInfo.Builder(ANCHO, ALTO, numeroPagina).create())
            canvas = pagina.canvas
            color(VERDE, 10f, true)
            canvas.drawRect(0f, 0f, ANCHO.toFloat(), 54f, pintura)
            color(Color.WHITE, 10f, true)
            canvas.drawText("MASTER MARTINI CHILE  |  RECETARIO TÉCNICO", MARGEN, 33f, pintura)
            color(DORADO, 1f)
            canvas.drawRect(0f, 54f, ANCHO.toFloat(), 58f, pintura)
            color(VERDE, 8f)
            canvas.drawText("Master Martini Chile · Página $numeroPagina", MARGEN, ALTO - 22f, pintura)
            posicion = 88f
        }

        fun espacio(altura: Float) {
            if (posicion + altura > LIMITE) abrirPagina()
        }

        fun parrafo(texto: String, tamano: Float = 10.5f,
                    sangria: Float = 0f, interlineado: Float = 16f) {
            color(TEXTO, tamano)
            val lineas = separar(texto, ANCHO - 2f * MARGEN - sangria)
            for (linea in lineas) {
                espacio(interlineado)
                canvas.drawText(linea, MARGEN + sangria, posicion, pintura)
                posicion += interlineado
            }
        }

        fun seccion(titulo: String) {
            espacio(38f)
            posicion += 13f
            color(VERDE, 14f, true)
            canvas.drawText(titulo, MARGEN, posicion, pintura)
            posicion += 7f
            color(DORADO, 1f)
            canvas.drawRect(MARGEN, posicion, ANCHO - MARGEN, posicion + 1f, pintura)
            posicion += 19f
        }

        try {
            abrirPagina()
            color(DORADO, 10f, true)
            canvas.drawText(receta.categoria.uppercase(), MARGEN, posicion, pintura)
            posicion += 25f
            color(VERDE, 20f, true)
            for (linea in separar(receta.titulo, ANCHO - 2f * MARGEN)) {
                espacio(26f)
                canvas.drawText(linea, MARGEN, posicion, pintura)
                posicion += 26f
            }
            color(VERDE, 10f, true)
            parrafo("Producto principal: ${receta.productoEstrella}", 10f)
            posicion += 13f

            val datos = listOf(
                "Tiempo" to "${receta.duracionMinutos} min",
                "Dificultad" to receta.dificultad,
                "Rendimiento" to "${receta.rendimientoPorciones} porciones"
            )
            espacio(58f)
            val anchoTarjeta = (ANCHO - 2f * MARGEN - 16f) / 3f
            datos.forEachIndexed { indice, dato ->
                val x = MARGEN + indice * (anchoTarjeta + 8f)
                color(CREMA, 1f)
                canvas.drawRoundRect(RectF(x, posicion, x + anchoTarjeta, posicion + 49f), 8f, 8f, pintura)
                color(VERDE, 9f, true)
                canvas.drawText(dato.first, x + 10f, posicion + 17f, pintura)
                color(TEXTO, 10f)
                canvas.drawText(dato.second, x + 10f, posicion + 35f, pintura)
            }
            posicion += 58f

            seccion("Ingredientes")
            val ingredientes = receta.ingredientes.lineSequence().map { it.trim() }
                .filter { it.isNotEmpty() }.map { it.removePrefix("-").trim() }.toList()
            ingredientes.forEach { ingrediente ->
                espacio(20f)
                color(DORADO, 10f, true)
                canvas.drawText("•", MARGEN + 2f, posicion, pintura)
                parrafo(ingrediente, 10.5f, 20f, 15f)
                posicion += 4f
            }

            seccion("Preparación paso a paso")
            val pasos = receta.pasoAPaso.lineSequence().map { it.trim() }
                .filter { it.isNotEmpty() }
                .map { it.replace(Regex("^\\d+[.)]\\s*"), "") }.toList()
            pasos.forEachIndexed { indice, descripcion ->
                espacio(29f)
                color(VERDE, 10f, true)
                canvas.drawCircle(MARGEN + 12f, posicion - 4f, 11f, pintura)
                color(Color.WHITE, 10f, true)
                val numero = "${indice + 1}"
                canvas.drawText(numero, MARGEN + 12f - pintura.measureText(numero) / 2, posicion, pintura)
                parrafo(descripcion, 10.5f, 34f, 16f)
                posicion += 9f
            }

            val consejo = when {
                receta.titulo.contains("Croissant", true) ->
                    "Para lograr un hojaldre uniforme, mantén la masa y la margarina a una temperatura similar y enfría antes de estirar si la masa ofrece resistencia."
                receta.categoria.contains("Chocolate", true) ->
                    "Al trabajar chocolate, controla cuidadosamente la temperatura para conservar el brillo y la textura de la cobertura."
                else -> "Pesa los ingredientes con precisión y respeta las temperaturas y tiempos indicados para obtener resultados consistentes."
            }
            color(TEXTO, 9.5f)
            val lineas = separar(consejo, ANCHO - 2 * MARGEN - 28f)
            val altura = 45f + lineas.size * 14f
            espacio(altura + 16f)
            color(CREMA, 1f)
            canvas.drawRoundRect(RectF(MARGEN, posicion, ANCHO - MARGEN, posicion + altura),
                9f, 9f, pintura)
            color(VERDE, 11f, true)
            canvas.drawText("CONSEJO DEL CHEF ASESOR", MARGEN + 14f, posicion + 22f, pintura)
            color(TEXTO, 9.5f)
            var lineaY = posicion + 41f
            lineas.forEach { linea ->
                canvas.drawText(linea, MARGEN + 14f, lineaY, pintura)
                lineaY += 14f
            }
            documento.finishPage(pagina)

            val archivo = File(context.cacheDir, "Receta_${receta.id}_MasterMartini.pdf")
            FileOutputStream(archivo).use { documento.writeTo(it) }
            val uri = FileProvider.getUriForFile(context,
                "${context.packageName}.fileprovider", archivo)
            val ver = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            try {
                context.startActivity(ver)
            } catch (_: ActivityNotFoundException) {
                val compartir = Intent(Intent.ACTION_SEND).apply {
                    type = "application/pdf"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                context.startActivity(Intent.createChooser(compartir, "Compartir receta"))
            }
        } catch (error: Exception) {
            Toast.makeText(context, cl.duoc.mastermartini.data.remote.mensajeParaUsuario(error, "No se pudo crear el PDF."),
                Toast.LENGTH_LONG).show()
        } finally {
            documento.close()
        }
    }
}
