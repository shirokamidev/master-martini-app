package cl.duoc.mastermartini.domain.model

object UbicacionesLocales {
    val regiones = listOf(
        "Región de Arica y Parinacota",
        "Región de Tarapacá",
        "Región de Antofagasta",
        "Región de Atacama",
        "Región de Coquimbo",
        "Región de Valparaíso",
        "Región Metropolitana de Santiago",
        "Región del Libertador General Bernardo O'Higgins",
        "Región del Maule",
        "Región de Ñuble",
        "Región del Biobío",
        "Región de La Araucanía",
        "Región de Los Ríos",
        "Región de Los Lagos",
        "Región de Aysén",
        "Región de Magallanes y de la Antártica Chilena"
    )

    private val comunasPorRegion = mapOf(
        "Región de Arica y Parinacota" to listOf(
            "Arica", "Camarones", "Putre", "General Lagos"
        ),
        "Región de Tarapacá" to listOf(
            "Iquique", "Alto Hospicio", "Pozo Almonte", "Camiña",
            "Colchane", "Huara", "Pica"
        ),
        "Región de Antofagasta" to listOf(
            "Antofagasta", "Mejillones", "Sierra Gorda", "Taltal",
            "Calama", "Ollagüe", "San Pedro de Atacama", "Tocopilla",
            "María Elena"
        ),
        "Región de Atacama" to listOf(
            "Copiapó", "Caldera", "Tierra Amarilla", "Chañaral",
            "Diego de Almagro", "Vallenar", "Alto del Carmen", "Freirina",
            "Huasco"
        ),
        "Región de Coquimbo" to listOf(
            "La Serena", "Coquimbo", "Andacollo", "La Higuera",
            "Paihuano", "Vicuña", "Illapel", "Canela",
            "Los Vilos", "Salamanca", "Ovalle", "Combarbalá",
            "Monte Patria", "Punitaqui", "Río Hurtado"
        ),
        "Región de Valparaíso" to listOf(
            "Valparaíso", "Casablanca", "Concón", "Juan Fernández",
            "Puchuncaví", "Quintero", "Viña del Mar", "Isla de Pascua",
            "Los Andes", "Calle Larga", "Rinconada", "San Esteban",
            "La Ligua", "Cabildo", "Papudo", "Petorca",
            "Zapallar", "Quillota", "Calera", "Hijuelas",
            "La Cruz", "Nogales", "San Antonio", "Algarrobo",
            "Cartagena", "El Quisco", "El Tabo", "Santo Domingo",
            "San Felipe", "Catemu", "Llaillay", "Panquehue",
            "Putaendo", "Santa María", "Quilpué", "Limache",
            "Olmué", "Villa Alemana"
        ),
        "Región Metropolitana de Santiago" to listOf(
            "Alhué", "Buin", "Calera de Tango", "Cerrillos",
            "Cerro Navia", "Colina", "Conchalí", "Curacaví",
            "El Bosque", "El Monte", "Estación Central", "Huechuraba",
            "Independencia", "Isla de Maipo", "La Cisterna", "La Florida",
            "La Granja", "La Pintana", "La Reina", "Lampa",
            "Las Condes", "Lo Barnechea", "Lo Espejo", "Lo Prado",
            "Macul", "Maipú", "María Pinto", "Melipilla",
            "Ñuñoa", "Padre Hurtado", "Paine", "Pedro Aguirre Cerda",
            "Peñaflor", "Peñalolén", "Pirque", "Providencia",
            "Pudahuel", "Puente Alto", "Quilicura", "Quinta Normal",
            "Recoleta", "Renca", "San Bernardo", "San Joaquín",
            "San José de Maipo", "San Miguel", "San Pedro", "San Ramón",
            "Santiago", "Talagante", "Tiltil", "Vitacura"
        ),
        "Región del Libertador General Bernardo O'Higgins" to listOf(
            "Rancagua", "Codegua", "Coinco", "Coltauco",
            "Doñihue", "Graneros", "Las Cabras", "Machalí",
            "Malloa", "Mostazal", "Olivar", "Peumo",
            "Pichidegua", "Quinta de Tilcoco", "Rengo", "Requínoa",
            "San Vicente", "Pichilemu", "La Estrella", "Litueche",
            "Marchihue", "Navidad", "Paredones", "San Fernando",
            "Chépica", "Chimbarongo", "Lolol", "Nancagua",
            "Palmilla", "Peralillo", "Placilla", "Pumanque",
            "Santa Cruz"
        ),
        "Región del Maule" to listOf(
            "Talca", "Constitución", "Curepto", "Empedrado",
            "Maule", "Pelarco", "Pencahue", "Río Claro",
            "San Clemente", "San Rafael", "Cauquenes", "Chanco",
            "Pelluhue", "Curicó", "Hualañé", "Licantén",
            "Molina", "Rauco", "Romeral", "Sagrada Familia",
            "Teno", "Vichuquén", "Linares", "Colbún",
            "Longaví", "Parral", "Retiro", "San Javier",
            "Villa Alegre", "Yerbas Buenas"
        ),
        "Región de Ñuble" to listOf(
            "Chillán", "Bulnes", "Chillán Viejo", "El Carmen",
            "Pemuco", "Pinto", "Quillón", "San Ignacio",
            "Yungay", "Quirihue", "Cobquecura", "Coelemu",
            "Ninhue", "Portezuelo", "Ránquil", "Trehuaco",
            "San Carlos", "Coihueco", "Ñiquén", "San Fabián",
            "San Nicolás"
        ),
        "Región del Biobío" to listOf(
            "Concepción", "Coronel", "Chiguayante", "Florida",
            "Hualqui", "Lota", "Penco", "San Pedro de la Paz",
            "Santa Juana", "Talcahuano", "Tomé", "Hualpén",
            "Lebu", "Arauco", "Cañete", "Contulmo",
            "Curanilahue", "Los Álamos", "Tirúa", "Los Ángeles",
            "Antuco", "Cabrero", "Laja", "Mulchén",
            "Nacimiento", "Negrete", "Quilaco", "Quilleco",
            "San Rosendo", "Santa Bárbara", "Tucapel", "Yumbel",
            "Alto Biobío"
        ),
        "Región de La Araucanía" to listOf(
            "Temuco", "Carahue", "Cunco", "Curarrehue",
            "Freire", "Galvarino", "Gorbea", "Lautaro",
            "Loncoche", "Melipeuco", "Nueva Imperial", "Padre Las Casas",
            "Perquenco", "Pitrufquén", "Pucón", "Saavedra",
            "Teodoro Schmidt", "Toltén", "Vilcún", "Villarrica",
            "Cholchol", "Angol", "Collipulli", "Curacautín",
            "Ercilla", "Lonquimay", "Los Sauces", "Lumaco",
            "Purén", "Renaico", "Traiguén", "Victoria"
        ),
        "Región de Los Ríos" to listOf(
            "Valdivia", "Corral", "Lanco", "Los Lagos",
            "Máfil", "Mariquina", "Paillaco", "Panguipulli",
            "La Unión", "Futrono", "Lago Ranco", "Río Bueno"
        ),
        "Región de Los Lagos" to listOf(
            "Puerto Montt", "Calbuco", "Cochamó", "Fresia",
            "Frutillar", "Los Muermos", "Llanquihue", "Maullín",
            "Puerto Varas", "Castro", "Ancud", "Chonchi",
            "Curaco de Vélez", "Dalcahue", "Puqueldón", "Queilén",
            "Quellón", "Quemchi", "Quinchao", "Osorno",
            "Puerto Octay", "Purranque", "Puyehue", "Río Negro",
            "San Juan de la Costa", "San Pablo", "Chaitén", "Futaleufú",
            "Hualaihué", "Palena"
        ),
        "Región de Aysén" to listOf(
            "Coyhaique", "Lago Verde", "Aysén", "Cisnes",
            "Guaitecas", "Cochrane", "O'Higgins", "Tortel",
            "Chile Chico", "Río Ibáñez"
        ),
        "Región de Magallanes y de la Antártica Chilena" to listOf(
            "Punta Arenas", "Laguna Blanca", "Río Verde", "San Gregorio",
            "Cabo de Hornos", "Antártica", "Porvenir", "Primavera",
            "Timaukel", "Natales", "Torres del Paine"
        )
    )

    fun comunasSugeridas(region: String): List<String> {
        return comunasPorRegion[region] ?: emptyList()
    }

    private val nombresComunasOrdenados: List<Pair<String, String>> by lazy {
        regiones.flatMap { region -> comunasSugeridas(region).map { comuna -> comuna to region } }
    }

    private val idsDeComunas: Map<String, Int> by lazy {
        nombresComunasOrdenados.mapIndexed { indice, par -> par.first to indice + 1 }.toMap()
    }

    fun idComuna(nombre: String): Int = idsDeComunas[nombre.trim()] ?: 0

    fun nombreComuna(id: Int): String = nombresComunasOrdenados.getOrNull(id - 1)?.first.orEmpty()

    fun buscarRegion(id: Int): String = nombresComunasOrdenados.getOrNull(id - 1)?.second.orEmpty()

    fun todasLasComunas(): Map<String, List<String>> {
        return comunasPorRegion
    }
}
