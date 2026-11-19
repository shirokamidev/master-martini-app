use('master_martini_accesos');

db.createCollection('cuentas');

db.cuentas.createIndex({ correo: 1 }, { unique: true });

db.cuentas.insertOne({
    correo: "matias.reyes@tallerlavina.cl",
    nombre: "Matías Reyes Vargas",
    claveHash: "$2b$12$mm/au8sO3fuOWMSX0sbYA.taKIZBQ/6BRa5uL8K8VPtH/wIAEnsUq",
    rol: "PERSONA",
    activa: true
});

db.cuentas.insertOne({
    correo: "contacto@pasteleriabellaitalia.cl",
    nombre: "Pastelería Bella Italia SpA",
    claveHash: "$2b$12$hhRcm8Z4GlAyZuZ1FkI5lOa6Fnre4U5lhBd7dw0glJJRNV2tftPqO",
    rol: "EMPRESA",
    activa: true
});

db.cuentas.insertOne({
    correo: "sebastian.munoz@chocolateriaquillay.cl",
    nombre: "Sebastián Muñoz Castro",
    claveHash: "$2b$12$J0dZBqCoOKmJK3w.9lS41ueIygh0l5NQ6M2FwFQKWs/E/0B9izIh.",
    rol: "PERSONA",
    activa: true
});

db.cuentas.insertOne({
    correo: "benjamin.aliste@mastermartini.cl",
    nombre: "Benjamín Aliste",
    claveHash: "$2b$12$8g4Nb3rlv4JAf.TVzjOL7.kpKuenU.t5VvMjEc1jhHxx8iPvoBbwO",
    rol: "ADMIN",
    activa: true
});

db.cuentas.insertOne({
    correo: "jesus.amaya@mastermartini.cl",
    nombre: "Jesús Amaya",
    claveHash: "$2b$12$dXUiyVw6a0/OxS/HEbS2qexdr83JXnlRDFo4mFvH3jX/G9Uf1ukpm",
    rol: "ADMIN",
    activa: true
});

db.cuentas.insertOne({
    correo: "valentina.rojas@mastermartini.cl",
    nombre: "Valentina Rojas Fuentes",
    claveHash: "$2b$12$2VwoCilZQ3j31mNC6Ipg0O0POaburvF3Pk9mnoYfJDtzmFkTpPYJK",
    rol: "CHEF_INTERNO",
    activa: true
});

db.cuentas.insertOne({
    correo: "camila.soto@mastermartini.cl",
    nombre: "Camila Soto Miranda",
    claveHash: "$2b$12$Z8CM6Pq5MshwIC50gvnOwOaDJz1pY6bQnW2FkhNAUaxOsgFNaJs0m",
    rol: "MARKETING",
    activa: true
});

use('master_martini_usuarios');

db.createCollection('intereses');

db.createCollection('favoritos');

db.createCollection('preferencias');

db.createCollection('suscripciones');

db.createCollection('perfiles');

db.perfiles.insertMany([
    {
        primerNombre: "Matías",
        primerApellido: "Reyes",
        segundoApellido: "Vargas",
        email: "matias.reyes@tallerlavina.cl",
        telefono: "+56968124305",
        comuna: "El Bosque",
        comunaId: 91,
        rutNumero: "18523746",
        rutDv: "K",
        tipoCuenta: "PERSONA",
        tamanoNegocio: "Emprendimiento",
        usuarioId: "matias.reyes@tallerlavina.cl",
        correo: "matias.reyes@tallerlavina.cl",
        nombre: "Matías  Reyes Vargas"
    },
    {
        email: "contacto@pasteleriabellaitalia.cl",
        telefono: "+56973146820",
        comuna: "Providencia",
        comunaId: 118,
        tipoCuenta: "EMPRESA",
        razonSocial: "Pastelería Bella Italia SpA",
        rutNumero: "76921458",
        rutDv: "5",
        giroComercial: "Pastelería y Panadería Artesanal",
        tamanoNegocio: "Pequeño",
        usuarioId: "contacto@pasteleriabellaitalia.cl",
        correo: "contacto@pasteleriabellaitalia.cl",
        nombre: "Pastelería Bella Italia SpA"
    },
    {
        primerNombre: "Sebastián",
        primerApellido: "Muñoz",
        segundoApellido: "Castro",
        email: "sebastian.munoz@chocolateriaquillay.cl",
        telefono: "+56962487103",
        comuna: "El Bosque",
        comunaId: 91,
        rutNumero: "17658342",
        rutDv: "8",
        tipoCuenta: "PERSONA",
        tamanoNegocio: "Emprendimiento",
        usuarioId: "sebastian.munoz@chocolateriaquillay.cl",
        correo: "sebastian.munoz@chocolateriaquillay.cl",
        nombre: "Sebastián  Muñoz Castro"
    },
    {
        primerNombre: "Benjamín",
        primerApellido: "Aliste",
        segundoApellido: "",
        email: "benjamin.aliste@mastermartini.cl",
        telefono: "+56972381640",
        comuna: "Santiago",
        comunaId: 131,
        rutNumero: "18467521",
        rutDv: "8",
        tipoCuenta: "ADMIN",
        usuarioId: "benjamin.aliste@mastermartini.cl",
        correo: "benjamin.aliste@mastermartini.cl",
        nombre: "Benjamín  Aliste"
    },
    {
        primerNombre: "Jesús",
        primerApellido: "Amaya",
        segundoApellido: "",
        email: "jesus.amaya@mastermartini.cl",
        telefono: "+56985479231",
        comuna: "Santiago",
        comunaId: 131,
        rutNumero: "17369842",
        rutDv: "9",
        tipoCuenta: "ADMIN",
        usuarioId: "jesus.amaya@mastermartini.cl",
        correo: "jesus.amaya@mastermartini.cl",
        nombre: "Jesús  Amaya"
    },
    {
        primerNombre: "Valentina",
        primerApellido: "Rojas",
        segundoApellido: "Fuentes",
        email: "valentina.rojas@mastermartini.cl",
        telefono: "+56974812590",
        comuna: "Santiago",
        comunaId: 131,
        rutNumero: "15428973",
        rutDv: "9",
        tipoCuenta: "CHEF_INTERNO",
        usuarioId: "valentina.rojas@mastermartini.cl",
        correo: "valentina.rojas@mastermartini.cl",
        nombre: "Valentina  Rojas Fuentes"
    },
    {
        primerNombre: "Camila",
        primerApellido: "Soto",
        segundoApellido: "Miranda",
        email: "camila.soto@mastermartini.cl",
        telefono: "+56969315824",
        comuna: "Santiago",
        comunaId: 131,
        rutNumero: "16789543",
        rutDv: "3",
        tipoCuenta: "MARKETING",
        usuarioId: "camila.soto@mastermartini.cl",
        correo: "camila.soto@mastermartini.cl",
        nombre: "Camila  Soto Miranda"
    }
]);

db.perfiles.createIndex({ usuarioId: 1 }, { unique: true });

db.perfiles.createIndex({ correo: 1 }, { unique: true });

db.perfiles.createIndex({ rutNumero: 1 }, { unique: true, partialFilterExpression: { rutNumero: { $type: "string", $gt: "" } } });

db.intereses.createIndex({ usuarioId: 1, nombre: 1 }, { unique: true });

db.favoritos.createIndex({ usuarioId: 1, tipo: 1, contenidoId: 1 }, { unique: true });

db.preferencias.createIndex({ usuarioId: 1 }, { unique: true });

use('master_martini_catalogo');

db.createCollection('valoraciones_productos');

db.createCollection('productos');

db.createCollection('categorias_productos');

db.createCollection('productos_empresas');

db.categorias_productos.insertMany([
    {
        nombre: "Aceites para freír"
    },
    {
        nombre: "Bases Gelato & Variegatos"
    },
    {
        nombre: "Bollería congelada"
    },
    {
        nombre: "Chocolates Caravella"
    },
    {
        nombre: "Cremas Decor Up"
    },
    {
        nombre: "Margarinas Máster"
    },
    {
        nombre: "Margarinas y mantecas"
    },
    {
        nombre: "Premezclas de pastelería"
    }
]);

db.productos.insertMany([
    {
        sku: "SKU-MM-1042",
        codigoBarras: "7801234567801",
        nombre: "Caravella Dark Disc 60%",
        linea: "Chocolates Caravella",
        descripcion: "Cobertura de chocolate bitter en formato monedas con 60% de cacao de origen seleccionado. Excelente brillo, quiebre crocante y gran fluidez para moldeo, bombonería y bañado gourmet.",
        formato: "Caja 10x1kg",
        puntoFusion: "34°C - 36°C",
        fluidez: 4,
        idLocal: 1,
        valoracionBase: 4.8,
        categoriaId: db.categorias_productos.findOne({ nombre: "Chocolates Caravella" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1511381939415-e44015466834?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "SKU-MM-1043",
        codigoBarras: "7801234567894",
        nombre: "Caravella Blanco Monedas",
        linea: "Chocolates Caravella",
        descripcion: "Cobertura de chocolate blanco de alta pureza en formato monedas. Perfil lácteo suave, brillo satinado y fluidez equilibrada para ganaches, rellenos y decoraciones finas.",
        formato: "Caja 10x1kg",
        puntoFusion: "32°C - 34°C",
        fluidez: 3,
        idLocal: 2,
        valoracionBase: 4.6,
        categoriaId: db.categorias_productos.findOne({ nombre: "Chocolates Caravella" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1511381939415-e44015466834?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "SKU-MM-2015",
        codigoBarras: "7801234567818",
        nombre: "Crema Vegetal UHT Decor Up 1L",
        linea: "Cremas Decor Up",
        descripcion: "Crema vegetal azucarada de alto rendimiento para batido (4-6°C), relleno y decoración en pastelería fina. Brinda una textura sedosa, volumen estable hasta 3.5 veces y no se corta al incorporar colorantes ni ácidos.",
        formato: "Caja 12x1L",
        puntoFusion: "N/A (Líquido)",
        fluidez: 1,
        idLocal: 3,
        valoracionBase: 4.5,
        categoriaId: db.categorias_productos.findOne({ nombre: "Cremas Decor Up" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1587314168485-3236d6710814?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "SKU-MM-3088",
        codigoBarras: "7801234567825",
        nombre: "Margarina Máster Hojaldre Lámina 2kg",
        linea: "Margarinas Máster",
        descripcion: "Margarina vegetal en láminas especialmente desarrollada para masas hojaldradas, croissants y bollería danesa. Excelente plasticidad para laminado uniforme a 16-18°C sin quebrarse en frío.",
        formato: "Caja 5x2kg",
        puntoFusion: "42°C - 44°C",
        fluidez: 2,
        idLocal: 4,
        valoracionBase: 4.9,
        categoriaId: db.categorias_productos.findOne({ nombre: "Margarinas Máster" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "SKU-MM-3089",
        codigoBarras: "7801234567832",
        nombre: "Margarina Máster Horneo 1kg",
        linea: "Margarinas Máster",
        descripcion: "Margarina de repostería para horneo general, batidos pesados, queques, galletas y masas secas. Gran capacidad de cremado, excelente retención de humedad y delicado aroma a mantequilla.",
        formato: "Caja 10x1kg",
        puntoFusion: "36°C - 38°C",
        fluidez: 2,
        idLocal: 5,
        valoracionBase: 4.3,
        categoriaId: db.categorias_productos.findOne({ nombre: "Margarinas Máster" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "SKU-MM-4103",
        codigoBarras: "7801234567849",
        nombre: "Variegato Amarena Frutos del Bosque",
        linea: "Bases Gelato & Variegatos",
        descripcion: "Salsa artesanal concentrada con guindas amarenas y frutos del bosque seleccionados. Aporte de sabor brillante y acidez equilibrada para veteado de helados y postres semifríos.",
        formato: "Balde 3kg",
        puntoFusion: "N/A (Semilíquido)",
        fluidez: 3,
        idLocal: 6,
        valoracionBase: 4.4,
        categoriaId: db.categorias_productos.findOne({ nombre: "Bases Gelato & Variegatos" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1501443762994-82bd5dace89a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "MM-DEMO-5001",
        codigoBarras: "7801234591011",
        nombre: "Gran Master Hoja",
        linea: "Margarinas y mantecas",
        descripcion: "Margarina de hoja para preparaciones de panadería y pastelería. Formato del catálogo oficial Master Martini Chile.",
        formato: "20 x 1 kg",
        puntoFusion: "Consultar ficha técnica",
        fluidez: 2,
        idLocal: 7,
        valoracionBase: 4.3,
        categoriaId: db.categorias_productos.findOne({ nombre: "Margarinas y mantecas" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "MM-DEMO-5002",
        codigoBarras: "7801234591028",
        nombre: "Gran Master Horneo",
        linea: "Margarinas y mantecas",
        descripcion: "Margarina para productos de horneo y masas de repostería, presente en la línea chilena de margarinas.",
        formato: "20 x 1 kg",
        puntoFusion: "Consultar ficha técnica",
        fluidez: 2,
        idLocal: 8,
        valoracionBase: 4.2,
        categoriaId: db.categorias_productos.findOne({ nombre: "Margarinas y mantecas" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "MM-DEMO-5003",
        codigoBarras: "7801234591035",
        nombre: "Bizcocho Vainilla",
        linea: "Premezclas de pastelería",
        descripcion: "Premezcla para la elaboración de bizcochos de vainilla de uso profesional.",
        formato: "1 x 10 kg",
        puntoFusion: "No aplica",
        fluidez: 1,
        idLocal: 9,
        valoracionBase: 4.7,
        categoriaId: db.categorias_productos.findOne({ nombre: "Premezclas de pastelería" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1501443762994-82bd5dace89a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "MM-DEMO-5004",
        codigoBarras: "7801234591042",
        nombre: "Bizcocho Chocolate",
        linea: "Premezclas de pastelería",
        descripcion: "Premezcla para la elaboración de bizcochos de chocolate de uso profesional.",
        formato: "1 x 10 kg",
        puntoFusion: "No aplica",
        fluidez: 1,
        idLocal: 10,
        valoracionBase: 4.5,
        categoriaId: db.categorias_productos.findOne({ nombre: "Premezclas de pastelería" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1501443762994-82bd5dace89a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "MM-DEMO-5005",
        codigoBarras: "7801234591059",
        nombre: "Casa Giani Croissant Sin Relleno",
        linea: "Bollería congelada",
        descripcion: "Croissant congelado sin relleno para preparar y servir en panaderías y cafeterías.",
        formato: "2 x 30 unidades",
        puntoFusion: "No aplica",
        fluidez: 1,
        idLocal: 11,
        valoracionBase: 4.4,
        categoriaId: db.categorias_productos.findOne({ nombre: "Bollería congelada" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    },
    {
        sku: "MM-DEMO-5006",
        codigoBarras: "7801234591066",
        nombre: "Vita Frit Oleína Palma",
        linea: "Aceites para freír",
        descripcion: "Aceite de la línea Vita Frit, presentado en el catálogo profesional para panadería y pastelería.",
        formato: "4 x 5 L",
        puntoFusion: "No aplica",
        fluidez: 1,
        idLocal: 12,
        valoracionBase: 4.2,
        categoriaId: db.categorias_productos.findOne({ nombre: "Aceites para freír" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1509440159596-0249088772ff?auto=format&fit=crop&w=900&q=85",
        votosBase: 8
    }
]);

db.productos_empresas.insertMany([
    {
        empresaCorreo: "contacto@pasteleriabellaitalia.cl",
        empresaId: "contacto@pasteleriabellaitalia.cl",
        productoSku: "SKU-MM-1042",
        productoId: db.productos.findOne({ sku: "SKU-MM-1042" })._id.toHexString(),
        precioReferencial: 12500,
        observaciones: "Cobertura para bombonería y pastelería."
    },
    {
        empresaCorreo: "contacto@pasteleriabellaitalia.cl",
        empresaId: "contacto@pasteleriabellaitalia.cl",
        productoSku: "SKU-MM-2015",
        productoId: db.productos.findOne({ sku: "SKU-MM-2015" })._id.toHexString(),
        precioReferencial: 7800,
        observaciones: "Formato para decoración y rellenos."
    },
    {
        empresaCorreo: "contacto@pasteleriabellaitalia.cl",
        empresaId: "contacto@pasteleriabellaitalia.cl",
        productoSku: "SKU-MM-3088",
        productoId: db.productos.findOne({ sku: "SKU-MM-3088" })._id.toHexString(),
        precioReferencial: 13900,
        observaciones: "Laminado y elaboración de croissants."
    }
]);

db.productos.createIndex({ sku: 1 }, { unique: true });
db.categorias_productos.createIndex({ nombre: 1 }, { unique: true });
db.productos_empresas.createIndex({ empresaId: 1, productoId: 1 }, { unique: true });

use('master_martini_recetas');

db.createCollection('valoraciones_recetas');

db.createCollection('recetas');

db.createCollection('categorias_recetas');

db.categorias_recetas.insertMany([
    {
        nombre: "Bollería & Hojaldre"
    },
    {
        nombre: "Chocolatería"
    },
    {
        nombre: "Gelatería"
    },
    {
        nombre: "Pastelería Fina"
    }
]);

db.recetas.insertMany([
    {
        titulo: "Croissant Hojaldre Francés",
        categoria: "Bollería & Hojaldre",
        duracionMinutos: 45,
        dificultad: "Avanzada",
        productoEstrella: "Margarina Máster Hojaldre Lámina 2kg",
        ingredientes: "- 500 g Harina de fuerza (W300)\n- 10 g Sal fina\n- 60 g Azúcar rubia\n- 20 g Levadura fresca\n- 140 ml Agua fría\n- 140 ml Leche entera fría\n- 250 g Margarina Máster Hojaldre Lámina 2kg\n- 1 Huevo batido para dorar",
        descripcion: "Elabora croissants de hojaldre francés mediante técnicas de amasado, laminado, fermentación y horneado con Margarina Máster.",
        pasoAPaso: "1. Amasar harina, sal, azúcar, levadura, agua y leche durante 10 minutos hasta lograr masa lisa y homogénea.\n2. Bolear y refrigerar la masa envuelta en film durante 2 horas a 4°C.\n3. Encapsular la placa de Margarina Máster Hojaldre Lámina y realizar 1 pliegue doble y 1 sencillo con 30 min de frío intermedio a 16-18°C.\n4. Estirar a 3.5 mm de espesor y cortar triángulos regulares de 9x25 cm.\n5. Enrollar formando el croissant y fermentar a 26°C por 2 horas hasta duplicar volumen.\n6. Pincelar con huevo batido y hornear a 190°C por 18-20 minutos hasta dorado perfecto.",
        idLocal: 1,
        categoriaId: db.categorias_recetas.findOne({ nombre: "Bollería & Hojaldre" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1400&q=85",
        videoUri: "/api/v1/archivos/video-ejemplo",
        rendimientoPorciones: 10,
        fechaPublicacion: 1789268400000,
        autorUsuarioId: null
    },
    {
        titulo: "Torta Selva Negra con Crema Decor Up",
        categoria: "Pastelería Fina",
        duracionMinutos: 70,
        dificultad: "Media",
        productoEstrella: "Crema Vegetal UHT Decor Up 1L",
        ingredientes: "- 1 Bizcocho de chocolate de 22 cm cortado en 3 discos\n- 600 ml Crema Vegetal UHT Decor Up 1L (bien refrigerada)\n- 250 g Cerezas amarenas en almíbar escurridas\n- 100 ml Almíbar de cerezas aromatizado con licor Kirsch\n- 150 g Virutas de chocolate Caravella Dark Disc 60%",
        descripcion: "Prepara una torta de chocolate con capas de crema, cerezas y un acabado profesional utilizando Crema Decor Up.",
        pasoAPaso: "1. Refrigerar la Crema Vegetal Decor Up a 4°C durante al menos 12 horas antes de montar.\n2. Batir a velocidad media-alta hasta lograr picos firmes y sedosos.\n3. Humedecer el primer disco de bizcocho con el almíbar al Kirsch.\n4. Manguear una generosa capa de Crema Decor Up y distribuir cerezas amarenas.\n5. Repetir con el segundo disco y sellar con la tercera capa.\n6. Cubrir la torta completa con Crema Decor Up y decorar profusamente con virutas de Caravella Dark Disc 60%.",
        idLocal: 2,
        categoriaId: db.categorias_recetas.findOne({ nombre: "Pastelería Fina" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1400&q=85",
        videoUri: "/api/v1/archivos/video-ejemplo",
        rendimientoPorciones: 10,
        fechaPublicacion: 1789959600000,
        autorUsuarioId: null
    },
    {
        titulo: "Bombones Artesanales Rellenos",
        categoria: "Chocolatería",
        duracionMinutos: 60,
        dificultad: "Avanzada",
        productoEstrella: "Caravella Dark Disc 60%",
        ingredientes: "- 400 g Caravella Dark Disc 60%\n- 150 ml Crema Vegetal UHT Decor Up 1L\n- Ralladura fina de 2 naranjas frescas\n- 30 g Glucosa o miel líquida\n- 40 g Mantequilla sin sal\n- Molde de policarbonato para bombones",
        descripcion: "Aprende a templar chocolate, preparar ganache y moldear bombones rellenos con cobertura Caravella.",
        pasoAPaso: "1. Fundir suavemente las monedas de Caravella Dark Disc 60% a 45°C.\n2. Templar en mármol bajando a 28°C y remontar a 31°C para cristalización óptima.\n3. Encintar y vaciar el molde para crear las camisas de chocolate crocantes; refrigerar 10 min.\n4. Hervir Decor Up con la glucosa y ralladura, verter sobre chocolate para ganache suave a 32°C.\n5. Dosificar el relleno en las cavidades y dejar cristalizar 20 minutos.\n6. Sellar la base con chocolate templado restante y desmoldar sobre superficie limpia.",
        idLocal: 3,
        categoriaId: db.categorias_recetas.findOne({ nombre: "Chocolatería" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1548907040-4baa42d10919?w=1400&q=85",
        videoUri: "/api/v1/archivos/video-ejemplo",
        rendimientoPorciones: 10,
        fechaPublicacion: 1789614000000,
        autorUsuarioId: null
    },
    {
        titulo: "Copa Gelato Variegato Amarena",
        categoria: "Gelatería",
        duracionMinutos: 20,
        dificultad: "Fácil",
        productoEstrella: "Variegato Amarena Frutos del Bosque",
        ingredientes: "- 300 g Base de Gelato fior di latte o crema americana\n- 120 g Variegato Amarena Frutos del Bosque\n- 50 g Caravella Blanco Monedas picadas finas\n- Hojas de menta fresca para decorar",
        descripcion: "Presenta una copa de gelato con variegato de amarena, chocolate blanco y un acabado atractivo para el servicio.",
        pasoAPaso: "1. Enfriar las copas de servicio a -12°C durante 20 minutos.\n2. Colocar una base de Variegato Amarena Frutos del Bosque en el fondo de cada copa.\n3. Extraer bolas de gelato artesanal y marmolear con más Variegato usando una espátula en espiral.\n4. Coronar con trozos de Caravella Blanco Monedas y hojas de menta fresca. Servir de inmediato.",
        idLocal: 4,
        categoriaId: db.categorias_recetas.findOne({ nombre: "Gelatería" })._id.toHexString(),
        imagenUri: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=1400&q=85",
        videoUri: "/api/v1/archivos/video-ejemplo",
        rendimientoPorciones: 10,
        fechaPublicacion: 1790218800000,
        autorUsuarioId: null
    }
]);

db.recetas.createIndex({ idLocal: 1 }, { unique: true, sparse: true });
db.categorias_recetas.createIndex({ nombre: 1 }, { unique: true });

use('master_martini_contenidos');

db.createCollection('progreso_modulos');

db.createCollection('valoraciones_contenidos');

db.createCollection('contenidos');

db.createCollection('categorias_contenidos');

db.createCollection('modulos');

db.categorias_contenidos.insertMany([
    {
        nombre: "Bollería"
    },
    {
        nombre: "Chocolatería"
    },
    {
        nombre: "Galletería"
    },
    {
        nombre: "Heladería"
    },
    {
        nombre: "Pastelería"
    }
]);

db.contenidos.insertMany([
    {
        idLocal: 1,
        tipo: "CURSO",
        titulo: "Fundamentos de chocolatería",
        categoria: "Chocolatería",
        descripcion: "Reconoce coberturas, temperaturas de trabajo, templado y aplicaciones para elaborar productos de chocolatería.",
        duracionMinutos: 60,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1548907040-4baa42d10919?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Chocolatería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "",
        videoUri: ""
    },
    {
        idLocal: 2,
        tipo: "CURSO",
        titulo: "Bollería y masas laminadas",
        categoria: "Bollería",
        descripcion: "Aprende a organizar ingredientes, reposos y pliegues para preparar bollería de manera ordenada.",
        duracionMinutos: 90,
        dificultad: "Media",
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Bollería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "",
        videoUri: ""
    },
    {
        idLocal: 3,
        tipo: "CURSO",
        titulo: "Bases de heladería artesanal",
        categoria: "Heladería",
        descripcion: "Conoce los ingredientes, el equilibrio de mezclas y la conservación de helados y gelatos artesanales.",
        duracionMinutos: 50,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Heladería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "",
        videoUri: ""
    },
    {
        idLocal: 4,
        tipo: "CURSO",
        titulo: "Pastelería de vitrina",
        categoria: "Pastelería",
        descripcion: "Revisa técnicas de relleno, decoración y montaje de preparaciones para exhibición en vitrina.",
        duracionMinutos: 75,
        dificultad: "Media",
        imagenUri: "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Pastelería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "",
        videoUri: ""
    },
    {
        idLocal: 5,
        tipo: "VIDEO",
        titulo: "Cómo trabajar una cobertura de chocolate",
        categoria: "Chocolatería",
        descripcion: "Introducción visual al uso de coberturas y utensilios en preparaciones de chocolate.",
        duracionMinutos: 12,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1548907040-4baa42d10919?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Chocolatería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "Antes de comenzar, organiza el termómetro, la espátula, una superficie seca y la cobertura elegida. Identifica el porcentaje de cacao y consulta la curva de trabajo indicada en su ficha técnica.\n\nDurante la preparación observarás cómo fundir en porciones pequeñas, remover sin incorporar humedad y controlar la temperatura. Compara el aspecto de una muestra correctamente templada con una que presenta vetas o pérdida de brillo.\n\nAl finalizar, revisa el desmolde, la contracción y el almacenamiento. Registra qué ajustes de temperatura dieron un mejor resultado para la siguiente elaboración.",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 6,
        tipo: "VIDEO",
        titulo: "Técnicas iniciales de laminado",
        categoria: "Bollería",
        descripcion: "Repaso audiovisual de los conceptos fundamentales de amasado, refrigeración y laminado.",
        duracionMinutos: 15,
        dificultad: "Media",
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Bollería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "Conoce la diferencia entre masa, empaste y vueltas de laminado. Prepara una mesa de trabajo limpia, rodillo, harina de espolvoreo y espacio de refrigeración.\n\nLa sesión aborda el estirado uniforme, la distribución de la materia grasa, el sellado de bordes y los reposos entre pliegues. Identifica cuándo la masa necesita recuperar frío antes de continuar.\n\nComo práctica, compara dos piezas de igual peso y observa cómo influyen las capas, la fermentación y el horneado en su volumen y textura final.",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 7,
        tipo: "VIDEO",
        titulo: "Acabados y decoración de pastelería",
        categoria: "Pastelería",
        descripcion: "Conoce acabados de vitrina, decoración y presentación cuidada de postres.",
        duracionMinutos: 10,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Pastelería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "Prepara el bizcocho, las cremas y los utensilios de decoración. Antes de montar, comprueba la consistencia del relleno, la temperatura de las elaboraciones y el estado de la superficie de trabajo.\n\nPractica el alisado de bordes, la aplicación de manga pastelera y la disposición de elementos decorativos. Procura mantener proporciones regulares y una presentación limpia en cada porción.\n\nPara cerrar, revisa el acabado de vitrina desde distintos ángulos. Evalúa estabilidad, contraste de texturas y condiciones de conservación del producto terminado.",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 8,
        tipo: "CURSO",
        titulo: "Galletas y productos de horneo",
        categoria: "Galletería",
        descripcion: "Conoce mezclas, formado, tiempos de horneado y almacenamiento básico de galletas.",
        duracionMinutos: 45,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Galletería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "",
        videoUri: ""
    },
    {
        idLocal: 9,
        tipo: "VIDEO",
        titulo: "Puntos de batido y estabilidad de cremas",
        categoria: "Pastelería",
        descripcion: "Organiza los materiales de batido, revisa la temperatura de trabajo y compara las texturas de las cremas para relleno y decoración.",
        duracionMinutos: 9,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1488477181946-6428a0291777?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Pastelería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "Reconoce los cambios de textura que aparecen al batir cremas para relleno o decoración. Prepara bol, varillas y termómetro, y comprueba que los utensilios estén limpios y a la temperatura adecuada.\n\nCompara los puntos de batido suave, medio y firme. Observa la formación de surcos, el volumen incorporado y la respuesta de la crema cuando se trabaja durante demasiado tiempo.\n\nAplica el punto elegido a una decoración sencilla y registra qué condiciones favorecieron la estabilidad durante el montaje y el servicio.",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 10,
        tipo: "VIDEO",
        titulo: "Control de fermentación en bollería",
        categoria: "Bollería",
        descripcion: "Aprende a observar la evolución del volumen, la temperatura de fermentación y el punto adecuado de horneado de masas enriquecidas.",
        duracionMinutos: 14,
        dificultad: "Media",
        imagenUri: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Bollería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "Organiza las piezas de bollería con espacio suficiente en bandejas y registra su volumen inicial. Comprueba la temperatura de la masa antes de iniciar la fermentación.\n\nDurante el proceso, observa la expansión de las piezas, la elasticidad de la superficie y la humedad del entorno. Aprende a distinguir una fermentación insuficiente de otra demasiado prolongada.\n\nFinaliza comparando el volumen después del horno, el color de la corteza y la textura interior. Ajusta el tiempo del siguiente lote según los resultados.",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 11,
        tipo: "VIDEO",
        titulo: "Conservación y servicio de gelato",
        categoria: "Heladería",
        descripcion: "Revisa las condiciones de almacenamiento, la textura de servicio y la importancia de evitar variaciones de temperatura.",
        duracionMinutos: 11,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Heladería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "Revisa los criterios de higiene, conservación y control de temperatura para la exposición de gelato. Comprueba las condiciones del equipo y prepara los utensilios de servicio.\n\nObserva la textura antes y después de servir una porción. Identifica cristales, pérdida de cuerpo y variaciones que pueden aparecer al interrumpir la cadena de frío.\n\nComo cierre, analiza la presentación, la rotación del producto y los registros mínimos del lote para mantener una calidad uniforme.",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 12,
        tipo: "VIDEO",
        titulo: "Formado y horneado de galletas",
        categoria: "Galletería",
        descripcion: "Compara pesos de porción, separación en bandejas, tiempos de cocción y señales de enfriamiento antes del envasado.",
        duracionMinutos: 12,
        dificultad: "Básica",
        imagenUri: "https://images.unsplash.com/photo-1499636136210-6f4ee915583e?w=1000&q=85",
        categoriaId: db.categorias_contenidos.findOne({ nombre: "Galletería" })._id.toHexString(),
        publicado: true,
        autorUsuarioId: null,
        contenidoDetallado: "Comienza por definir el peso de cada porción y la separación entre piezas. Prepara bandejas, utensilios y un horno precalentado de acuerdo con la formulación elegida.\n\nCompara cómo cambia la expansión según el tamaño de la porción y su posición en la bandeja. Revisa color, textura de bordes y punto de cocción sin depender únicamente del temporizador.\n\nDeja enfriar sobre rejilla antes de manipular o envasar. Identifica el material de empaque apropiado para preservar la textura y registra las condiciones de conservación.",
        videoUri: "/api/v1/archivos/video-ejemplo"
    }
]);

db.modulos.insertMany([
    {
        idLocal: 101,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 1,
        titulo: "Coberturas y variedades de cacao",
        descripcion: "Identifica el porcentaje de cacao, la proporción de manteca de cacao y el uso recomendado de cada cobertura. Compara color, aroma y textura antes de escoger una aplicación.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-cioccolato/martini-cioccolato-qualita.png/d2197a2ab9f9dfba16db1abcf5a9369a/martini-cioccolato-qualita.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 102,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 2,
        titulo: "Temperaturas y utensilios de templado",
        descripcion: "Prepara termómetro, espátula, recipiente seco y superficie de trabajo. Registra temperaturas de fusión, enfriamiento y aplicación según la ficha del chocolate empleado.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-master/martini-master-qualita2.png/d735c5273db3f1ba45daea4e35925e52/martini-master-qualita2.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 103,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 3,
        titulo: "Fundido seguro del chocolate",
        descripcion: "Trocea la cobertura uniformemente y fúndela con calor suave, sin contacto con agua ni vapor. Remueve y comprueba la temperatura para evitar sobrecalentamiento.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/chi-siamo/tecnici-specializzati2.jpg/191b78cd58453f226f7689675465b717/tecnici-specializzati2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 104,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 4,
        titulo: "Cristalización y brillo",
        descripcion: "Enfría y vuelve a templar una pequeña muestra. Observa el brillo, la contracción y la aparición de vetas. Ajusta la temperatura antes de moldear.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-cioccolato/martini-cioccolato-qualita.png/d2197a2ab9f9dfba16db1abcf5a9369a/martini-cioccolato-qualita.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 105,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 5,
        titulo: "Moldeo, baño y conservación",
        descripcion: "Distribuye el chocolate en moldes secos, elimina burbujas y respeta el enfriamiento. Evalúa el desmolde y conserva las piezas lejos de calor y humedad.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pasticceria2.jpg/399fb5e1f17f466ceae5fded2221df1a/pasticceria2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 106,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 6,
        titulo: "Bombonería y evaluación de acabado",
        descripcion: "Prepara una pieza de bombonería y revisa su brillo, grosor y quiebre. Anota errores frecuentes, posibles causas y una mejora para la siguiente producción.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-master/martini-master-qualita2.png/d735c5273db3f1ba45daea4e35925e52/martini-master-qualita2.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 107,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 7,
        titulo: "Ganaches, emulsiones y rellenos",
        descripcion: "Compara ganaches con distintas proporciones de crema y chocolate. Observa la estabilidad de la emulsión, el punto de aplicación y el comportamiento del relleno durante el reposo.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/margarina-maxime.jpg/d2a8fc2775cc41793895521b9318c536/margarina-maxime.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 108,
        cursoId: db.contenidos.findOne({ idLocal: 1, tipo: "CURSO" })._id.toHexString(),
        orden: 8,
        titulo: "Montaje, conservación y revisión final",
        descripcion: "Monta una selección de piezas, identifica las condiciones de almacenamiento y registra resultados de brillo, sabor, textura y conservación para próximas producciones.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/brik_dessert-mascarpone.png/f6b2081f18d40e4a9dbaf3efa7bfe85f/brik_dessert-mascarpone.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 201,
        cursoId: db.contenidos.findOne({ idLocal: 2, tipo: "CURSO" })._id.toHexString(),
        orden: 1,
        titulo: "Tipos de masas laminadas",
        descripcion: "Distingue masa hojaldrada, danesa y croissant. Reconoce la función de la harina, la grasa de laminado y la fermentación en la estructura final.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-master/brioche-master.png/c85f2bd40fb4b5bf340f9620f53b3f41/brioche-master.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 202,
        cursoId: db.contenidos.findOne({ idLocal: 2, tipo: "CURSO" })._id.toHexString(),
        orden: 2,
        titulo: "Pesaje y preparación de ingredientes",
        descripcion: "Pesa harina, líquidos, sal, azúcar y levadura por separado. Conserva la grasa de laminado a una plasticidad compatible con la masa antes de comenzar.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/margarina-gran-master-e1673450637736.jpg/588f9e5464dd39e9af425f66639296fc/margarina-gran-master-e1673450637736.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 203,
        cursoId: db.contenidos.findOne({ idLocal: 2, tipo: "CURSO" })._id.toHexString(),
        orden: 3,
        titulo: "Amasado y tiempos de reposo",
        descripcion: "Amasa hasta lograr una estructura uniforme sin sobrecalentar. Cubre la masa, controla la temperatura y registra el tiempo de reposo antes de laminar.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/chi-siamo/tecnici-specializzati2.jpg/191b78cd58453f226f7689675465b717/tecnici-specializzati2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 204,
        cursoId: db.contenidos.findOne({ idLocal: 2, tipo: "CURSO" })._id.toHexString(),
        orden: 4,
        titulo: "Pliegues y laminado uniforme",
        descripcion: "Encierra la grasa en la masa y realiza pliegues regulares sobre una superficie enharinada. Refrigera entre vueltas para mantener las capas diferenciadas.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/burro-e1673875052863.jpg/3185175cf221ceff13345c434e832bf2/burro-e1673875052863.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 205,
        cursoId: db.contenidos.findOne({ idLocal: 2, tipo: "CURSO" })._id.toHexString(),
        orden: 5,
        titulo: "Fermentación y control de temperatura",
        descripcion: "Forma piezas del mismo tamaño, distribúyelas con espacio y controla la humedad y la temperatura de fermentación. Observa el volumen sin deshacer las capas.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-master/brioche-master.png/c85f2bd40fb4b5bf340f9620f53b3f41/brioche-master.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 206,
        cursoId: db.contenidos.findOne({ idLocal: 2, tipo: "CURSO" })._id.toHexString(),
        orden: 6,
        titulo: "Horneado y acabado de las piezas",
        descripcion: "Hornea con el equipo precalentado. Comprueba el dorado, la cocción interna y la definición del laminado.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/romea_sfoglia_plus.png/6a949163a568bbd6feaa8b597c8a520a/romea_sfoglia_plus.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 207,
        cursoId: db.contenidos.findOne({ idLocal: 2, tipo: "CURSO" })._id.toHexString(),
        orden: 7,
        titulo: "Enfriamiento, presentación y conservación",
        descripcion: "Enfría sobre rejilla y compara la textura de las piezas antes de exponerlas o envasarlas. Registra condiciones de conservación y recomendaciones de servicio.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/fiorfiore-panificazione-classic_coadiuvanti.png/2ca16749914335247b51a02ad00e98d2/fiorfiore-panificazione-classic_coadiuvanti.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 301,
        cursoId: db.contenidos.findOne({ idLocal: 3, tipo: "CURSO" })._id.toHexString(),
        orden: 1,
        titulo: "Ingredientes de una base de helado",
        descripcion: "Reconoce la función del agua, azúcar, grasa y sólidos lácteos o vegetales en una mezcla de helado. Selecciona ingredientes según la textura buscada.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-gelato/caramello-salato2.jpg/8c1ffe309d250872c8335a30cb83c5d3/caramello-salato2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 302,
        cursoId: db.contenidos.findOne({ idLocal: 3, tipo: "CURSO" })._id.toHexString(),
        orden: 2,
        titulo: "Equilibrio de sólidos y líquidos",
        descripcion: "Pesa cada ingrediente y compara una base muy dulce con otra equilibrada. Considera cómo cambian la consistencia y la congelación según los sólidos totales.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/dessert-panna-cotta.jpg/b0d2ec4436f789063901540bf45df828/dessert-panna-cotta.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 303,
        cursoId: db.contenidos.findOne({ idLocal: 3, tipo: "CURSO" })._id.toHexString(),
        orden: 3,
        titulo: "Pasteurización de la mezcla",
        descripcion: "Mezcla los componentes y controla la pasteurización con el equipo adecuado. Aplica los procedimientos de higiene y seguridad alimentaria del establecimiento.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/chi-siamo/tecnici-specializzati2.jpg/191b78cd58453f226f7689675465b717/tecnici-specializzati2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 304,
        cursoId: db.contenidos.findOne({ idLocal: 3, tipo: "CURSO" })._id.toHexString(),
        orden: 4,
        titulo: "Maduración y mantecación",
        descripcion: "Enfría la base y respeta su tiempo de maduración. Introduce la mezcla en el equipo y observa cómo incorpora aire y desarrolla cuerpo durante la mantecación.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-gelato/caramello-salato2.jpg/8c1ffe309d250872c8335a30cb83c5d3/caramello-salato2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 305,
        cursoId: db.contenidos.findOne({ idLocal: 3, tipo: "CURSO" })._id.toHexString(),
        orden: 5,
        titulo: "Variegatos, servicio y conservación del gelato",
        descripcion: "Agrega el variegato en capas sin homogeneizar por completo. Sirve una muestra, evalúa textura y presentación, y registra las condiciones de conservación y cadena de frío.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pasticceria2.jpg/399fb5e1f17f466ceae5fded2221df1a/pasticceria2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 401,
        cursoId: db.contenidos.findOne({ idLocal: 4, tipo: "CURSO" })._id.toHexString(),
        orden: 1,
        titulo: "Planificación de una vitrina",
        descripcion: "Organiza una vitrina con variedad de tamaños, sabores y texturas. Considera rotación, alérgenos, temperatura de exhibición y facilidad de servicio.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pasticceria2.jpg/399fb5e1f17f466ceae5fded2221df1a/pasticceria2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 402,
        cursoId: db.contenidos.findOne({ idLocal: 4, tipo: "CURSO" })._id.toHexString(),
        orden: 2,
        titulo: "Bases de bizcochos y cremas",
        descripcion: "Prepara una base de bizcocho uniforme y selecciona una crema compatible. Registra proporciones y controla el punto de batido para evitar pérdida de volumen.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/margarina-maxime.jpg/d2a8fc2775cc41793895521b9318c536/margarina-maxime.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 403,
        cursoId: db.contenidos.findOne({ idLocal: 4, tipo: "CURSO" })._id.toHexString(),
        orden: 3,
        titulo: "Rellenos y combinaciones de sabores",
        descripcion: "Combina rellenos con acidez, dulzor y textura equilibradas. Distribuye las capas de forma regular y evita exceso de humedad en la estructura.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/brik_dessert-mascarpone.png/f6b2081f18d40e4a9dbaf3efa7bfe85f/brik_dessert-mascarpone.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 404,
        cursoId: db.contenidos.findOne({ idLocal: 4, tipo: "CURSO" })._id.toHexString(),
        orden: 4,
        titulo: "Montaje y estabilidad de postres",
        descripcion: "Monta el postre con aros o moldes y comprueba su estabilidad antes de desmoldar. Usa reposos de frío cuando sean necesarios para fijar las capas.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/brik-dessert-crema-catalana.png/f2226da3e2eb0ef7abf9d4c49285d1b0/brik-dessert-crema-catalana.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 405,
        cursoId: db.contenidos.findOne({ idLocal: 4, tipo: "CURSO" })._id.toHexString(),
        orden: 5,
        titulo: "Decoración y presentación",
        descripcion: "Practica alisado, manga y acabados de superficie. Mantén una presentación limpia, bordes definidos y porciones visualmente consistentes.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-cioccolato/martini-cioccolato-qualita.png/d2197a2ab9f9dfba16db1abcf5a9369a/martini-cioccolato-qualita.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 406,
        cursoId: db.contenidos.findOne({ idLocal: 4, tipo: "CURSO" })._id.toHexString(),
        orden: 6,
        titulo: "Conservación y exhibición",
        descripcion: "Elige envase, temperatura y tiempo de exposición adecuados al tipo de postre. Registra la fecha de elaboración y revisa la presentación antes de exhibir.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/brik_dessert-creme_caramel_v01-copia_sn-2.png/1b4b3838fc5216033d528b6d40a9740e/brik_dessert-creme_caramel_v01-copia_sn-2.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 801,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 1,
        titulo: "Introducción a las masas de galletas",
        descripcion: "Distingue galletas crocantes, blandas y de masa batida. Identifica cómo influyen el azúcar, la grasa y el tiempo de mezclado en el resultado.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-master/martini-master-qualita2.png/d735c5273db3f1ba45daea4e35925e52/martini-master-qualita2.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 802,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 2,
        titulo: "Selección y pesado de ingredientes",
        descripcion: "Pesa todos los ingredientes y mantenlos ordenados. Comprueba fechas de uso, temperatura de los ingredientes y condiciones del equipo.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/margarina-gioia.jpg/a9b52dc1f34b7aef6015d8c73860024e/margarina-gioia.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 803,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 3,
        titulo: "Métodos de mezclado y batido",
        descripcion: "Mezcla primero los ingredientes según el método de la receta. Evita trabajar en exceso la masa y registra su consistencia antes del reposo.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/chi-siamo/tecnici-specializzati2.jpg/191b78cd58453f226f7689675465b717/tecnici-specializzati2.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 804,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 4,
        titulo: "Formado y distribución en bandejas",
        descripcion: "Divide porciones del mismo peso y deja separación suficiente entre piezas. Utiliza bandejas y papel adecuados para lograr un horneado regular.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-master/martini-master-qualita2.png/d735c5273db3f1ba45daea4e35925e52/martini-master-qualita2.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 805,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 5,
        titulo: "Temperaturas y tiempos de horneado",
        descripcion: "Precalienta el horno y controla tiempo, color y textura. Compara una muestra del centro y otra del borde de la bandeja para comprobar uniformidad.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/pages/martini-master/brioche-master.png/c85f2bd40fb4b5bf340f9620f53b3f41/brioche-master.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 806,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 6,
        titulo: "Enfriamiento, envasado y conservación",
        descripcion: "Enfría las galletas completamente antes de envasar. Selecciona un recipiente que conserve la textura y registra el lote y la fecha de elaboración.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/romea_sfoglia_plus.png/6a949163a568bbd6feaa8b597c8a520a/romea_sfoglia_plus.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 807,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 7,
        titulo: "Variaciones de masa y control de porciones",
        descripcion: "Prueba una variación de materia grasa o tamaño de porción y compara sus efectos sobre el diámetro, la textura y el rendimiento del lote.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/margarina-gioia.jpg/a9b52dc1f34b7aef6015d8c73860024e/margarina-gioia.jpg",
        videoUri: "/api/v1/archivos/video-ejemplo"
    },
    {
        idLocal: 808,
        cursoId: db.contenidos.findOne({ idLocal: 8, tipo: "CURSO" })._id.toHexString(),
        orden: 8,
        titulo: "Trazabilidad, lote y evaluación del producto",
        descripcion: "Controla el peso final, el etiquetado y las condiciones de almacenamiento. Registra el resultado de una evaluación sensorial y define una mejora para la próxima producción.",
        imagenUri: "https://www.martiniprofessional.cl/img/containers/assets/products/martini-master/fiorfiore-panificazione-classic_coadiuvanti.png/2ca16749914335247b51a02ad00e98d2/fiorfiore-panificazione-classic_coadiuvanti.png",
        videoUri: "/api/v1/archivos/video-ejemplo"
    }
]);

db.contenidos.createIndex({ idLocal: 1 }, { unique: true, sparse: true });
db.categorias_contenidos.createIndex({ nombre: 1 }, { unique: true });
db.modulos.createIndex({ cursoId: 1, orden: 1 }, { unique: true });

use('master_martini_ubicaciones');

db.createCollection('empresas');

db.createCollection('puntos_venta');

db.createCollection('regiones');

db.createCollection('comunas');

db.regiones.insertMany([
    {
        idLocal: 1,
        nombre: "Región de Arica y Parinacota"
    },
    {
        idLocal: 2,
        nombre: "Región de Tarapacá"
    },
    {
        idLocal: 3,
        nombre: "Región de Antofagasta"
    },
    {
        idLocal: 4,
        nombre: "Región de Atacama"
    },
    {
        idLocal: 5,
        nombre: "Región de Coquimbo"
    },
    {
        idLocal: 6,
        nombre: "Región de Valparaíso"
    },
    {
        idLocal: 7,
        nombre: "Región Metropolitana de Santiago"
    },
    {
        idLocal: 8,
        nombre: "Región del Libertador General Bernardo O'Higgins"
    },
    {
        idLocal: 9,
        nombre: "Región del Maule"
    },
    {
        idLocal: 10,
        nombre: "Región de Ñuble"
    },
    {
        idLocal: 11,
        nombre: "Región del Biobío"
    },
    {
        idLocal: 12,
        nombre: "Región de La Araucanía"
    },
    {
        idLocal: 13,
        nombre: "Región de Los Ríos"
    },
    {
        idLocal: 14,
        nombre: "Región de Los Lagos"
    },
    {
        idLocal: 15,
        nombre: "Región de Aysén"
    },
    {
        idLocal: 16,
        nombre: "Región de Magallanes y de la Antártica Chilena"
    }
]);

db.comunas.insertMany([
    {
        idLocal: 1,
        regionId: 1,
        region: "Región de Arica y Parinacota",
        nombre: "Arica"
    },
    {
        idLocal: 2,
        regionId: 1,
        region: "Región de Arica y Parinacota",
        nombre: "Camarones"
    },
    {
        idLocal: 3,
        regionId: 1,
        region: "Región de Arica y Parinacota",
        nombre: "Putre"
    },
    {
        idLocal: 4,
        regionId: 1,
        region: "Región de Arica y Parinacota",
        nombre: "General Lagos"
    },
    {
        idLocal: 5,
        regionId: 2,
        region: "Región de Tarapacá",
        nombre: "Iquique"
    },
    {
        idLocal: 6,
        regionId: 2,
        region: "Región de Tarapacá",
        nombre: "Alto Hospicio"
    },
    {
        idLocal: 7,
        regionId: 2,
        region: "Región de Tarapacá",
        nombre: "Pozo Almonte"
    },
    {
        idLocal: 8,
        regionId: 2,
        region: "Región de Tarapacá",
        nombre: "Camiña"
    },
    {
        idLocal: 9,
        regionId: 2,
        region: "Región de Tarapacá",
        nombre: "Colchane"
    },
    {
        idLocal: 10,
        regionId: 2,
        region: "Región de Tarapacá",
        nombre: "Huara"
    },
    {
        idLocal: 11,
        regionId: 2,
        region: "Región de Tarapacá",
        nombre: "Pica"
    },
    {
        idLocal: 12,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "Antofagasta"
    },
    {
        idLocal: 13,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "Mejillones"
    },
    {
        idLocal: 14,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "Sierra Gorda"
    },
    {
        idLocal: 15,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "Taltal"
    },
    {
        idLocal: 16,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "Calama"
    },
    {
        idLocal: 17,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "Ollagüe"
    },
    {
        idLocal: 18,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "San Pedro de Atacama"
    },
    {
        idLocal: 19,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "Tocopilla"
    },
    {
        idLocal: 20,
        regionId: 3,
        region: "Región de Antofagasta",
        nombre: "María Elena"
    },
    {
        idLocal: 21,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Copiapó"
    },
    {
        idLocal: 22,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Caldera"
    },
    {
        idLocal: 23,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Tierra Amarilla"
    },
    {
        idLocal: 24,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Chañaral"
    },
    {
        idLocal: 25,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Diego de Almagro"
    },
    {
        idLocal: 26,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Vallenar"
    },
    {
        idLocal: 27,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Alto del Carmen"
    },
    {
        idLocal: 28,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Freirina"
    },
    {
        idLocal: 29,
        regionId: 4,
        region: "Región de Atacama",
        nombre: "Huasco"
    },
    {
        idLocal: 30,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "La Serena"
    },
    {
        idLocal: 31,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Coquimbo"
    },
    {
        idLocal: 32,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Andacollo"
    },
    {
        idLocal: 33,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "La Higuera"
    },
    {
        idLocal: 34,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Paihuano"
    },
    {
        idLocal: 35,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Vicuña"
    },
    {
        idLocal: 36,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Illapel"
    },
    {
        idLocal: 37,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Canela"
    },
    {
        idLocal: 38,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Los Vilos"
    },
    {
        idLocal: 39,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Salamanca"
    },
    {
        idLocal: 40,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Ovalle"
    },
    {
        idLocal: 41,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Combarbalá"
    },
    {
        idLocal: 42,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Monte Patria"
    },
    {
        idLocal: 43,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Punitaqui"
    },
    {
        idLocal: 44,
        regionId: 5,
        region: "Región de Coquimbo",
        nombre: "Río Hurtado"
    },
    {
        idLocal: 45,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Valparaíso"
    },
    {
        idLocal: 46,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Casablanca"
    },
    {
        idLocal: 47,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Concón"
    },
    {
        idLocal: 48,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Juan Fernández"
    },
    {
        idLocal: 49,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Puchuncaví"
    },
    {
        idLocal: 50,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Quintero"
    },
    {
        idLocal: 51,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Viña del Mar"
    },
    {
        idLocal: 52,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Isla de Pascua"
    },
    {
        idLocal: 53,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Los Andes"
    },
    {
        idLocal: 54,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Calle Larga"
    },
    {
        idLocal: 55,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Rinconada"
    },
    {
        idLocal: 56,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "San Esteban"
    },
    {
        idLocal: 57,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "La Ligua"
    },
    {
        idLocal: 58,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Cabildo"
    },
    {
        idLocal: 59,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Papudo"
    },
    {
        idLocal: 60,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Petorca"
    },
    {
        idLocal: 61,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Zapallar"
    },
    {
        idLocal: 62,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Quillota"
    },
    {
        idLocal: 63,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Calera"
    },
    {
        idLocal: 64,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Hijuelas"
    },
    {
        idLocal: 65,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "La Cruz"
    },
    {
        idLocal: 66,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Nogales"
    },
    {
        idLocal: 67,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "San Antonio"
    },
    {
        idLocal: 68,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Algarrobo"
    },
    {
        idLocal: 69,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Cartagena"
    },
    {
        idLocal: 70,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "El Quisco"
    },
    {
        idLocal: 71,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "El Tabo"
    },
    {
        idLocal: 72,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Santo Domingo"
    },
    {
        idLocal: 73,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "San Felipe"
    },
    {
        idLocal: 74,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Catemu"
    },
    {
        idLocal: 75,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Llaillay"
    },
    {
        idLocal: 76,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Panquehue"
    },
    {
        idLocal: 77,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Putaendo"
    },
    {
        idLocal: 78,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Santa María"
    },
    {
        idLocal: 79,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Quilpué"
    },
    {
        idLocal: 80,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Limache"
    },
    {
        idLocal: 81,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Olmué"
    },
    {
        idLocal: 82,
        regionId: 6,
        region: "Región de Valparaíso",
        nombre: "Villa Alemana"
    },
    {
        idLocal: 83,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Alhué"
    },
    {
        idLocal: 84,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Buin"
    },
    {
        idLocal: 85,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Calera de Tango"
    },
    {
        idLocal: 86,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Cerrillos"
    },
    {
        idLocal: 87,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Cerro Navia"
    },
    {
        idLocal: 88,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Colina"
    },
    {
        idLocal: 89,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Conchalí"
    },
    {
        idLocal: 90,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Curacaví"
    },
    {
        idLocal: 91,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "El Bosque"
    },
    {
        idLocal: 92,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "El Monte"
    },
    {
        idLocal: 93,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Estación Central"
    },
    {
        idLocal: 94,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Huechuraba"
    },
    {
        idLocal: 95,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Independencia"
    },
    {
        idLocal: 96,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Isla de Maipo"
    },
    {
        idLocal: 97,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "La Cisterna"
    },
    {
        idLocal: 98,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "La Florida"
    },
    {
        idLocal: 99,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "La Granja"
    },
    {
        idLocal: 100,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "La Pintana"
    },
    {
        idLocal: 101,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "La Reina"
    },
    {
        idLocal: 102,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Lampa"
    },
    {
        idLocal: 103,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Las Condes"
    },
    {
        idLocal: 104,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Lo Barnechea"
    },
    {
        idLocal: 105,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Lo Espejo"
    },
    {
        idLocal: 106,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Lo Prado"
    },
    {
        idLocal: 107,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Macul"
    },
    {
        idLocal: 108,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Maipú"
    },
    {
        idLocal: 109,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "María Pinto"
    },
    {
        idLocal: 110,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Melipilla"
    },
    {
        idLocal: 111,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Ñuñoa"
    },
    {
        idLocal: 112,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Padre Hurtado"
    },
    {
        idLocal: 113,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Paine"
    },
    {
        idLocal: 114,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Pedro Aguirre Cerda"
    },
    {
        idLocal: 115,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Peñaflor"
    },
    {
        idLocal: 116,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Peñalolén"
    },
    {
        idLocal: 117,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Pirque"
    },
    {
        idLocal: 118,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Providencia"
    },
    {
        idLocal: 119,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Pudahuel"
    },
    {
        idLocal: 120,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Puente Alto"
    },
    {
        idLocal: 121,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Quilicura"
    },
    {
        idLocal: 122,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Quinta Normal"
    },
    {
        idLocal: 123,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Recoleta"
    },
    {
        idLocal: 124,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Renca"
    },
    {
        idLocal: 125,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "San Bernardo"
    },
    {
        idLocal: 126,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "San Joaquín"
    },
    {
        idLocal: 127,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "San José de Maipo"
    },
    {
        idLocal: 128,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "San Miguel"
    },
    {
        idLocal: 129,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "San Pedro"
    },
    {
        idLocal: 130,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "San Ramón"
    },
    {
        idLocal: 131,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Santiago"
    },
    {
        idLocal: 132,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Talagante"
    },
    {
        idLocal: 133,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Tiltil"
    },
    {
        idLocal: 134,
        regionId: 7,
        region: "Región Metropolitana de Santiago",
        nombre: "Vitacura"
    },
    {
        idLocal: 135,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Rancagua"
    },
    {
        idLocal: 136,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Codegua"
    },
    {
        idLocal: 137,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Coinco"
    },
    {
        idLocal: 138,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Coltauco"
    },
    {
        idLocal: 139,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Doñihue"
    },
    {
        idLocal: 140,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Graneros"
    },
    {
        idLocal: 141,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Las Cabras"
    },
    {
        idLocal: 142,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Machalí"
    },
    {
        idLocal: 143,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Malloa"
    },
    {
        idLocal: 144,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Mostazal"
    },
    {
        idLocal: 145,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Olivar"
    },
    {
        idLocal: 146,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Peumo"
    },
    {
        idLocal: 147,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Pichidegua"
    },
    {
        idLocal: 148,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Quinta de Tilcoco"
    },
    {
        idLocal: 149,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Rengo"
    },
    {
        idLocal: 150,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Requínoa"
    },
    {
        idLocal: 151,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "San Vicente"
    },
    {
        idLocal: 152,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Pichilemu"
    },
    {
        idLocal: 153,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "La Estrella"
    },
    {
        idLocal: 154,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Litueche"
    },
    {
        idLocal: 155,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Marchihue"
    },
    {
        idLocal: 156,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Navidad"
    },
    {
        idLocal: 157,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Paredones"
    },
    {
        idLocal: 158,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "San Fernando"
    },
    {
        idLocal: 159,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Chépica"
    },
    {
        idLocal: 160,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Chimbarongo"
    },
    {
        idLocal: 161,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Lolol"
    },
    {
        idLocal: 162,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Nancagua"
    },
    {
        idLocal: 163,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Palmilla"
    },
    {
        idLocal: 164,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Peralillo"
    },
    {
        idLocal: 165,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Placilla"
    },
    {
        idLocal: 166,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Pumanque"
    },
    {
        idLocal: 167,
        regionId: 8,
        region: "Región del Libertador General Bernardo O'Higgins",
        nombre: "Santa Cruz"
    },
    {
        idLocal: 168,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Talca"
    },
    {
        idLocal: 169,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Constitución"
    },
    {
        idLocal: 170,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Curepto"
    },
    {
        idLocal: 171,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Empedrado"
    },
    {
        idLocal: 172,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Maule"
    },
    {
        idLocal: 173,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Pelarco"
    },
    {
        idLocal: 174,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Pencahue"
    },
    {
        idLocal: 175,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Río Claro"
    },
    {
        idLocal: 176,
        regionId: 9,
        region: "Región del Maule",
        nombre: "San Clemente"
    },
    {
        idLocal: 177,
        regionId: 9,
        region: "Región del Maule",
        nombre: "San Rafael"
    },
    {
        idLocal: 178,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Cauquenes"
    },
    {
        idLocal: 179,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Chanco"
    },
    {
        idLocal: 180,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Pelluhue"
    },
    {
        idLocal: 181,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Curicó"
    },
    {
        idLocal: 182,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Hualañé"
    },
    {
        idLocal: 183,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Licantén"
    },
    {
        idLocal: 184,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Molina"
    },
    {
        idLocal: 185,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Rauco"
    },
    {
        idLocal: 186,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Romeral"
    },
    {
        idLocal: 187,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Sagrada Familia"
    },
    {
        idLocal: 188,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Teno"
    },
    {
        idLocal: 189,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Vichuquén"
    },
    {
        idLocal: 190,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Linares"
    },
    {
        idLocal: 191,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Colbún"
    },
    {
        idLocal: 192,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Longaví"
    },
    {
        idLocal: 193,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Parral"
    },
    {
        idLocal: 194,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Retiro"
    },
    {
        idLocal: 195,
        regionId: 9,
        region: "Región del Maule",
        nombre: "San Javier"
    },
    {
        idLocal: 196,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Villa Alegre"
    },
    {
        idLocal: 197,
        regionId: 9,
        region: "Región del Maule",
        nombre: "Yerbas Buenas"
    },
    {
        idLocal: 198,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Chillán"
    },
    {
        idLocal: 199,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Bulnes"
    },
    {
        idLocal: 200,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Chillán Viejo"
    },
    {
        idLocal: 201,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "El Carmen"
    },
    {
        idLocal: 202,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Pemuco"
    },
    {
        idLocal: 203,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Pinto"
    },
    {
        idLocal: 204,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Quillón"
    },
    {
        idLocal: 205,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "San Ignacio"
    },
    {
        idLocal: 206,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Yungay"
    },
    {
        idLocal: 207,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Quirihue"
    },
    {
        idLocal: 208,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Cobquecura"
    },
    {
        idLocal: 209,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Coelemu"
    },
    {
        idLocal: 210,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Ninhue"
    },
    {
        idLocal: 211,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Portezuelo"
    },
    {
        idLocal: 212,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Ránquil"
    },
    {
        idLocal: 213,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Trehuaco"
    },
    {
        idLocal: 214,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "San Carlos"
    },
    {
        idLocal: 215,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Coihueco"
    },
    {
        idLocal: 216,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "Ñiquén"
    },
    {
        idLocal: 217,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "San Fabián"
    },
    {
        idLocal: 218,
        regionId: 10,
        region: "Región de Ñuble",
        nombre: "San Nicolás"
    },
    {
        idLocal: 219,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Concepción"
    },
    {
        idLocal: 220,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Coronel"
    },
    {
        idLocal: 221,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Chiguayante"
    },
    {
        idLocal: 222,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Florida"
    },
    {
        idLocal: 223,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Hualqui"
    },
    {
        idLocal: 224,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Lota"
    },
    {
        idLocal: 225,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Penco"
    },
    {
        idLocal: 226,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "San Pedro de la Paz"
    },
    {
        idLocal: 227,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Santa Juana"
    },
    {
        idLocal: 228,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Talcahuano"
    },
    {
        idLocal: 229,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Tomé"
    },
    {
        idLocal: 230,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Hualpén"
    },
    {
        idLocal: 231,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Lebu"
    },
    {
        idLocal: 232,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Arauco"
    },
    {
        idLocal: 233,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Cañete"
    },
    {
        idLocal: 234,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Contulmo"
    },
    {
        idLocal: 235,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Curanilahue"
    },
    {
        idLocal: 236,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Los Álamos"
    },
    {
        idLocal: 237,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Tirúa"
    },
    {
        idLocal: 238,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Los Ángeles"
    },
    {
        idLocal: 239,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Antuco"
    },
    {
        idLocal: 240,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Cabrero"
    },
    {
        idLocal: 241,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Laja"
    },
    {
        idLocal: 242,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Mulchén"
    },
    {
        idLocal: 243,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Nacimiento"
    },
    {
        idLocal: 244,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Negrete"
    },
    {
        idLocal: 245,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Quilaco"
    },
    {
        idLocal: 246,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Quilleco"
    },
    {
        idLocal: 247,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "San Rosendo"
    },
    {
        idLocal: 248,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Santa Bárbara"
    },
    {
        idLocal: 249,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Tucapel"
    },
    {
        idLocal: 250,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Yumbel"
    },
    {
        idLocal: 251,
        regionId: 11,
        region: "Región del Biobío",
        nombre: "Alto Biobío"
    },
    {
        idLocal: 252,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Temuco"
    },
    {
        idLocal: 253,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Carahue"
    },
    {
        idLocal: 254,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Cunco"
    },
    {
        idLocal: 255,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Curarrehue"
    },
    {
        idLocal: 256,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Freire"
    },
    {
        idLocal: 257,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Galvarino"
    },
    {
        idLocal: 258,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Gorbea"
    },
    {
        idLocal: 259,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Lautaro"
    },
    {
        idLocal: 260,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Loncoche"
    },
    {
        idLocal: 261,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Melipeuco"
    },
    {
        idLocal: 262,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Nueva Imperial"
    },
    {
        idLocal: 263,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Padre Las Casas"
    },
    {
        idLocal: 264,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Perquenco"
    },
    {
        idLocal: 265,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Pitrufquén"
    },
    {
        idLocal: 266,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Pucón"
    },
    {
        idLocal: 267,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Saavedra"
    },
    {
        idLocal: 268,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Teodoro Schmidt"
    },
    {
        idLocal: 269,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Toltén"
    },
    {
        idLocal: 270,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Vilcún"
    },
    {
        idLocal: 271,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Villarrica"
    },
    {
        idLocal: 272,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Cholchol"
    },
    {
        idLocal: 273,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Angol"
    },
    {
        idLocal: 274,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Collipulli"
    },
    {
        idLocal: 275,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Curacautín"
    },
    {
        idLocal: 276,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Ercilla"
    },
    {
        idLocal: 277,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Lonquimay"
    },
    {
        idLocal: 278,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Los Sauces"
    },
    {
        idLocal: 279,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Lumaco"
    },
    {
        idLocal: 280,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Purén"
    },
    {
        idLocal: 281,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Renaico"
    },
    {
        idLocal: 282,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Traiguén"
    },
    {
        idLocal: 283,
        regionId: 12,
        region: "Región de La Araucanía",
        nombre: "Victoria"
    },
    {
        idLocal: 284,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Valdivia"
    },
    {
        idLocal: 285,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Corral"
    },
    {
        idLocal: 286,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Lanco"
    },
    {
        idLocal: 287,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Los Lagos"
    },
    {
        idLocal: 288,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Máfil"
    },
    {
        idLocal: 289,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Mariquina"
    },
    {
        idLocal: 290,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Paillaco"
    },
    {
        idLocal: 291,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Panguipulli"
    },
    {
        idLocal: 292,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "La Unión"
    },
    {
        idLocal: 293,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Futrono"
    },
    {
        idLocal: 294,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Lago Ranco"
    },
    {
        idLocal: 295,
        regionId: 13,
        region: "Región de Los Ríos",
        nombre: "Río Bueno"
    },
    {
        idLocal: 296,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Puerto Montt"
    },
    {
        idLocal: 297,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Calbuco"
    },
    {
        idLocal: 298,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Cochamó"
    },
    {
        idLocal: 299,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Fresia"
    },
    {
        idLocal: 300,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Frutillar"
    },
    {
        idLocal: 301,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Los Muermos"
    },
    {
        idLocal: 302,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Llanquihue"
    },
    {
        idLocal: 303,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Maullín"
    },
    {
        idLocal: 304,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Puerto Varas"
    },
    {
        idLocal: 305,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Castro"
    },
    {
        idLocal: 306,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Ancud"
    },
    {
        idLocal: 307,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Chonchi"
    },
    {
        idLocal: 308,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Curaco de Vélez"
    },
    {
        idLocal: 309,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Dalcahue"
    },
    {
        idLocal: 310,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Puqueldón"
    },
    {
        idLocal: 311,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Queilén"
    },
    {
        idLocal: 312,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Quellón"
    },
    {
        idLocal: 313,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Quemchi"
    },
    {
        idLocal: 314,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Quinchao"
    },
    {
        idLocal: 315,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Osorno"
    },
    {
        idLocal: 316,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Puerto Octay"
    },
    {
        idLocal: 317,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Purranque"
    },
    {
        idLocal: 318,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Puyehue"
    },
    {
        idLocal: 319,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Río Negro"
    },
    {
        idLocal: 320,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "San Juan de la Costa"
    },
    {
        idLocal: 321,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "San Pablo"
    },
    {
        idLocal: 322,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Chaitén"
    },
    {
        idLocal: 323,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Futaleufú"
    },
    {
        idLocal: 324,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Hualaihué"
    },
    {
        idLocal: 325,
        regionId: 14,
        region: "Región de Los Lagos",
        nombre: "Palena"
    },
    {
        idLocal: 326,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Coyhaique"
    },
    {
        idLocal: 327,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Lago Verde"
    },
    {
        idLocal: 328,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Aysén"
    },
    {
        idLocal: 329,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Cisnes"
    },
    {
        idLocal: 330,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Guaitecas"
    },
    {
        idLocal: 331,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Cochrane"
    },
    {
        idLocal: 332,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "O'Higgins"
    },
    {
        idLocal: 333,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Tortel"
    },
    {
        idLocal: 334,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Chile Chico"
    },
    {
        idLocal: 335,
        regionId: 15,
        region: "Región de Aysén",
        nombre: "Río Ibáñez"
    },
    {
        idLocal: 336,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Punta Arenas"
    },
    {
        idLocal: 337,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Laguna Blanca"
    },
    {
        idLocal: 338,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Río Verde"
    },
    {
        idLocal: 339,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "San Gregorio"
    },
    {
        idLocal: 340,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Cabo de Hornos"
    },
    {
        idLocal: 341,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Antártica"
    },
    {
        idLocal: 342,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Porvenir"
    },
    {
        idLocal: 343,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Primavera"
    },
    {
        idLocal: 344,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Timaukel"
    },
    {
        idLocal: 345,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Natales"
    },
    {
        idLocal: 346,
        regionId: 16,
        region: "Región de Magallanes y de la Antártica Chilena",
        nombre: "Torres del Paine"
    }
]);

db.puntos_venta.insertMany([
    {
        idLocal: 1,
        empresaId: null,
        nombre: "Express de Líder Manuel Montt",
        direccion: "Av. Manuel Montt 80",
        comuna: "Providencia",
        latitud: -33.42935,
        longitud: -70.61973,
        telefono: "600 600 9191"
    },
    {
        idLocal: 2,
        empresaId: null,
        nombre: "Express de Líder Nueva Providencia",
        direccion: "Av. Nueva Providencia 2249",
        comuna: "Providencia",
        latitud: -33.42282,
        longitud: -70.60853,
        telefono: "600 600 9191"
    },
    {
        idLocal: 3,
        empresaId: null,
        nombre: "Supermercado Santa Isabel Portugal",
        direccion: "Portugal 112",
        comuna: "Santiago",
        latitud: -33.4435,
        longitud: -70.6385,
        telefono: "600 400 3000"
    },
    {
        idLocal: 4,
        empresaId: null,
        nombre: "Supermercado Santa Isabel Bustamante",
        direccion: "Av. Vicuña Mackenna 1048",
        comuna: "Ñuñoa",
        latitud: -33.4551439,
        longitud: -70.6297232,
        telefono: "600 400 3000"
    },
    {
        idLocal: 5,
        empresaId: null,
        nombre: "Supermercado Unimarc Manuel Montt",
        direccion: "Av. Manuel Montt 1097",
        comuna: "Providencia",
        latitud: -33.4379894,
        longitud: -70.6159936,
        telefono: "600 600 0025"
    },
    {
        idLocal: 6,
        empresaId: null,
        nombre: "Supermercado Unimarc Diego Portales",
        direccion: "Av. Portugal 56",
        comuna: "Santiago",
        latitud: -33.44093,
        longitud: -70.63964,
        telefono: "600 600 0025"
    },
    {
        idLocal: 7,
        empresaId: null,
        nombre: "Master Martini Chile (Casa Matriz)",
        direccion: "Av. Américo Vespucio 1385, Módulo 3",
        comuna: "Quilicura",
        latitud: -33.3921,
        longitud: -70.738,
        telefono: "+56 2 26611700"
    },
    {
        idLocal: 8,
        empresaId: null,
        nombre: "Cherry Chile Productos Gastronómicos",
        direccion: "Av. Manuel Montt 088",
        comuna: "Providencia",
        latitud: -33.4295,
        longitud: -70.6198,
        telefono: "+56 9 9818 5589"
    },
    {
        idLocal: 9,
        empresaId: null,
        nombre: "Comercial Castro Lo Valledor Local 219",
        direccion: "Av. Cerrillos 4030, Local 219",
        comuna: "Cerrillos",
        latitud: -33.4896771,
        longitud: -70.6888858,
        telefono: "+56 2 2355 6000"
    }
]);

db.puntos_venta.createIndex({ idLocal: 1 }, { unique: true, sparse: true });
db.regiones.createIndex({ idLocal: 1 }, { unique: true });
db.comunas.createIndex({ regionId: 1, nombre: 1 }, { unique: true });

use('master_martini_comunicaciones');

db.createCollection('mensajes');

db.createCollection('notificaciones');

db.createCollection('lecturas');

db.createCollection('novedades');

db.createCollection('consultas');

db.consultas.createIndex({ codigo: 1 }, { unique: true, partialFilterExpression: { codigo: { $type: 'string' } } });

db.novedades.insertMany([
    {
        titulo: "Nuevas preparaciones del Atelier",
        descripcion: "Descubre las recetas y los cursos técnicos disponibles en el recetario de demostración.",
        tipo: "NOVEDADES",
        fecha: 1791472380000,
        rutaDestino: "recetas"
    },
    {
        titulo: "Conoce nuestras líneas profesionales",
        descripcion: "Explora productos de chocolatería, panadería y pastelería en el catálogo Master Martini.",
        tipo: "NOVEDADES",
        fecha: 1793129220000,
        rutaDestino: "catalogo"
    }
]);

db.notificaciones.insertMany([
    { titulo: "Nuevas preparaciones del Atelier", descripcion: "Descubre las recetas y los cursos técnicos disponibles en el recetario de demostración.", tipo: "NOVEDADES", fecha: 1791472380000, rutaDestino: "recetas", ocultaHistorialPublicacion: false },
    { titulo: "Conoce nuestras líneas profesionales", descripcion: "Explora productos de chocolatería, panadería y pastelería en el catálogo Master Martini.", tipo: "NOVEDADES", fecha: 1793129220000, rutaDestino: "catalogo", ocultaHistorialPublicacion: false }
]);

db.consultas.insertMany([
    {
        codigo: "D3A0B2C4E6F819203A4B5C6D",
        asunto: "Información de productos",
        mensaje: "Buenos días. Elaboro bombones y tortas para mi emprendimiento en Ñuñoa. Quisiera conocer el formato de la cobertura Caravella Dark Disc 60% y saber dónde puedo consultar distribuidores para comprarla.",
        fecha: 1793129220000,
        correo: "camila.contreras@dulcearrayan.cl",
        primerNombre: "Camila",
        segundoNombre: "Isabel",
        primerApellido: "Contreras",
        segundoApellido: "Mella",
        telefono: "+56968423715",
        actividad: "Pastelería",
        razonSocial: "Pastelería Dulce Arrayán SpA",
        codigoPostal: "7750000",
        region: "Región Metropolitana de Santiago",
        comunicaciones: true,
        estado: "Respondida",
        ocultaHistorial: false
    },
    {
        asunto: "Consulta sobre crema vegetal",
        mensaje: "Quisiera conocer los formatos disponibles de Decor Up para una pastelería pequeña.",
        fecha: 1790701620000,
        correo: "matias.reyes@tallerlavina.cl",
        usuarioId: "matias.reyes@tallerlavina.cl",
        estado: "Recibida",
        ocultaHistorial: false
    },
    {
        asunto: "Distribución para mi negocio",
        mensaje: "Necesito información sobre puntos de venta y disponibilidad de coberturas Caravella.",
        fecha: 1792244580000,
        correo: "contacto@pasteleriabellaitalia.cl",
        usuarioId: "contacto@pasteleriabellaitalia.cl",
        estado: "Recibida",
        ocultaHistorial: false
    }
]);

db.mensajes.insertOne({
    consultaId: db.consultas.findOne({ codigo: "D3A0B2C4E6F819203A4B5C6D" })._id.toHexString(),
    autorUsuarioId: "benjamin.aliste@mastermartini.cl",
    nombreAutor: "Benjamín Aliste",
    texto: "Estimada Camila, la cobertura Caravella Dark Disc 60% figura en nuestro catálogo en caja de 10 unidades de 1 kg. Puedes revisar su ficha técnica y buscar distribuidores en la sección Puntos de venta. Te recomendamos confirmar directamente con el distribuidor la disponibilidad y las condiciones de compra. Saludos cordiales.",
    fecha: 1793133720000
});

use('master_martini_archivos');

db.createCollection('fs.files');

db.createCollection('fs.chunks');

db.getCollection('fs.files').createIndex({ filename: 1, uploadDate: 1 });

db.getCollection('fs.chunks').createIndex({ files_id: 1, n: 1 }, { unique: true });
