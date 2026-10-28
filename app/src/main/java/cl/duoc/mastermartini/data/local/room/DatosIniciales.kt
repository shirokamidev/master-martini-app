package cl.duoc.mastermartini.data.local.room

import cl.duoc.mastermartini.data.local.room.entity.ProductoEntity
import cl.duoc.mastermartini.data.local.room.entity.RecetaEntity


object DatosIniciales {
    fun productos(): List<ProductoEntity> {
            val productosIniciales = listOf(
                ProductoEntity(
                    sku = "SKU-MM-1042",
                    codigoBarras = "7801234567801",
                    nombre = "Caravella Dark Disc 60%",
                    linea = "Chocolates Caravella",
                    descripcion = "Cobertura de chocolate bitter en formato monedas con 60% de cacao de origen seleccionado. Excelente brillo, quiebre crocante y gran fluidez para moldeo, bombonería y bañado gourmet.",
                    formato = "Caja 10x1kg",
                    puntoFusion = "34°C - 36°C",
                    fluidez = 4
                ),
                ProductoEntity(
                    sku = "SKU-MM-1043",
                    codigoBarras = "7801234567894",
                    nombre = "Caravella Blanco Monedas",
                    linea = "Chocolates Caravella",
                    descripcion = "Cobertura de chocolate blanco de alta pureza en formato monedas. Perfil lácteo suave, brillo satinado y fluidez equilibrada para ganaches, rellenos y decoraciones finas.",
                    formato = "Caja 10x1kg",
                    puntoFusion = "32°C - 34°C",
                    fluidez = 3
                ),
                ProductoEntity(
                    sku = "SKU-MM-2015",
                    codigoBarras = "7801234567818",
                    nombre = "Crema Vegetal UHT Decor Up 1L",
                    linea = "Cremas Decor Up",
                    descripcion = "Crema vegetal azucarada de alto rendimiento para batido (4-6°C), relleno y decoración en pastelería fina. Brinda una textura sedosa, volumen estable hasta 3.5 veces y no se corta al incorporar colorantes ni ácidos.",
                    formato = "Caja 12x1L",
                    puntoFusion = "N/A (Líquido)",
                    fluidez = 1
                ),
                ProductoEntity(
                    sku = "SKU-MM-3088",
                    codigoBarras = "7801234567825",
                    nombre = "Margarina Máster Hojaldre Lámina 2kg",
                    linea = "Margarinas Máster",
                    descripcion = "Margarina vegetal en láminas especialmente desarrollada para masas hojaldradas, croissants y bollería danesa. Excelente plasticidad para laminado uniforme a 16-18°C sin quebrarse en frío.",
                    formato = "Caja 5x2kg",
                    puntoFusion = "42°C - 44°C",
                    fluidez = 2
                ),
                ProductoEntity(
                    sku = "SKU-MM-3089",
                    codigoBarras = "7801234567832",
                    nombre = "Margarina Máster Horneo 1kg",
                    linea = "Margarinas Máster",
                    descripcion = "Margarina de repostería para horneo general, batidos pesados, queques, galletas y masas secas. Gran capacidad de cremado, excelente retención de humedad y delicado aroma a mantequilla.",
                    formato = "Caja 10x1kg",
                    puntoFusion = "36°C - 38°C",
                    fluidez = 2
                ),
                ProductoEntity(
                    sku = "SKU-MM-4103",
                    codigoBarras = "7801234567849",
                    nombre = "Variegato Amarena Frutos del Bosque",
                    linea = "Bases Gelato & Variegatos",
                    descripcion = "Salsa artesanal concentrada con guindas amarenas y frutos del bosque seleccionados. Aporte de sabor brillante y acidez equilibrada para veteado de helados y postres semifríos.",
                    formato = "Balde 3kg",
                    puntoFusion = "N/A (Semilíquido)",
                    fluidez = 3
                ),
                ProductoEntity(
                    sku = "MM-DEMO-5001",
                    codigoBarras = "7801234591011",
                    nombre = "Gran Master Hoja",
                    linea = "Margarinas y mantecas",
                    descripcion = "Margarina de hoja para preparaciones de panadería y pastelería. Formato del catálogo oficial Master Martini Chile.",
                    formato = "20 x 1 kg",
                    puntoFusion = "Consultar ficha técnica",
                    fluidez = 2
                ),
                ProductoEntity(
                    sku = "MM-DEMO-5002",
                    codigoBarras = "7801234591028",
                    nombre = "Gran Master Horneo",
                    linea = "Margarinas y mantecas",
                    descripcion = "Margarina para productos de horneo y masas de repostería, presente en la línea chilena de margarinas.",
                    formato = "20 x 1 kg",
                    puntoFusion = "Consultar ficha técnica",
                    fluidez = 2
                ),
                ProductoEntity(
                    sku = "MM-DEMO-5003",
                    codigoBarras = "7801234591035",
                    nombre = "Bizcocho Vainilla",
                    linea = "Premezclas de pastelería",
                    descripcion = "Premezcla para la elaboración de bizcochos de vainilla de uso profesional.",
                    formato = "1 x 10 kg",
                    puntoFusion = "No aplica",
                    fluidez = 1
                ),
                ProductoEntity(
                    sku = "MM-DEMO-5004",
                    codigoBarras = "7801234591042",
                    nombre = "Bizcocho Chocolate",
                    linea = "Premezclas de pastelería",
                    descripcion = "Premezcla para la elaboración de bizcochos de chocolate de uso profesional.",
                    formato = "1 x 10 kg",
                    puntoFusion = "No aplica",
                    fluidez = 1
                ),
                ProductoEntity(
                    sku = "MM-DEMO-5005",
                    codigoBarras = "7801234591059",
                    nombre = "Casa Giani Croissant Sin Relleno",
                    linea = "Bollería congelada",
                    descripcion = "Croissant congelado sin relleno para preparar y servir en panaderías y cafeterías.",
                    formato = "2 x 30 unidades",
                    puntoFusion = "No aplica",
                    fluidez = 1
                ),
                ProductoEntity(
                    sku = "MM-DEMO-5006",
                    codigoBarras = "7801234591066",
                    nombre = "Vita Frit Oleína Palma",
                    linea = "Aceites para freír",
                    descripcion = "Aceite de la línea Vita Frit, presentado en el catálogo profesional para panadería y pastelería.",
                    formato = "4 x 5 L",
                    puntoFusion = "No aplica",
                    fluidez = 1
                )
            )
        val valoracionesIniciales = listOf(4.8f, 4.6f, 4.5f, 4.9f, 4.3f, 4.4f, 4.3f, 4.2f, 4.7f, 4.5f, 4.4f, 4.2f)
        return productosIniciales.mapIndexed { indice, producto ->
            producto.copy(valoracionBase = valoracionesIniciales.getOrElse(indice) { 4.4f })
        }
    }

    fun recetas(): List<RecetaEntity> {
            val recetasIniciales = listOf(
                RecetaEntity(
                    titulo = "Croissant Hojaldre Francés",
                    categoria = "Bollería & Hojaldre",
                    duracionMinutos = 45,
                    dificultad = "Avanzada",
                    productoEstrella = "Margarina Máster Hojaldre Lámina 2kg",
                    ingredientes = """
                        - 500 g Harina de fuerza (W300)
                        - 10 g Sal fina
                        - 60 g Azúcar rubia
                        - 20 g Levadura fresca
                        - 140 ml Agua fría
                        - 140 ml Leche entera fría
                        - 250 g Margarina Máster Hojaldre Lámina 2kg
                        - 1 Huevo batido para dorar
                    """.trimIndent(),
                    descripcion = DescripcionesRecetasIniciales.porTitulo.getValue("Croissant Hojaldre Francés"),
                    pasoAPaso = """
                        1. Amasar harina, sal, azúcar, levadura, agua y leche durante 10 minutos hasta lograr masa lisa y homogénea.
                        2. Bolear y refrigerar la masa envuelta en film durante 2 horas a 4°C.
                        3. Encapsular la placa de Margarina Máster Hojaldre Lámina y realizar 1 pliegue doble y 1 sencillo con 30 min de frío intermedio a 16-18°C.
                        4. Estirar a 3.5 mm de espesor y cortar triángulos regulares de 9x25 cm.
                        5. Enrollar formando el croissant y fermentar a 26°C por 2 horas hasta duplicar volumen.
                        6. Pincelar con huevo batido y hornear a 190°C por 18-20 minutos hasta dorado perfecto.
                    """.trimIndent()
                ),
                RecetaEntity(
                    titulo = "Torta Selva Negra con Crema Decor Up",
                    categoria = "Pastelería Fina",
                    duracionMinutos = 70,
                    dificultad = "Media",
                    productoEstrella = "Crema Vegetal UHT Decor Up 1L",
                    ingredientes = """
                        - 1 Bizcocho de chocolate de 22 cm cortado en 3 discos
                        - 600 ml Crema Vegetal UHT Decor Up 1L (bien refrigerada)
                        - 250 g Cerezas amarenas en almíbar escurridas
                        - 100 ml Almíbar de cerezas aromatizado con licor Kirsch
                        - 150 g Virutas de chocolate Caravella Dark Disc 60%
                    """.trimIndent(),
                    descripcion = DescripcionesRecetasIniciales.porTitulo.getValue("Torta Selva Negra con Crema Decor Up"),
                    pasoAPaso = """
                        1. Refrigerar la Crema Vegetal Decor Up a 4°C durante al menos 12 horas antes de montar.
                        2. Batir a velocidad media-alta hasta lograr picos firmes y sedosos.
                        3. Humedecer el primer disco de bizcocho con el almíbar al Kirsch.
                        4. Manguear una generosa capa de Crema Decor Up y distribuir cerezas amarenas.
                        5. Repetir con el segundo disco y sellar con la tercera capa.
                        6. Cubrir la torta completa con Crema Decor Up y decorar profusamente con virutas de Caravella Dark Disc 60%.
                    """.trimIndent()
                ),
                RecetaEntity(
                    titulo = "Bombones Artesanales Rellenos",
                    categoria = "Chocolatería",
                    duracionMinutos = 60,
                    dificultad = "Avanzada",
                    productoEstrella = "Caravella Dark Disc 60%",
                    ingredientes = """
                        - 400 g Caravella Dark Disc 60%
                        - 150 ml Crema Vegetal UHT Decor Up 1L
                        - Ralladura fina de 2 naranjas frescas
                        - 30 g Glucosa o miel líquida
                        - 40 g Mantequilla sin sal
                        - Molde de policarbonato para bombones
                    """.trimIndent(),
                    descripcion = DescripcionesRecetasIniciales.porTitulo.getValue("Bombones Artesanales Rellenos"),
                    pasoAPaso = """
                        1. Fundir suavemente las monedas de Caravella Dark Disc 60% a 45°C.
                        2. Templar en mármol bajando a 28°C y remontar a 31°C para cristalización óptima.
                        3. Encintar y vaciar el molde para crear las camisas de chocolate crocantes; refrigerar 10 min.
                        4. Hervir Decor Up con la glucosa y ralladura, verter sobre chocolate para ganache suave a 32°C.
                        5. Dosificar el relleno en las cavidades y dejar cristalizar 20 minutos.
                        6. Sellar la base con chocolate templado restante y desmoldar sobre superficie limpia.
                    """.trimIndent()
                ),
                RecetaEntity(
                    titulo = "Copa Gelato Variegato Amarena",
                    categoria = "Gelatería",
                    duracionMinutos = 20,
                    dificultad = "Fácil",
                    productoEstrella = "Variegato Amarena Frutos del Bosque",
                    ingredientes = """
                        - 300 g Base de Gelato fior di latte o crema americana
                        - 120 g Variegato Amarena Frutos del Bosque
                        - 50 g Caravella Blanco Monedas picadas finas
                        - Hojas de menta fresca para decorar
                    """.trimIndent(),
                    descripcion = DescripcionesRecetasIniciales.porTitulo.getValue("Copa Gelato Variegato Amarena"),
                    pasoAPaso = """
                        1. Enfriar las copas de servicio a -12°C durante 20 minutos.
                        2. Colocar una base de Variegato Amarena Frutos del Bosque en el fondo de cada copa.
                        3. Extraer bolas de gelato artesanal y marmolear con más Variegato usando una espátula en espiral.
                        4. Coronar con trozos de Caravella Blanco Monedas y hojas de menta fresca. Servir de inmediato.
                    """.trimIndent()
                )
            )
        val diasPublicacion = listOf(13, 21, 17, 24)
        return recetasIniciales.mapIndexed { indice, receta ->
            val fecha = java.time.LocalDate.of(2026, 9, diasPublicacion[indice])
                .atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
            receta.copy(fechaPublicacion = fecha)
        }
    }
}
