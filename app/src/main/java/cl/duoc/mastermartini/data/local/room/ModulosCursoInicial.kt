package cl.duoc.mastermartini.data.local.room

import cl.duoc.mastermartini.data.local.room.entity.ModuloCursoEntity


object ModulosCursoInicial {
    private val temas = mapOf(
        1 to listOf(
            "Coberturas y variedades de cacao",
            "Temperaturas y utensilios de templado",
            "Fundido seguro del chocolate",
            "Cristalización y brillo",
            "Moldeo, baño y conservación",
            "Bombonería y evaluación de acabado",
            "Ganaches, emulsiones y rellenos",
            "Montaje, conservación y revisión final"
        ),
        2 to listOf(
            "Tipos de masas laminadas",
            "Pesaje y preparación de ingredientes",
            "Amasado y tiempos de reposo",
            "Pliegues y laminado uniforme",
            "Fermentación y control de temperatura",
            "Horneado y acabado de las piezas",
            "Enfriamiento, presentación y conservación"
        ),
        3 to listOf(
            "Ingredientes de una base de helado",
            "Equilibrio de sólidos y líquidos",
            "Pasteurización de la mezcla",
            "Maduración y mantecación",
            "Variegatos, servicio y conservación del gelato"
        ),
        4 to listOf(
            "Planificación de una vitrina",
            "Bases de bizcochos y cremas",
            "Rellenos y combinaciones de sabores",
            "Montaje y estabilidad de postres",
            "Decoración y presentación",
            "Conservación y exhibición"
        ),
        8 to listOf(
            "Introducción a las masas de galletas",
            "Selección y pesado de ingredientes",
            "Métodos de mezclado y batido",
            "Formado y distribución en bandejas",
            "Temperaturas y tiempos de horneado",
            "Enfriamiento, envasado y conservación",
            "Variaciones de masa y control de porciones",
            "Trazabilidad, lote y evaluación del producto"
        )
    )
    private val actividades = mapOf(
        1 to listOf(
            "Identifica el porcentaje de cacao, la proporción de manteca de cacao y el uso recomendado de cada cobertura. Compara color, aroma y textura antes de escoger una aplicación.",
            "Prepara termómetro, espátula, recipiente seco y superficie de trabajo. Registra temperaturas de fusión, enfriamiento y aplicación según la ficha del chocolate empleado.",
            "Trocea la cobertura uniformemente y fúndela con calor suave, sin contacto con agua ni vapor. Remueve y comprueba la temperatura para evitar sobrecalentamiento.",
            "Enfría y vuelve a templar una pequeña muestra. Observa el brillo, la contracción y la aparición de vetas. Ajusta la temperatura antes de moldear.",
            "Distribuye el chocolate en moldes secos, elimina burbujas y respeta el enfriamiento. Evalúa el desmolde y conserva las piezas lejos de calor y humedad.",
            "Prepara una pieza de bombonería y revisa su brillo, grosor y quiebre. Anota errores frecuentes, posibles causas y una mejora para la siguiente producción.",
            "Compara ganaches con distintas proporciones de crema y chocolate. Observa la estabilidad de la emulsión, el punto de aplicación y el comportamiento del relleno durante el reposo.",
            "Monta una selección de piezas, identifica las condiciones de almacenamiento y registra resultados de brillo, sabor, textura y conservación para próximas producciones."
        ),
        2 to listOf(
            "Distingue masa hojaldrada, danesa y croissant. Reconoce la función de la harina, la grasa de laminado y la fermentación en la estructura final.",
            "Pesa harina, líquidos, sal, azúcar y levadura por separado. Conserva la grasa de laminado a una plasticidad compatible con la masa antes de comenzar.",
            "Amasa hasta lograr una estructura uniforme sin sobrecalentar. Cubre la masa, controla la temperatura y registra el tiempo de reposo antes de laminar.",
            "Encierra la grasa en la masa y realiza pliegues regulares sobre una superficie enharinada. Refrigera entre vueltas para mantener las capas diferenciadas.",
            "Forma piezas del mismo tamaño, distribúyelas con espacio y controla la humedad y la temperatura de fermentación. Observa el volumen sin deshacer las capas.",
            "Hornea con el equipo precalentado. Comprueba el dorado, la cocción interna y la definición del laminado.",
            "Enfría sobre rejilla y compara la textura de las piezas antes de exponerlas o envasarlas. Registra condiciones de conservación y recomendaciones de servicio."
        ),
        3 to listOf(
            "Reconoce la función del agua, azúcar, grasa y sólidos lácteos o vegetales en una mezcla de helado. Selecciona ingredientes según la textura buscada.",
            "Pesa cada ingrediente y compara una base muy dulce con otra equilibrada. Considera cómo cambian la consistencia y la congelación según los sólidos totales.",
            "Mezcla los componentes y controla la pasteurización con el equipo adecuado. Aplica los procedimientos de higiene y seguridad alimentaria del establecimiento.",
            "Enfría la base y respeta su tiempo de maduración. Introduce la mezcla en el equipo y observa cómo incorpora aire y desarrolla cuerpo durante la mantecación.",
            "Agrega el variegato en capas sin homogeneizar por completo. Sirve una muestra, evalúa textura y presentación, y registra las condiciones de conservación y cadena de frío."
        ),
        4 to listOf(
            "Organiza una vitrina con variedad de tamaños, sabores y texturas. Considera rotación, alérgenos, temperatura de exhibición y facilidad de servicio.",
            "Prepara una base de bizcocho uniforme y selecciona una crema compatible. Registra proporciones y controla el punto de batido para evitar pérdida de volumen.",
            "Combina rellenos con acidez, dulzor y textura equilibradas. Distribuye las capas de forma regular y evita exceso de humedad en la estructura.",
            "Monta el postre con aros o moldes y comprueba su estabilidad antes de desmoldar. Usa reposos de frío cuando sean necesarios para fijar las capas.",
            "Practica alisado, manga y acabados de superficie. Mantén una presentación limpia, bordes definidos y porciones visualmente consistentes.",
            "Elige envase, temperatura y tiempo de exposición adecuados al tipo de postre. Registra la fecha de elaboración y revisa la presentación antes de exhibir."
        ),
        8 to listOf(
            "Distingue galletas crocantes, blandas y de masa batida. Identifica cómo influyen el azúcar, la grasa y el tiempo de mezclado en el resultado.",
            "Pesa todos los ingredientes y mantenlos ordenados. Comprueba fechas de uso, temperatura de los ingredientes y condiciones del equipo.",
            "Mezcla primero los ingredientes según el método de la receta. Evita trabajar en exceso la masa y registra su consistencia antes del reposo.",
            "Divide porciones del mismo peso y deja separación suficiente entre piezas. Utiliza bandejas y papel adecuados para lograr un horneado regular.",
            "Precalienta el horno y controla tiempo, color y textura. Compara una muestra del centro y otra del borde de la bandeja para comprobar uniformidad.",
            "Enfría las galletas completamente antes de envasar. Selecciona un recipiente que conserve la textura y registra el lote y la fecha de elaboración.",
            "Prueba una variación de materia grasa o tamaño de porción y compara sus efectos sobre el diámetro, la textura y el rendimiento del lote.",
            "Controla el peso final, el etiquetado y las condiciones de almacenamiento. Registra el resultado de una evaluación sensorial y define una mejora para la próxima producción."
        )
    )

    private val titulosGenerales = listOf(
        "Introducción a la especialidad", "Materiales y equipos de trabajo",
        "Preparación de ingredientes", "Organización del proceso",
        "Técnicas fundamentales", "Práctica supervisada",
        "Control de calidad", "Variaciones de la técnica",
        "Presentación y acabado", "Conservación y servicio",
        "Resolución de problemas", "Evaluación y cierre"
    )

    fun obtener(cursoId: Int, cantidadModulos: Int? = null): List<ModuloCursoEntity> {
        val titulos = temas[cursoId] ?: titulosGenerales
        val cantidad = (cantidadModulos ?: titulos.size).coerceIn(1, 12)
        return (0 until cantidad).map { indice ->
            val titulo = titulos.getOrElse(indice) { titulosGenerales[indice] }
            ModuloCursoEntity(
                id = cursoId * 100 + indice + 1,
                cursoId = cursoId,
                orden = indice + 1,
                titulo = titulo,
                descripcion = actividades[cursoId]?.getOrNull(indice)
                    ?: "Revisa $titulo, prepara los materiales necesarios y aplica la técnica en una elaboración. Registra el resultado y las mejoras que observes.",
                videoUri = "",
                imagenUri = ImagenesModulosIniciales.obtener(cursoId, indice + 1)
            )
        }
    }
}
