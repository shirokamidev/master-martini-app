# 🍫 Master Martini App - Plataforma Móvil de Contenidos Técnicos y Atención al Cliente

![Android](https://img.shields.io/badge/Android-API_26%2B-3DDC84?style=flat&logo=android&logoColor=white) ![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?style=flat&logo=kotlin&logoColor=white) ![Compose](https://img.shields.io/badge/Jetpack_Compose-2026.02.01-4285F4?style=flat&logo=jetpackcompose&logoColor=white) ![Material](https://img.shields.io/badge/Material-3-6750A4?style=flat) ![Room](https://img.shields.io/badge/Room-2.8.4-3DDC84?style=flat) ![SQLite](https://img.shields.io/badge/SQLite-Persistencia-003B57?style=flat&logo=sqlite&logoColor=white) ![DataStore](https://img.shields.io/badge/DataStore-1.1.1-0052CC?style=flat) ![MVVM](https://img.shields.io/badge/Arquitectura-MVVM-8A2BE2?style=flat) ![Gradle](https://img.shields.io/badge/Gradle-9.6.0-02303A?style=flat&logo=gradle&logoColor=white) ![Android Studio](https://img.shields.io/badge/Android_Studio-IDE-3DDC84?style=flat&logo=androidstudio&logoColor=white) ![GitHub](https://img.shields.io/badge/GitHub-Version_Control-181717?style=flat&logo=github&logoColor=white) ![Version](https://img.shields.io/badge/Versi%C3%B3n-1.0.0-00473E?style=flat) ![Grupo](https://img.shields.io/badge/Grupo-1-8A2BE2?style=flat)

> **Master Martini App** es un producto mínimo viable (MVP) para Android, orientado a acercar los productos, recetas, cursos y videos técnicos de Master Martini Chile a emprendedores y profesionales del rubro gastronómico. Reúne una experiencia de exploración, aprendizaje y contacto con una interfaz de administración para mantener la información del prototipo. Está construido con **Kotlin, Jetpack Compose, Material 3, MVVM, Room y DataStore**, con énfasis en la accesibilidad, la navegación intuitiva y el uso de recursos nativos del dispositivo.

| Antecedente | Información |
| :--- | :--- |
| Proyecto | MVP Master Martini App |
| Organización de referencia | Master Martini Chile SPA |
| Institución | Duoc UC |
| Asignatura | DSY1105 - Desarrollo de Aplicaciones Móviles |
| Equipo | Grupo 1 |
| Versión | `1.0.0` |
| Repositorio | [shirokamidev/master-martini-app](https://github.com/shirokamidev/master-martini-app) |
| Plataforma | Android nativo |

---

## 📑 Tabla de Contenidos

- 👥 [Equipo de Desarrollo (Grupo 1)](#equipo)
- 🎯 [Contexto del Negocio y Alcance](#contexto)
- 🛠️ [Tecnologías y Configuración Técnica](#tecnologias)
- 🏗️ [Arquitectura MVVM y Organización de Archivos](#arquitectura)
- 🎨 [Identidad Visual, Atomic Design y Accesibilidad](#diseno)
- 🧭 [Navegación, Perfiles y Permisos](#navegacion)
- 🧠 [Gestión de Estado, Animaciones y Componentes](#estado)
- 🗄️ [Persistencia Local con Room, SQLite y DataStore](#persistencia)
- 🏠 [Inicio, Exploración y Catálogo](#catalogo)
- 👨‍🍳 [Recetas, Cursos y Videos Técnicos](#contenidos)
- 📍 [Puntos de Venta, Ubicación y Escáner](#ubicaciones)
- 🔐 [Autenticación, Registro y Validaciones](#seguridad)
- 👤 [Perfil, Favoritos y Notificaciones](#perfil)
- 💬 [Contacto, Recuperación y Seguimiento de Consultas](#contacto)
- ⚙️ [Panel de Gestión y Operaciones CRUD](#administracion)
- 📱 [Recursos Nativos e Integraciones](#nativos)
- 🚀 [Instalación y Ejecución Local](#ejecucion)
- 📦 [Compilación y Generación del APK Debug](#apk)
- 🧪 [Validación Funcional y Datos de Demostración](#pruebas)
- 🩺 [Solución de Problemas Frecuentes](#problemas)
- 📚 [Funcionalidades Técnicas Implementadas](#funcionalidades-tecnicas)
- 🛡️ [Alcance Técnico y Consideraciones](#alcance)
- 🌿 [Flujo de Trabajo y Versionado](#versionado)
- 🔗 [Documentación Técnica de Referencia](#referencias)

---

<a id="equipo"></a>
## 👥 Equipo de Desarrollo (Grupo 1)

| Integrante | GitHub | Proyecto |
| :--- | :--- | :--- |
| **Benjamín Aliste** | [@shirokamidev](https://github.com/shirokamidev) | Desarrollo del MVP Android |
| **Jesús Amaya** | [@Jesusamayap](https://github.com/Jesusamayap) | Desarrollo del MVP Android |

### Organización colaborativa

El proyecto integra el desarrollo de pantallas, componentes visuales, lógica de presentación, datos locales y funcionalidades nativas. Git y GitHub permiten organizar el código, registrar los cambios y mantener la trazabilidad del trabajo de ambos integrantes. La integración se realiza mediante la rama `develop`, con ramas de funcionalidad para separar los cambios y una rama `main` destinada a la versión estable. El historial de commits permite identificar las contribuciones individuales. Trello se utiliza para la planificación y el seguimiento de tareas del equipo.

---

<a id="contexto"></a>
## 🎯 Contexto del Negocio y Alcance

**Master Martini Chile SPA** comercializa insumos para alimentos y busca fortalecer el vínculo con clientes actuales y potenciales a través de contenido técnico relacionado con sus productos. La aplicación está dirigida a a profesionales y emprendedores de panadería, pastelería, chocolatería, heladería, restaurantes, casinos y otros negocios gastronómicos.

El desafío surge de la necesidad de organizar la difusión de material audiovisual, recetas y cursos, facilitar la búsqueda de información técnica y mejorar el relacionamiento con personas que poseen distintos niveles de experiencia digital. El diseño considera especialmente a quienes requieren interfaces claras, textos legibles y acciones fáciles de identificar.

### Objetivos del MVP

- Centralizar la exploración del catálogo, las recetas, los cursos y los videos técnicos.
- Presentar fichas de productos con información de uso y referencias comerciales.
- Facilitar la localización de puntos de venta y distribuidores.
- Permitir el registro de personas y empresas, sus intereses y sus preferencias.
- Organizar solicitudes de contacto y el seguimiento de respuestas.
- Proporcionar un entorno interno para gestionar contenidos, productos, usuarios y comunicaciones.
- Aplicar diseño adaptable, accesibilidad y retroalimentación visual en operaciones.
- Integrar recursos propios de Android, como cámara, galería, ubicación y notificaciones.

### Áreas funcionales

| Área | Propósito |
| :--- | :--- |
| Exploración | Inicio, catálogo, búsqueda, fichas y contenidos de consulta |
| Formación | Recetas, cursos, módulos, videos, progreso y valoraciones |
| Relacionamiento | Registro, perfil, intereses, favoritos, contacto y notificaciones |
| Distribución | Puntos de venta, productos por empresa, ubicación y rutas |
| Gestión interna | Administración de información y contenidos según perfil |

La versión 1.0.0 constituye una aplicación autónoma con persistencia en el dispositivo. No depende de un servidor propio para gestionar las entidades del MVP. Las integraciones de rutas, imágenes remotas y enlaces externos pueden requerir Internet.

---

<a id="tecnologias"></a>
## 🛠️ Tecnologías y Configuración Técnica

### Plataforma y herramientas de construcción

| Tecnología / configuración | Versión o valor | Aplicación |
| :--- | :--- | :--- |
| Kotlin | `2.2.10` (plugin Compose declarado) | Lenguaje principal y UI declarativa |
| Android Gradle Plugin (AGP) | `9.5.3` | Construcción del módulo Android |
| Gradle Wrapper | `9.6.0` | Ejecución reproducible de tareas de compilación |
| KSP | `2.3.6` | Procesamiento de símbolos y generación de código Room |
| JDK de Gradle | `25` | Entorno de ejecución de Gradle |
| Compatibilidad Java del código | `JavaVersion.VERSION_11` | Nivel `sourceCompatibility` y `targetCompatibility` declarado |
| Compile SDK | `37` | API de Android utilizada para compilar |
| Target SDK | `37` | API objetivo declarada |
| Minimum SDK | `26` (Android 8.0) | Límite mínimo de instalación declarado |
| Version code / name | `1` / `1.0.0` | Identificación de la versión |
| Namespace / Application ID | `cl.duoc.mastermartini` | Identidad del paquete Android |
| IDE | Android Studio | Edición, emulación, depuración y compilación |

### Bibliotecas y componentes

| Biblioteca | Versión declarada | Responsabilidad |
| :--- | :--- | :--- |
| Compose BOM | `2026.02.01` | Alineación de dependencias Compose |
| Material 3, Compose UI y Graphics | Gestionadas por BOM | Interfaz y componentes visuales |
| Material Icons Extended | Gestionada por BOM | Iconografía |
| Material 3 Window Size Class | Gestionada por BOM | Adaptación al ancho de ventana |
| Activity Compose | `1.13.0` | Integración Activity / Compose |
| Core KTX | `1.19.1` | Extensiones Android en Kotlin |
| Lifecycle Runtime KTX | `2.11.0` | Ciclo de vida y coroutines |
| Lifecycle ViewModel Compose | `2.8.5` | Integración ViewModel y UI |
| Navigation Compose | `2.8.0` | Rutas y navegación |
| Room Runtime, KTX y Compiler | `2.8.4` | Entidades, DAO y SQLite |
| DataStore Preferences | `1.1.1` | Preferencias y estado persistente |
| Coil Compose | `2.7.0` | Carga y presentación de imágenes |
| Media3 ExoPlayer / UI | `1.11.1` | Reproducción audiovisual |
| Play Services Location | `21.3.0` | Ubicación del dispositivo |
| CameraX (Core, Camera2, Lifecycle, View) | `1.3.4` | Cámara y análisis de imágenes |
| ML Kit Barcode Scanning | `17.3.0` | Reconocimiento de códigos de barras |
| Kotlin Coroutines / Flow | Dependencias utilizadas por el proyecto | Operaciones asíncronas y estado observable |

Las versiones corresponden a `gradle/libs.versions.toml`, `app/build.gradle.kts` y `gradle/wrapper/gradle-wrapper.properties`. No se requiere una instalación independiente de SQLite ni de Gradle.

---

<a id="arquitectura"></a>
## 🏗️ Arquitectura MVVM y Organización de Archivos

La aplicación utiliza **Model-View-ViewModel**, con separación entre presentación, reglas del dominio, persistencia y elementos reutilizables de interfaz. El código se organiza por responsabilidad y funcionalidad, evitando concentrar los formularios, consultas y reglas en una sola Activity.

![Arquitectura MVVM de Master Martini App](docs/diagramas/arquitectura-mvvm.png)

### Responsabilidades de las capas

| Capa | Responsabilidad |
| :--- | :--- |
| `presentation` | Pantallas, estados de interfaz, ViewModels y flujos de usuario |
| `domain/model` | Modelos, roles, permisos, representaciones y mensajes de validación |
| `domain/usecase/validation` | Reglas de validación reutilizables |
| `data/repository` | Acceso a datos y operaciones de cada área funcional |
| `data/local/room` | Base de datos, DAO, entidades e inicialización |
| `data/local/datastore` | Sesión y preferencias persistentes |
| `data/notification` | Emisión y despacho de notificaciones locales |
| `ui/components` | Componentes compartidos por las distintas pantallas |
| `ui/design` | Sistema visual organizado por niveles de Atomic Design |
| `ui/navigation` | Destinos, navegación y control de acceso a pantallas |
| `ui/theme` | Colores, tipografías, formas y escalas visuales |
| `ui/utils`, `util` | Utilidades de diseño, archivos, enlaces y generación de PDF |

### Estructura general del repositorio

```text
master-martini-app/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/cl/duoc/mastermartini/
│       │   ├── MainActivity.kt
│       │   ├── data/
│       │   │   ├── local/
│       │   │   │   ├── datastore/
│       │   │   │   └── room/
│       │   │   │       ├── dao/
│       │   │   │       ├── entity/
│       │   │   │       └── BaseDatosAplicacion.kt
│       │   │   ├── notification/
│       │   │   └── repository/
│       │   ├── domain/
│       │   │   ├── model/
│       │   │   └── usecase/validation/
│       │   ├── presentation/
│       │   │   ├── auth/            # Acceso y registro
│       │   │   ├── catalogo/        # Productos
│       │   │   ├── contacto/        # Consultas y seguimiento
│       │   │   ├── contenido/       # Biblioteca y detalle
│       │   │   ├── cursos/          # Cursos y módulos
│       │   │   ├── dondecomprar/    # Puntos de venta
│       │   │   ├── explorar/        # Búsqueda global
│       │   │   ├── favoritos/       # Colecciones personales
│       │   │   ├── gestion/         # Administración
│       │   │   ├── home/            # Portada
│       │   │   ├── perfil/          # Cuenta y preferencias
│       │   │   ├── recetas/         # Recetario
│       │   │   ├── scanner/         # Lectura de códigos
│       │   │   ├── splash/          # Inicio de aplicación
│       │   │   └── videos/          # Biblioteca audiovisual
│       │   ├── ui/
│       │   │   ├── components/
│       │   │   ├── design/
│       │   │   │   ├── atoms/
│       │   │   │   ├── foundations/
│       │   │   │   ├── molecules/
│       │   │   │   ├── organisms/
│       │   │   │   └── templates/
│       │   │   ├── navigation/
│       │   │   ├── theme/
│       │   │   └── utils/
│       │   └── util/
│       └── res/
│           ├── drawable/
│           ├── font/
│           ├── mipmap-*/
│           ├── raw/
│           ├── values/
│           └── xml/
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
└── README.md
```

El código fuente de esta versión contiene **301 archivos Kotlin** bajo `app/src/main/java/cl/duoc/mastermartini/`. El proyecto se importa desde la raíz, con `rootProject.name = "MasterMartiniApp"` y el módulo `:app`.

### Flujo de inicialización

1. `MainActivity.kt` inicia la composición y el entorno de navegación.
2. La pantalla de inicio prepara los datos y el estado de sesión.
3. `BaseDatosAplicacion` obtiene la instancia Room asociada al contexto de aplicación.
4. Los inicializadores y el callback preparan los datos de demostración.
5. `RouteGuard` determina el destino inicial según el estado de sesión y el rol.
6. Las pantallas consumen los estados observables y operaciones de sus ViewModels o componentes asociados.

---

<a id="diseno"></a>
## 🎨 Identidad Visual, Atomic Design y Accesibilidad

### Identidad corporativa

| Elemento | Implementación |
| :--- | :--- |
| Verde pino | `#00473E`, color principal |
| Verde pino oscuro | `#00332C`, contraste y superficies destacadas |
| Crema marfil | `#FAF7F2`, fondo general |
| Dorado caramelo | `#BDA150`, acentos visuales |
| Texto principal | `#1F1B16` |
| Texto secundario | `#635C52` |
| Error | `#BA1A1A`, acompañado de texto explicativo |
| Tipografía | Gotham Book, Gotham Bold y Cheap Pine Sans |
| Recursos gráficos | Logotipos, fotografías, portadas, iconos y recursos de aplicación |

Los colores se centralizan en `ui/theme/Color.kt`. Las tipografías se configuran en `Type.kt`. Los archivos `gotham_book.otf`, `gotham_bold.otf` y `cheap_pine_sans.otf` se encuentran en `app/src/main/res/font/` en el proyecto.

### Sistema de componentes reutilizables

| Nivel | Ejemplos | Finalidad |
| :--- | :--- | :--- |
| Foundations | `Dimensiones.kt`, `ColoresFiltro.kt`, `ControlesFormulario.kt` | Unificar tamaños, estilos y reglas visuales |
| Atoms | `BotonAccion.kt`, `Button.kt`, `CampoEntradaTexto.kt`, `Checkbox.kt` | Controles fundamentales |
| Molecules | `BusquedaContenido.kt`, `LineaTextoIcono.kt` | Combinación de elementos simples |
| Organisms | `TarjetaProducto.kt`, `TarjetaContenidoTecnico.kt`, `TarjetaFavorito.kt` | Bloques de información reutilizables |
| Templates | `PlantillaBiblioteca.kt`, `VistasPreviasBiblioteca.kt` | Estructura de pantallas y vistas previas |

### Diseño adaptable y accesibilidad

- Uso de `WindowWidthSizeClass` para reorganizar el contenido en anchos compactos, medianos y expandidos.
- `WindowSizeUtils.kt` define una base de dos, tres o cuatro columnas según ancho de ventana. Las pantallas pueden adaptar su composición a sus necesidades particulares.
- Tarjetas, formularios, diálogos y espacios de navegación con dimensiones coherentes.
- Modo de alto contraste con colores alternativos, texto más oscuro y bordes más definidos.
- Ajuste de tamaño de texto, escalas tipográficas, espaciado y preferencias persistentes.
- Etiquetas y descripciones de iconos cuando corresponde. Los errores expresados mediante mensajes, no únicamente mediante colores.
- Retroalimentación háptica configurable y estados de botones claros.
- Estados de carga y vacío que permiten distinguir una operación en curso de la ausencia de resultados.

El diseño prioriza la legibilidad, la identificación de acciones y una navegación sencilla para usuarios con distintos niveles de experiencia digital.

---

<a id="navegacion"></a>
## 🧭 Navegación, Perfiles y Permisos

La navegación se implementa mediante Navigation Compose, rutas centralizadas en `Screen.kt`, el grafo `AppNavigation.kt` y componentes de barra superior e inferior. `RouteGuard.kt`, `RolesCuenta.kt` y `PermisosCuenta.kt` colaboran en la selección de destinos y las restricciones de la interfaz.

| Perfil | Acceso principal |
| :--- | :--- |
| Invitado | Exploración pública, contenidos disponibles, contacto y consulta por código |
| Persona natural (`PERSONA`) | Funciones públicas, perfil, intereses, favoritos, valoraciones y consultas propias |
| Empresa / negocio (`EMPRESA`) | Funciones de cuenta con información comercial y perfil empresarial |
| Chef asesor (`CHEF_INTERNO`) | Panel interno, recetas, cursos y videos con restricciones de autoría |
| Marketing (`MARKETING`) | Panel interno, gestión de contenidos y novedades |
| Administrador (`ADMIN`) | Gestión general de las entidades y comunicaciones del MVP |

### Destinos principales

| Pantalla | Archivo representativo |
| :--- | :--- |
| Inicio y bienvenida | `SplashScreen.kt`, `InicioScreen.kt` |
| Autenticación | `InicioSesionScreen.kt`, `RegistroPersonaScreen.kt`, `RegistroEmpresaScreen.kt` |
| Exploración | `ExplorarScreen.kt` |
| Catálogo y detalle | `CatalogoScreen.kt`, `DetalleProductoScreen.kt` |
| Recetas y detalle | `RecetasScreen.kt`, `DetalleRecetaScreen.kt` |
| Cursos y videos | `CursosScreen.kt`, `VideosScreen.kt`, `DetalleContenidoScreen.kt` |
| Ubicaciones y escáner | `DondeComprarScreen.kt`, `EscanerScreen.kt` |
| Contacto | `ContactoScreen.kt` |
| Cuenta y favoritos | `PerfilScreen.kt`, `FavoritosScreen.kt`, `SeguridadCuentaScreen.kt` |
| Administración | `GestionScreen.kt` y secciones internas |

El detalle de productos, recetas y contenido técnico reutiliza rutas parametrizadas con identificadores. La búsqueda y el catálogo admiten parámetros. El contacto puede recibir un identificador de consulta. Esto evita crear una pantalla independiente por cada registro.

---

<a id="estado"></a>
## 🧠 Gestión de Estado, Animaciones y Componentes

La interfaz utiliza estado observable y composición reactiva. Los ViewModels administran operaciones y resultados mediante `StateFlow` y coroutines. Las pantallas observan los cambios y actualizan su representación. El estado de elementos visuales se conserva con mecanismos de Compose como `remember` y `rememberSaveable` cuando corresponde.

- **Formularios reactivos:** campos, errores y estado de operación se representan en modelos de UI como `InicioSesionUiState`, `RegistroPersonaUiState` y `RegistroEmpresaUiState`.
- **Carga:** `PantallaCarga`, `IndicadorOperacion`, `BotonAccion` e `ImagenEnCarga` ofrecen retroalimentación durante operaciones y presentación de recursos.
- **Prevención de acciones repetidas:** los botones de operaciones gestionadas pueden bloquear nuevas pulsaciones mientras se procesa el resultado.
- **Resultado de operaciones:** `MensajeFormulario`, `TextoErrorCampo` y componentes de gestión muestran confirmaciones o errores contextualizados.
- **Animación:** transiciones y cambios de color en controles y actualización visual de preferencias, tarjetas y elementos interactivos.
- **Imágenes y videos:** se distinguen estados de carga, reproducción, error y disponibilidad. Los reproductores administran su ciclo de vida y coordinación.

### Flujo de una operación de formulario

![Flujo de validación y procesamiento de formularios](docs/diagramas/flujo-formulario.png)

---

<a id="persistencia"></a>
## 🗄️ Persistencia Local con Room, SQLite y DataStore

### Room y SQLite

`BaseDatosAplicacion.kt` define la base **`master_martini`**, con esquema `version = 1`, `exportSchema = false` y **31 entidades registradas**. Room organiza el acceso a SQLite mediante DAO, consultas SQL, relaciones, claves foráneas, índices y transacciones. La aplicación crea su base en el primer uso. No es necesario ejecutar scripts SQL manualmente ni configurar un gestor de base de datos externo.

| Área | Tablas registradas en Room |
| :--- | :--- |
| Ubicaciones | `region`, `comuna`, `punto_venta` |
| Cuentas | `rol`, `usuario`, `interes`, `usuario_interes` |
| Catálogo | `categoria_producto`, `producto`, `producto_empresa` |
| Recetas y formación | `categoria_receta`, `receta`, `categoria_contenido`, `contenido_tecnico`, `modulo_curso`, `progreso_modulo` |
| Favoritos | `favorito_producto`, `favorito_receta`, `favorito_curso`, `favorito_video` |
| Valoraciones | `valoracion_producto`, `valoracion_receta`, `valoracion_contenido_tecnico` |
| Consultas | `consulta_contacto`, `consulta_mensaje`, `contacto_invitado`, `consulta_invitado`, `respuesta_consulta_invitado` |
| Comunicaciones | `notificacion`, `notificacion_lectura`, `suscripcion` |

### Relaciones principales

- Una región reúne comunas. La ubicación se asocia a cuentas y puntos de venta según corresponda.
- Las categorías organizan productos, recetas y contenidos técnicos.
- Los productos poseen identificadores y códigos de barras con restricciones de unicidad. La tabla `producto_empresa` relaciona productos con empresas.
- Un curso contiene módulos y los usuarios pueden registrar su progreso.
- Los usuarios pueden asociar intereses, favoritos y valoraciones a entidades del catálogo o de formación.
- Una consulta de usuario conserva sus mensajes de seguimiento. Una consulta de invitado se vincula a su contacto y a las respuestas administrativas.
- Las notificaciones conservan registros de lectura asociados al usuario.

### Inicialización de datos

| Archivo | Responsabilidad |
| :--- | :--- |
| `CallbackBaseDatos.kt` y `InicializadorDatos.kt` | Preparar la base y cargar entidades iniciales |
| `DatosIniciales.kt` | Datos base de demostración |
| `CatalogoUbicacionesInicial.kt`, `PuntosVentaIniciales.kt` | Ubicaciones y puntos de venta |
| `ContenidoTecnicoInicial.kt`, `ModulosCursoInicial.kt` | Biblioteca técnica y módulos |
| `DescripcionesRecetasIniciales.kt`, `ImagenesModulosIniciales.kt` | Recursos descriptivos y visuales |
| `OfertasIniciales.kt` | Datos de oferta y relaciones comerciales de referencia |
| `ComunicacionesIniciales.kt` | Consultas, respuestas y notificaciones iniciales |

### DataStore Preferences

`PreferenciasUsuario.kt` utiliza el almacén `master_martini_preferences` para conservar información de sesión, inicialización, escala de texto, alto contraste, notificaciones, avisos de intereses y vibración, entre otras preferencias. `LimitadorAccesoLocal.kt` utiliza un almacén independiente para controlar intentos de acceso.

Room mantiene datos relacionales y consultas estructuradas. DataStore se utiliza para valores de configuración y preferencias. El cierre normal de la aplicación no debería eliminar los datos persistidos. Borrar los datos de la aplicación o desinstalarla puede eliminar los registros locales y requiere considerar una nueva inicialización.

---

<a id="catalogo"></a>
## 🏠 Inicio, Exploración y Catálogo

### Inicio y exploración

- Portada corporativa y banners de información.
- Accesos rápidos a las áreas principales de la aplicación.
- Selección de productos y recetas destacadas.
- Búsqueda global y acceso a resultados de diferentes colecciones.
- Entrada a la búsqueda por voz cuando el dispositivo dispone de un servicio compatible.

### Catálogo de productos

- Consulta por categorías, búsqueda y opciones de filtrado y visualización.
- Fichas individuales con denominación, descripción, presentación y especificaciones disponibles.
- SKU y códigos de barras de los artículos para su identificación.
- Información técnica, recomendaciones de uso y curvas de templado cuando corresponden.
- Valoraciones y guardado en favoritos para cuentas habilitadas.
- Relación con empresas comercializadoras y acceso a la búsqueda de puntos de venta.

`ProductoRepository`, `CategoriaProductoRepository`, `ProductoDao` y los modelos asociados concentran el acceso a la información. La aplicación funciona como catálogo técnico y comercial de consulta. No realiza compras, pagos ni pedidos efectivos.

---

<a id="contenidos"></a>
## 👨‍🍳 Recetas, Cursos y Videos Técnicos

| Área | Funcionalidades |
| :--- | :--- |
| Recetas | Listado, categorías, búsqueda, ingredientes, instrucciones, parámetros de preparación, valoración y favoritos |
| Detalle de receta | Información técnica, imágenes, documentos de receta y acciones de compartir |
| Cursos | Biblioteca, filtros, detalle, módulos y registro de progreso |
| Videos | Biblioteca audiovisual, vista previa, reproducción y valoración o reacciones según contenido |
| Contenido técnico | Organización por categorías y detalles reutilizables |

El reproductor está implementado con Media3 ExoPlayer. Incluye controles de reproducción, progreso, pantalla completa y gestión de errores. El recurso `app/src/main/res/raw/video_ejemplo.mp4` permite disponer de material audiovisual de demostración integrado. Las imágenes y otros recursos remotos requieren disponibilidad de su origen.

`GeneradorPdfReceta.kt` utiliza `android.graphics.pdf.PdfDocument` para generar documentos de recetas desde la aplicación. Los mecanismos de compartir y acceso a archivos emplean componentes nativos y `FileProvider` donde corresponde.

---

<a id="ubicaciones"></a>
## 📍 Puntos de Venta, Ubicación y Escáner

### Dónde comprar

- Consulta de puntos de venta, información comercial, direcciones y horarios disponibles.
- Filtros geográficos y búsqueda de establecimientos.
- Consulta de productos comercializados por empresas.
- Ubicación del dispositivo con autorización del usuario.
- Referencia de distancias de ruta mediante el servicio OSRM cuando se encuentra disponible.
- Apertura de búsqueda y direcciones en Google Maps mediante enlaces externos.
- Preferencias de ubicaciones favoritas mediante los componentes correspondientes.

La información de establecimientos pertenece al conjunto de datos de referencia del MVP. Las existencias, condiciones comerciales y horarios efectivos deben confirmarse con el distribuidor. La disponibilidad de rutas depende de los servicios externos y de la conexión del dispositivo.

### Escáner de códigos de barras

`EscanerScreen.kt` integra **CameraX y ML Kit Barcode Scanning** para analizar códigos mediante la cámara. Los resultados se relacionan con el catálogo local y permiten identificar un producto cuando el código coincide con un registro disponible. El flujo contempla la solicitud del permiso de cámara y el tratamiento de códigos no disponibles. No realiza transacciones comerciales.

---

<a id="seguridad"></a>
## 🔐 Autenticación, Registro y Validaciones

### Flujos de cuenta

- Inicio de sesión con correo y contraseña.
- Acceso de invitado sin obligación de crear una cuenta para la exploración pública.
- Registro diferenciado de personas naturales y empresas.
- Selección de región y comuna, datos de contacto e intereses de acuerdo con el formulario.
- Aceptación de condiciones cuando se solicita en el registro.
- Recuperación de contraseña mediante una solicitud de contacto.
- Actualización de datos, cambio de contraseña, cierre de sesión y gestión de cuenta.

### Validaciones

| Regla | Implementación |
| :--- | :--- |
| Correo electrónico | Formato y obligatoriedad según formulario y validación de registros existentes |
| Contraseña | Entre 6 y 72 caracteres, sin espacios y confirmación cuando corresponde |
| RUT de empresa | Validación del formato y dígito verificador chileno |
| Teléfono | Formato y límites de entrada según el tipo de formulario |
| Ubicación | Selecciones coherentes de región y comuna |
| Campos obligatorios | Errores específicos y restricciones de longitud |
| Duplicidad | Comprobaciones según reglas del repositorio y restricciones de datos |
| Código de barras | Validador reutilizable para la identificación de productos |

Los validadores se encuentran en `domain/usecase/validation/`. Los mensajes de error se integran con los campos y se complementan con mensajes generales de operación cuando corresponde. `AutenticacionViewModel.kt` administra el estado de acceso y registro.

### Control local de sesión

- Las cuentas internas disponen de control de vencimiento de sesión por inactividad de 30 minutos, administrado mediante DataStore.
- `LimitadorAccesoLocal` controla intentos fallidos: cinco fallos generan un bloqueo local temporal de diez minutos.
- La navegación y las operaciones administrativas se condicionan al rol de la cuenta.

> **Consideración de seguridad:** la autenticación de esta versión es local y demostrativa. El repositorio de usuarios compara contraseñas almacenadas localmente. No constituye un mecanismo de autenticación de producción ni almacenamiento criptográfico seguro de contraseñas. Deben utilizarse exclusivamente cuentas y claves de prueba, nunca credenciales personales o corporativas.

---

<a id="perfil"></a>
## 👤 Perfil, Favoritos y Notificaciones

### Perfil y personalización

- Consulta y edición de datos de cuenta según el tipo de usuario.
- Fotografía de perfil desde cámara o galería.
- Preferencias de contenido e intereses gastronómicos.
- Gestión de información comercial y productos relacionados cuando corresponde.
- Ajustes de accesibilidad, escala de texto, contraste, notificaciones y vibración.
- Cambio de contraseña, cierre de sesión y flujo de eliminación de cuenta.

### Favoritos

Los usuarios pueden organizar productos, recetas, cursos y videos en colecciones personales. Las asociaciones se conservan en Room y se visualizan desde `FavoritosScreen.kt`. La acción de agregar un favorito no genera una notificación independiente. Se utiliza la retroalimentación visual del control.

### Notificaciones

La aplicación contempla avisos de respuestas, novedades e intereses mediante `TipoNotificacion`, `EmisorNotificacionesLocales` y `DespachadorNotificacionesPendientes`. Los registros y su estado de lectura se mantienen en Room. Android puede mostrar avisos locales si el permiso correspondiente se encuentra concedido. No se trata de notificaciones push enviadas desde un servidor.

---

<a id="contacto"></a>
## 💬 Contacto, Recuperación y Seguimiento de Consultas

El módulo reúne formularios de atención, seguimiento de solicitudes y respuestas del administrador. `ContactoScreen.kt`, `ContactoViewModel.kt` y `ContactoRepository.kt` coordinan la interacción con los DAO de consultas.

### Consulta de invitado

1. Acceder a Contacto sin iniciar sesión.
2. Completar los datos requeridos, seleccionar el asunto y actividad e ingresar el mensaje.
3. Enviar la solicitud y conservar el código de seguimiento generado.
4. Utilizar la sección **Consultar solicitud**, ingresar el código y presionar **Consultar código**.
5. Revisar el estado y abrir el detalle de la conversación disponible.

El resultado se presenta en el mismo bloque visual de consulta, con el asunto, el mensaje más reciente, el estado y la identificación del administrador cuando existe una respuesta. El detalle del invitado es de consulta y no expone el historial de otros contactos.

### Consulta de usuario registrado

- Crear solicitudes asociadas a la cuenta activa.
- Consultar el historial personal y el detalle de los mensajes.
- Agregar seguimiento cuando la solicitud permite continuar la conversación.
- Visualizar respuestas, estado y fecha de actualización.
- Ocultar solicitudes del historial personal según las acciones disponibles.

### Recuperación de contraseña

La opción de recuperación dirige al flujo de contacto para solicitar ayuda al administrador. El usuario puede conservar su código y revisar la respuesta sin iniciar sesión. La solicitud no requiere escribir su contraseña y la identidad debe verificarse antes de realizar un restablecimiento administrativo. No se envía un correo automático ni se genera un enlace de recuperación remoto en esta versión.

### Atención administrativa

El administrador puede revisar consultas registradas e invitadas, registrar respuestas y gestionar el estado de las solicitudes según las operaciones disponibles. El seguimiento se vincula al administrador que responde, a la consulta y a la fecha de creación del mensaje.

![Flujo de contacto y seguimiento de consultas](docs/diagramas/flujo-contacto.png)

> Para comprobar el flujo completo de atención, enviar la consulta, responder desde el panel administrativo y consultar el código en la misma instalación.

---

<a id="administracion"></a>
## ⚙️ Panel de Gestión y Operaciones CRUD

El entorno de gestión se organiza mediante `GestionScreen.kt`, `GestionViewModel.kt`, `GestionRepository.kt` y secciones específicas. Los perfiles internos cuentan con un menú adaptado a sus permisos, componentes reutilizables, listados, formularios y estados de operación.

| Sección | Funcionalidades principales |
| :--- | :--- |
| Resumen | Indicadores y accesos al mantenimiento de información |
| Recetas | Consulta, registro, edición y eliminación según permisos y gestión de categorías |
| Cursos | Mantenimiento de contenidos formativos y módulos |
| Videos | Administración de material audiovisual y categorías |
| Productos | Gestión del catálogo, especificaciones y categorías |
| Usuarios y empresas | Consulta y mantenimiento de cuentas y datos comerciales |
| Puntos de venta | Registro y mantenimiento de ubicaciones, horarios y referencias |
| Productos por empresa | Administración de relaciones entre empresas y artículos |
| Novedades | Gestión de comunicaciones informativas |
| Consultas | Atención y seguimiento de solicitudes de usuarios e invitados |
| Mi cuenta | Configuración y datos de la cuenta interna |

### Distribución de permisos

| Sección | Administrador | Chef asesor | Marketing |
| :--- | :---: | :---: | :---: |
| Resumen y cuenta propia | ✅ | ✅ | ✅ |
| Recetas, cursos y videos | ✅ | ✅* | ✅ |
| Novedades | ✅ | — | ✅ |
| Productos, usuarios, empresas y puntos de venta | ✅ | — | — |
| Productos por empresa | ✅ | — | — |
| Consultas | ✅ | — | — |

\* El chef asesor está sujeto a las reglas de autoría definidas para la edición de contenidos y recetas. La matriz resume los menús visibles. Las operaciones individuales respetan las comprobaciones de permisos correspondientes.

### Experiencia de gestión

Los formularios y listados utilizan búsquedas, ordenamiento, tarjetas adaptables, validaciones, confirmaciones de guardado, selección y diálogos de eliminación. Las operaciones se centralizan en sus componentes y repositorios para mantener una interfaz coherente con las pantallas públicas.

---

<a id="nativos"></a>
## 📱 Recursos Nativos e Integraciones

| Recurso | Implementación | Finalidad |
| :--- | :--- | :--- |
| Cámara de perfil | Activity Result API (`TakePicturePreview`) | Capturar imagen para el perfil |
| Galería | Activity Result API (`GetContent`) | Seleccionar una imagen existente |
| Cámara de escáner | CameraX / ML Kit | Identificar códigos de barras |
| Ubicación | Google Play Services Location | Obtener referencia de posición autorizada |
| Voz | `RecognizerIntent` | Capturar texto para búsqueda mediante un servicio compatible |
| Notificaciones | APIs de notificación Android | Mostrar avisos locales |
| Vibración / respuesta háptica | APIs y componentes Android | Retroalimentación táctil configurable |
| PDF | `PdfDocument` | Generar documentos de recetas |
| Compartir archivos | Intents y `FileProvider` | Compartir recursos con otras aplicaciones |
| Multimedia | Media3 y Coil | Reproducir videos y presentar imágenes |
| Enlaces externos | Intents / URI | Abrir mapas, redes sociales y otros enlaces disponibles |

### Permisos declarados

| Permiso | Uso |
| :--- | :--- |
| `INTERNET` | Imágenes, rutas y otros recursos externos |
| `ACCESS_NETWORK_STATE` | Consultar disponibilidad de red |
| `ACCESS_FINE_LOCATION` | Ubicación precisa cuando se autoriza |
| `ACCESS_COARSE_LOCATION` | Ubicación aproximada |
| `CAMERA` | Captura y lectura de códigos |
| `POST_NOTIFICATIONS` | Mostrar notificaciones en Android 13 o superior |

La cámara se declara como característica no obligatoria. Los recursos sujetos a autorización se solicitan cuando corresponde. Negar permisos puede limitar funciones particulares, sin implicar que todo el catálogo deba quedar indisponible. Las funciones de voz y mapas pueden depender de aplicaciones o servicios instalados.

---

<a id="ejecucion"></a>
## 🚀 Instalación y Ejecución Local

### 1. Requisitos previos

| Requisito | Recomendación |
| :--- | :--- |
| Android Studio | Versión compatible con AGP `9.5.3` y SDK 37 |
| JDK | JDK 25 |
| Android SDK | Plataforma API 37 para compilar |
| Dispositivo | Emulador o teléfono Android compatible, API 26 como mínimo declarado |
| Herramientas SDK | Platform-Tools y Emulator si se usa un dispositivo virtual |
| Git | Para clonar el repositorio |
| Internet | Primera sincronización de dependencias y funciones que consumen recursos externos |
| Memoria y espacio | Recomendable 16 GB de RAM para IDE y emulador, y espacio libre para SDK y cachés |

### 2. Clonar el repositorio

Desde una terminal con Git instalado:

```bash
git clone https://github.com/shirokamidev/master-martini-app.git
cd master-martini-app
```

Para trabajar con la rama de integración:

```bash
git switch develop
```

Si el repositorio ya tiene publicada la etiqueta `v1.0.0`, se puede consultar esa versión exacta con `git switch --detach v1.0.0`. Como alternativa, descargar y extraer el ZIP de la rama o versión correspondiente.

### 3. Abrir el proyecto

1. Iniciar Android Studio.
2. Seleccionar **Open**.
3. Elegir la carpeta raíz `master-martini-app`, donde se encuentra `settings.gradle.kts`.
4. Aceptar la apertura del proyecto si el IDE solicita confirmación.
5. Esperar la sincronización de Gradle. El proyecto Android es `MasterMartiniApp`, módulo `app`.

### 4. Configurar SDK y JDK

1. Abrir **Tools > SDK Manager**.
2. Instalar la plataforma Android API 37 y las herramientas de SDK requeridas.
3. Abrir **Settings > Build, Execution, Deployment > Build Tools > Gradle** y revisar el JDK de Gradle.
4. Seleccionar JDK 25, según la configuración de `gradle/gradle-daemon-jvm.properties`.
5. Ejecutar **Sync Project with Gradle Files**.

El archivo `local.properties` se genera de acuerdo con la ubicación del SDK en cada equipo y no se debe versionar una ruta personal.

### 5. Ejecutar en un emulador

1. Abrir **Tools > Device Manager**.
2. Seleccionar **Create Virtual Device** y elegir un perfil de teléfono, por ejemplo Pixel.
3. Instalar una imagen Android compatible (recomendado API 37 para revisar el entorno objetivo, si está disponible).
4. Iniciar el dispositivo virtual y esperar a que termine el arranque.
5. Elegir la configuración `app` y presionar **Run ▶**.
6. Esperar la instalación y la carga inicial de datos.

### 6. Ejecutar en un celular físico

1. Activar las opciones de desarrollador y la depuración USB del teléfono.
2. Conectar el dispositivo al equipo y aceptar la autorización de depuración.
3. Seleccionar el teléfono en Android Studio.
4. Presionar **Run ▶** y esperar la instalación.
5. Conceder los permisos de cámara, ubicación o notificaciones al utilizar sus funciones, si se desea probarlas.

La aplicación se ejecuta directamente en el dispositivo. Room inicializa los datos al abrirla por primera vez. Las funciones que utilizan servicios externos requieren conexión a Internet.

---

<a id="apk"></a>
## 📦 Compilación y Generación del APK Debug

### Compilación desde Android Studio

Con la variante `debug` seleccionada, utilizar **Build > Generate App Bundles or APKs > Generate APKs** (el nombre del menú puede variar según la versión del IDE). Al finalizar, el APK convencional queda en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

### APK con nombre corporativo mediante Gradle

El proyecto incorpora la tarea `apkMasterMartiniChile` en `app/build.gradle.kts`. Esta ejecuta `assembleDebug`, copia el APK generado y le asigna el nombre corporativo.

**Windows (PowerShell)** — desde la raíz del proyecto:

```powershell
.\gradlew.bat apkMasterMartiniChile
```

**Linux / macOS** — desde la raíz del proyecto:

```bash
chmod +x gradlew
./gradlew apkMasterMartiniChile
```

Al terminar correctamente, Gradle debe informar `BUILD SUCCESSFUL`. El archivo resultante se encuentra en:

```text
app/build/outputs/apk/master-martini-chile/Master Martini Chile.apk
```

Para abrir la carpeta en Windows:

```powershell
explorer.exe .\app\build\outputs\apk\master-martini-chile
```

### Tareas útiles

| Tarea (Windows) | Finalidad |
| :--- | :--- |
| `.\gradlew.bat --version` | Revisar Gradle y el JDK utilizado |
| `.\gradlew.bat assembleDebug` | Compilar el APK convencional de depuración |
| `.\gradlew.bat apkMasterMartiniChile` | Generar la copia con nombre corporativo |
| `.\gradlew.bat lintDebug` | Ejecutar análisis estático de Android |
| `.\gradlew.bat clean` | Eliminar artefactos de construcción |

En Linux o macOS, sustituir `.\gradlew.bat` por `./gradlew`.

### Instalación del APK generado

Transferir `Master Martini Chile.apk` al teléfono y abrirlo desde el gestor de archivos. Autorizar temporalmente la instalación desde esa fuente si Android lo solicita. También es posible instalar mediante Platform-Tools, con depuración USB habilitada:

```powershell
adb devices
adb install -r ".\app\build\outputs\apk\master-martini-chile\Master Martini Chile.apk"
```

El APK debug utiliza firma de depuración y está destinado a la instalación y comprobación del MVP. Si se instala encima de una versión con firma incompatible o base de datos de otra revisión, conservar los datos necesarios antes de desinstalar o borrar la aplicación.

---

<a id="pruebas"></a>
## 🧪 Validación Funcional y Datos de Demostración

### Cuentas de prueba

Los inicializadores de Room contienen siete cuentas para recorrer los perfiles de la aplicación. Corresponden al conjunto de datos demostrativo, no a accesos de servicios externos.

| Cuenta de demostración | Rol |
| :--- | :--- |
| `matias.reyes@tallerlavina.cl` | Persona natural |
| `sebastian.munoz@chocolateriaquillay.cl` | Persona natural |
| `contacto@pasteleriabellaitalia.cl` | Empresa |
| `benjamin.aliste@mastermartini.cl` | Administrador |
| `jesus.amaya@mastermartini.cl` | Administrador |
| `valentina.rojas@mastermartini.cl` | Chef asesor |
| `camila.soto@mastermartini.cl` | Marketing |

La clave de demostración está definida en `InicializadorDatos.kt`. Utilizar únicamente los accesos locales autorizados para la demostración. No publicar ni utilizar contraseñas reales en el repositorio. También se puede crear una cuenta de persona o empresa con datos ficticios desde el formulario.

### Consulta de ejemplo

| Dato | Valor |
| :--- | :--- |
| Código | `D3A0B2C4E6F819203A4B5C6D` |
| Solicitante ficticia | Camila Isabel Contreras Mella |
| Asunto | Información de productos |
| Estado inicial | Respondida |
| Tema | Formato de cobertura Caravella Dark Disc 60 % y distribuidores |

Para revisar el ejemplo, ingresar como invitado, abrir Contacto y consultar el código. Se debe visualizar la solicitud precargada y su respuesta administrativa. Para comprobar el flujo completo, crear otra solicitud con datos ficticios, ingresar como administrador en la misma instalación, responder y volver a consultar el código.

### Matriz de comprobación manual

La siguiente matriz reúne los casos de comprobación manual del MVP y el resultado esperado para cada operación.

| ID | Funcionalidad | Acción | Resultado esperado |
| :--- | :--- | :--- | :--- |
| VF-01 | Arranque | Instalar y abrir por primera vez | Inicialización y navegación sin bloqueo |
| VF-02 | Invitado | Continuar sin cuenta | Acceso a pantallas públicas |
| VF-03 | Navegación | Recorrer destinos y volver | Rutas y barras coherentes |
| VF-04 | Catálogo | Buscar y filtrar productos | Resultados según los criterios |
| VF-05 | Ficha técnica | Abrir un producto | Información correspondiente al identificador |
| VF-06 | Recetas | Abrir una receta | Ingredientes e instrucciones disponibles |
| VF-07 | PDF | Generar documento de receta | Documento generado y acción de compartir disponible |
| VF-08 | Cursos | Abrir un curso y sus módulos | Contenido y progreso según cuenta |
| VF-09 | Videos | Reproducir el recurso de ejemplo | Controles y reproducción correctos |
| VF-10 | Multimedia | Salir de una reproducción | Gestión del estado y recursos de reproducción |
| VF-11 | Registro persona | Ingresar datos ficticios válidos | Cuenta creada |
| VF-12 | Registro empresa | Probar RUT inválido y luego válido | Error específico y registro válido |
| VF-13 | Validación | Enviar campos obligatorios vacíos | Errores asociados a los campos |
| VF-14 | Login | Ingresar cuenta válida de prueba | Destino según perfil |
| VF-15 | Login inválido | Ingresar una clave incorrecta | Mensaje claro y acceso rechazado |
| VF-16 | Recuperación | Seleccionar opción de contraseña olvidada | Acceso al flujo de contacto |
| VF-17 | Contacto invitado | Crear solicitud ficticia | Confirmación y código generado |
| VF-18 | Seguimiento | Consultar código inicial | Solicitud respondida y detalle disponible |
| VF-19 | Código incorrecto | Consultar un código inexistente | Mensaje sin exponer otras consultas |
| VF-20 | Contacto registrado | Crear solicitud con sesión activa | Historial asociado a la cuenta |
| VF-21 | Administración | Responder una solicitud | Respuesta y estado visibles al consultar |
| VF-22 | Favoritos | Agregar y retirar un producto | Colección actualizada sin aviso por favorito |
| VF-23 | Valoración | Valorar un contenido permitido | Valoración registrada según reglas |
| VF-24 | Perfil | Editar datos válidos | Información actualizada |
| VF-25 | Galería | Seleccionar una imagen de prueba | Foto de perfil actualizada |
| VF-26 | Cámara | Capturar imagen no personal | Imagen visible tras aceptar |
| VF-27 | Cancelación | Cancelar la selección de imagen | Regreso sin pérdida del estado anterior |
| VF-28 | Escáner | Leer un código de artículo del catálogo | Identificación del producto correspondiente |
| VF-29 | Ubicación | Autorizar ubicación y buscar locales | Información y referencias disponibles |
| VF-30 | Permisos | Denegar cámara o ubicación | Mensaje o alternativa según el recurso |
| VF-31 | Contraste | Activar alto contraste | Paleta y legibilidad actualizadas |
| VF-32 | Escala de texto | Modificar preferencia de fuente | Tamaño de texto adaptado |
| VF-33 | Adaptabilidad | Probar orientación y tamaños de ventana | Reorganización de elementos visuales |
| VF-34 | Carga | Ejecutar una operación de guardado | Retroalimentación y estado final |
| VF-35 | Persistencia | Cerrar y volver a abrir | Datos y preferencias conservados |
| VF-36 | Gestión CRUD | Crear, editar y eliminar un registro de prueba | Operación reflejada en el listado |
| VF-37 | Permisos por rol | Ingresar como chef o marketing | Menú de gestión según perfil |
| VF-38 | Notificaciones | Consultar y marcar un aviso leído | Estado de lectura actualizado |
| VF-39 | Cierre de sesión | Cerrar sesión y acceder a cuenta | Retorno al flujo de autenticación |
| VF-40 | APK | Generar e instalar el APK debug | Instalación y apertura correctas |

### Inspección estática y depuración

Ejecutar `lintDebug` para revisar advertencias y utilizar **Logcat** para diagnosticar errores durante la ejecución. Android Studio incluye herramientas de inspección de layout, base de datos y dispositivo que permiten comprobar los flujos del MVP.

---

<a id="problemas"></a>
## 🩺 Solución de Problemas Frecuentes

| Situación | Revisión recomendada |
| :--- | :--- |
| Error durante Gradle Sync | Comprobar red, repositorios, AGP, Gradle Wrapper y JDK compatible |
| SDK no encontrado | Instalar API 37 y verificar la ubicación del SDK en Android Studio |
| `R.font` o recurso no encontrado | Revisar los recursos de `res/font`, `res/drawable` y `res/raw` |
| Dispositivo virtual no disponible | Abrir Device Manager, iniciar el emulador y esperar su arranque |
| Teléfono no reconocido | Revisar USB, depuración, autorización y `adb devices` |
| APK no encontrado | Ejecutar `apkMasterMartiniChile` y abrir la ruta de salida indicada |
| Error de firma al instalar | Verificar la versión instalada y respaldar los datos antes de desinstalar si fuera necesario |
| Error de integridad del esquema Room | Si es una revisión con esquema diferente y no se necesita conservar datos, reinstalar desde cero, sin borrar datos sin respaldo |
| Código de consulta sin resultados | Verificar el código y que se consulte en la instalación donde existe el registro |
| Imágenes remotas o rutas no cargan | Revisar conexión y disponibilidad de servicios externos |
| Cámara, voz o ubicación sin respuesta | Verificar permisos, disponibilidad de hardware o servicio y configuración del dispositivo |
| El video no reproduce | Verificar que el archivo de ejemplo exista y revisar Logcat |

No es necesario cambiar el esquema de Room, los niveles SDK o las dependencias únicamente para intentar resolver un problema de entorno. Primero identificar la causa a partir del mensaje de compilación o ejecución.

---

<a id="funcionalidades-tecnicas"></a>
## 📚 Funcionalidades Técnicas Implementadas

El MVP integra las siguientes capacidades técnicas para organizar los datos, mantener la coherencia visual y facilitar la interacción con los recursos de Android.

| Área técnica | Implementación | Aplicación en Master Martini |
| :--- | :--- | :--- |
| Arquitectura y colaboración | MVVM, separación de responsabilidades, Git y GitHub | Estructura de capas, módulo `app` y flujo colaborativo |
| Interfaz declarativa | Jetpack Compose, Material 3 y componentes reutilizables | Inicio, tarjetas, formularios y sistema visual compartido |
| Diseño adaptable | Window Size Classes y composición adaptable | `WindowSizeUtils`, cuadrículas, diálogos y tarjetas adaptables |
| Navegación | Rutas, NavHost y barras de navegación | `Screen`, `AppNavigation`, barras públicas y menú de gestión |
| Formularios y validaciones | Estado reactivo, reglas de entrada y paso de información | Registro persona/empresa, acceso, contacto, perfil y gestión |
| Estados y animaciones | Retroalimentación visual y persistencia de preferencias | StateFlow, indicadores de operación, alto contraste, escala de texto y DataStore |
| Cámara y galería | Activity Result API y estado de imagen | Editor de foto de perfil, galería, cámara y escáner |
| Persistencia local | Room, SQLite, DAO y datos relacionales | Catálogo, perfiles, favoritos, progreso, valoraciones, contacto y administración |
| Multimedia y documentos | Media3, Coil y PdfDocument | Videos técnicos, imágenes y documentos de recetas |

---

<a id="alcance"></a>
## 🛡️ Alcance Técnico y Consideraciones

- **MVP:** prototipo funcional de la plataforma móvil de Master Martini Chile.
- **Persistencia:** el almacenamiento principal se realiza en Room/SQLite. Las consultas, perfiles, favoritos y respuestas no se sincronizan automáticamente entre instalaciones.
- **Datos de prueba:** utilizar datos ficticios, sintéticos o autorizados. No registrar RUT, teléfonos, fotografías o credenciales personales reales durante las demostraciones.
- **Autenticación y roles:** mecanismos de control locales adecuados para demostrar flujos. La gestión de cuentas no sustituye la seguridad de una solución productiva.
- **Conectividad:** no requiere un backend propio, aunque los recursos remotos, voz, rutas, mapas y enlaces pueden necesitar Internet o servicios del dispositivo.
- **Relación comercial:** las solicitudes se registran y atienden en el entorno demostrativo. No existe despacho automático de correos ni integración con sistemas comerciales de la empresa.
- **Privacidad:** no compartir códigos de seguimiento de solicitudes privadas ni información personal. El código incluido en este README corresponde exclusivamente al dato de demostración.
- **Propiedad intelectual:** marcas, logotipos, tipografías y recursos audiovisuales pertenecen a sus respectivos titulares. Su presencia en el proyecto no implica una autorización de redistribución comercial.
- **Compatibilidad:** API 26 es el mínimo declarado. Las pruebas deben considerar la versión real del sistema, los permisos, las capacidades del hardware y las dependencias.

---

<a id="versionado"></a>
## 🌿 Flujo de Trabajo y Versionado

### Organización de ramas

| Rama | Finalidad |
| :--- | :--- |
| `main` | Código estable y versiones consolidadas |
| `develop` | Integración de funcionalidades del equipo |
| `feature/*` | Desarrollo aislado de una funcionalidad o conjunto de cambios |

La trazabilidad de las contribuciones se conserva mediante Git y GitHub. Para consultar la evolución real del proyecto, revisar el historial de la rama correspondiente. La organización del trabajo se apoya en tareas y seguimiento colaborativo.

### Convención de commits

Se recomienda mantener **Conventional Commits** con alcance descriptivo:

| Tipo | Uso | Ejemplo ilustrativo |
| :--- | :--- | :--- |
| `feat` | Funcionalidad | `feat(contacto): incorporar seguimiento de consultas` |
| `fix` | Corrección | `fix(registro): corregir validación de teléfono` |
| `refactor` | Reorganización interna | `refactor(room): organizar acceso a datos locales` |
| `style` | Cambios de estilo o formato | `style(ui): unificar espaciado de formularios` |
| `docs` | Documentación | `docs(readme): documentar ejecución y funcionalidades del MVP` |
| `chore` | Mantenimiento | `chore(gradle): actualizar configuración de construcción` |
| `test` | Pruebas | `test(validacion): incorporar casos de comprobación` |

### Versionado

| Versión | Alcance |
| :--- | :--- |
| `1.0.0` | MVP Android: interfaz nativa, MVVM, persistencia local, gestión de estado, navegación y recursos del dispositivo |

Los archivos generados (`build/`, `.gradle/`, `local.properties`, APK, AAB y archivos de firma) se excluyen mediante `.gitignore`. El Gradle Wrapper y el código fuente permiten reconstruir el proyecto sin incorporar los artefactos de construcción al historial.

---

<a id="referencias"></a>
## 🔗 Documentación Técnica de Referencia

| Recurso | Enlace |
| :--- | :--- |
| Kotlin | [Documentación oficial](https://kotlinlang.org/docs/home.html) |
| Android Studio | [Android Developers](https://developer.android.com/studio) |
| Jetpack Compose | [Documentación de Compose](https://developer.android.com/develop/ui/compose) |
| Arquitectura Android | [Guía de arquitectura](https://developer.android.com/topic/architecture) |
| Diseño adaptable | [Build adaptive apps](https://developer.android.com/develop/ui/compose/build-adaptive-apps) |
| Navigation Compose | [Navegación](https://developer.android.com/develop/ui/compose/navigation) |
| Room | [Persistencia con Room](https://developer.android.com/training/data-storage/room) |
| DataStore | [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) |
| Activity Result API | [Resultados de actividades](https://developer.android.com/training/basics/intents/result) |
| CameraX | [CameraX](https://developer.android.com/media/camera/camerax) |
| ML Kit | [Barcode scanning](https://developers.google.com/ml-kit/vision/barcode-scanning/android) |
| Media3 | [ExoPlayer](https://developer.android.com/media/media3/exoplayer) |
| Gradle | [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html) |
| GitHub | [Documentación](https://docs.github.com/es) |
| Conventional Commits | [Especificación](https://www.conventionalcommits.org/es/v1.0.0/) |

---

<p align="center">
  <strong>🍫 Master Martini App · 1.0.0</strong><br>
  Grupo 1 · Benjamín Aliste y Jesús Amaya<br>
  DSY1105 - Desarrollo de Aplicaciones Móviles · Duoc UC
</p>
