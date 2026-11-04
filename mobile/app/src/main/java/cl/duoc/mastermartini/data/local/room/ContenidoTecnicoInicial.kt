package cl.duoc.mastermartini.data.local.room

import cl.duoc.mastermartini.data.local.room.entity.ContenidoTecnicoEntity


object ContenidoTecnicoInicial {
    fun obtener(): List<ContenidoTecnicoEntity> = listOf(
        ContenidoTecnicoEntity(
            id = 1, tipo = "CURSO", titulo = "Fundamentos de chocolatería",
            categoria = "Chocolatería", descripcion = "Reconoce coberturas, temperaturas de trabajo, templado y aplicaciones para elaborar productos de chocolatería.",
            duracionMinutos = 60, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1548907040-4baa42d10919?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 2, tipo = "CURSO", titulo = "Bollería y masas laminadas",
            categoria = "Bollería", descripcion = "Aprende a organizar ingredientes, reposos y pliegues para preparar bollería de manera ordenada.",
            duracionMinutos = 90, dificultad = "Media",
            imagenUri = "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 3, tipo = "CURSO", titulo = "Bases de heladería artesanal",
            categoria = "Heladería", descripcion = "Conoce los ingredientes, el equilibrio de mezclas y la conservación de helados y gelatos artesanales.",
            duracionMinutos = 50, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 4, tipo = "CURSO", titulo = "Pastelería de vitrina",
            categoria = "Pastelería", descripcion = "Revisa técnicas de relleno, decoración y montaje de preparaciones para exhibición en vitrina.",
            duracionMinutos = 75, dificultad = "Media",
            imagenUri = "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 5, tipo = "VIDEO", titulo = "Cómo trabajar una cobertura de chocolate",
            categoria = "Chocolatería", descripcion = "Introducción visual al uso de coberturas y utensilios en preparaciones de chocolate.",
            duracionMinutos = 12, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1548907040-4baa42d10919?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 6, tipo = "VIDEO", titulo = "Técnicas iniciales de laminado",
            categoria = "Bollería", descripcion = "Repaso audiovisual de los conceptos fundamentales de amasado, refrigeración y laminado.",
            duracionMinutos = 15, dificultad = "Media",
            imagenUri = "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 7, tipo = "VIDEO", titulo = "Acabados y decoración de pastelería",
            categoria = "Pastelería", descripcion = "Conoce acabados de vitrina, decoración y presentación cuidada de postres.",
            duracionMinutos = 10, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 8, tipo = "CURSO", titulo = "Galletas y productos de horneo",
            categoria = "Galletería", descripcion = "Conoce mezclas, formado, tiempos de horneado y almacenamiento básico de galletas.",
            duracionMinutos = 45, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 9, tipo = "VIDEO", titulo = "Puntos de batido y estabilidad de cremas",
            categoria = "Pastelería", descripcion = "Organiza los materiales de batido, revisa la temperatura de trabajo y compara las texturas de las cremas para relleno y decoración.",
            duracionMinutos = 9, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 10, tipo = "VIDEO", titulo = "Control de fermentación en bollería",
            categoria = "Bollería", descripcion = "Aprende a observar la evolución del volumen, la temperatura de fermentación y el punto adecuado de horneado de masas enriquecidas.",
            duracionMinutos = 14, dificultad = "Media",
            imagenUri = "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 11, tipo = "VIDEO", titulo = "Conservación y servicio de gelato",
            categoria = "Heladería", descripcion = "Revisa las condiciones de almacenamiento, la textura de servicio y la importancia de evitar variaciones de temperatura.",
            duracionMinutos = 11, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=1000&q=85"
        ),
        ContenidoTecnicoEntity(
            id = 12, tipo = "VIDEO", titulo = "Formado y horneado de galletas",
            categoria = "Galletería", descripcion = "Compara pesos de porción, separación en bandejas, tiempos de cocción y señales de enfriamiento antes del envasado.",
            duracionMinutos = 12, dificultad = "Básica",
            imagenUri = "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?w=1000&q=85"
        )
     ).map { contenido ->
        if (contenido.tipo == "VIDEO") {
            contenido.copy(contenidoDetallado = detalleVideo(contenido.id))
        } else {
            contenido
        }
    }

    fun detalleVideo(id: Int): String = when (id) {
        5 -> """Antes de comenzar, organiza el termómetro, la espátula, una superficie seca y la cobertura elegida. Identifica el porcentaje de cacao y consulta la curva de trabajo indicada en su ficha técnica.

Durante la preparación observarás cómo fundir en porciones pequeñas, remover sin incorporar humedad y controlar la temperatura. Compara el aspecto de una muestra correctamente templada con una que presenta vetas o pérdida de brillo.

Al finalizar, revisa el desmolde, la contracción y el almacenamiento. Registra qué ajustes de temperatura dieron un mejor resultado para la siguiente elaboración."""
        6 -> """Conoce la diferencia entre masa, empaste y vueltas de laminado. Prepara una mesa de trabajo limpia, rodillo, harina de espolvoreo y espacio de refrigeración.

La sesión aborda el estirado uniforme, la distribución de la materia grasa, el sellado de bordes y los reposos entre pliegues. Identifica cuándo la masa necesita recuperar frío antes de continuar.

Como práctica, compara dos piezas de igual peso y observa cómo influyen las capas, la fermentación y el horneado en su volumen y textura final."""
        7 -> """Prepara el bizcocho, las cremas y los utensilios de decoración. Antes de montar, comprueba la consistencia del relleno, la temperatura de las elaboraciones y el estado de la superficie de trabajo.

Practica el alisado de bordes, la aplicación de manga pastelera y la disposición de elementos decorativos. Procura mantener proporciones regulares y una presentación limpia en cada porción.

Para cerrar, revisa el acabado de vitrina desde distintos ángulos. Evalúa estabilidad, contraste de texturas y condiciones de conservación del producto terminado."""
        9 -> """Reconoce los cambios de textura que aparecen al batir cremas para relleno o decoración. Prepara bol, varillas y termómetro, y comprueba que los utensilios estén limpios y a la temperatura adecuada.

Compara los puntos de batido suave, medio y firme. Observa la formación de surcos, el volumen incorporado y la respuesta de la crema cuando se trabaja durante demasiado tiempo.

Aplica el punto elegido a una decoración sencilla y registra qué condiciones favorecieron la estabilidad durante el montaje y el servicio."""
        10 -> """Organiza las piezas de bollería con espacio suficiente en bandejas y registra su volumen inicial. Comprueba la temperatura de la masa antes de iniciar la fermentación.

Durante el proceso, observa la expansión de las piezas, la elasticidad de la superficie y la humedad del entorno. Aprende a distinguir una fermentación insuficiente de otra demasiado prolongada.

Finaliza comparando el volumen después del horno, el color de la corteza y la textura interior. Ajusta el tiempo del siguiente lote según los resultados."""
        11 -> """Revisa los criterios de higiene, conservación y control de temperatura para la exposición de gelato. Comprueba las condiciones del equipo y prepara los utensilios de servicio.

Observa la textura antes y después de servir una porción. Identifica cristales, pérdida de cuerpo y variaciones que pueden aparecer al interrumpir la cadena de frío.

Como cierre, analiza la presentación, la rotación del producto y los registros mínimos del lote para mantener una calidad uniforme."""
        12 -> """Comienza por definir el peso de cada porción y la separación entre piezas. Prepara bandejas, utensilios y un horno precalentado de acuerdo con la formulación elegida.

Compara cómo cambia la expansión según el tamaño de la porción y su posición en la bandeja. Revisa color, textura de bordes y punto de cocción sin depender únicamente del temporizador.

Deja enfriar sobre rejilla antes de manipular o envasar. Identifica el material de empaque apropiado para preservar la textura y registra las condiciones de conservación."""
        else -> ""
    }
}
