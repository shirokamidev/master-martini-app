# 🍫 Master Martini App - Plataforma Móvil de Contenidos Técnicos y Atención al Cliente

![Android](https://img.shields.io/badge/Android-API_26%2B-3DDC84?style=flat&logo=android&logoColor=white) ![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?style=flat&logo=kotlin&logoColor=white) ![Compose](https://img.shields.io/badge/Jetpack_Compose-2026.02.01-4285F4?style=flat&logo=jetpackcompose&logoColor=white) ![Material](https://img.shields.io/badge/Material-3-6750A4?style=flat) ![Room](https://img.shields.io/badge/Room-2.8.4-3DDC84?style=flat) ![SQLite](https://img.shields.io/badge/SQLite-Persistencia-003B57?style=flat&logo=sqlite&logoColor=white) ![DataStore](https://img.shields.io/badge/DataStore-1.1.1-0052CC?style=flat) ![MVVM](https://img.shields.io/badge/Arquitectura-MVVM-8A2BE2?style=flat) ![Gradle](https://img.shields.io/badge/Gradle-9.6.0-02303A?style=flat&logo=gradle&logoColor=white) ![Android Studio](https://img.shields.io/badge/Android_Studio-IDE-3DDC84?style=flat&logo=androidstudio&logoColor=white) ![GitHub](https://img.shields.io/badge/GitHub-Version_Control-181717?style=flat&logo=github&logoColor=white) ![Version](https://img.shields.io/badge/Versi%C3%B3n-2.0.0-00473E?style=flat) ![Grupo](https://img.shields.io/badge/Grupo-1-8A2BE2?style=flat)

![Java](https://img.shields.io/badge/Java-21-E34F26?style=flat&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?style=flat&logo=springboot&logoColor=white) ![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-2026.0.0-6DB33F?style=flat&logo=spring&logoColor=white) ![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-47A248?style=flat&logo=mongodb&logoColor=white) ![Retrofit](https://img.shields.io/badge/Retrofit-3.0.0-48B983?style=flat) ![Maven](https://img.shields.io/badge/Maven-3.9.15-C71A36?style=flat&logo=apachemaven&logoColor=white) ![JWT](https://img.shields.io/badge/JWT-JJWT_0.13.0-00473E?style=flat) ![Swagger](https://img.shields.io/badge/Swagger-OpenAPI-85EA2D?style=flat&logo=swagger&logoColor=white) ![Pruebas](https://img.shields.io/badge/Pruebas-186%2F186-238636?style=flat)

> **Master Martini App** es un producto mínimo viable (MVP) para Android, orientado a acercar los productos, recetas, cursos y videos técnicos de Master Martini Chile a emprendedores y profesionales del rubro gastronómico. Reúne una experiencia de exploración, aprendizaje y contacto con una interfaz de administración para mantener la información del prototipo. La aplicación Android utiliza **Kotlin, Jetpack Compose, Material 3 y MVVM**. Se comunica mediante **Retrofit** con una API REST distribuida en microservicios **Spring Boot**, con **MongoDB Atlas**, autenticación **JWT**, Eureka y Spring Cloud Gateway. Room y DataStore conservan información auxiliar y preferencias del dispositivo.

| Antecedente | Información |
| :--- | :--- |
| Proyecto | MVP Master Martini App |
| Organización de referencia | Master Martini Chile SPA |
| Institución | Duoc UC |
| Asignatura | DSY1105 - Desarrollo de Aplicaciones Móviles |
| Equipo | Grupo 1 |
| Versión | `2.0.0` |
| Repositorio | [shirokamidev/master-martini-app](https://github.com/shirokamidev/master-martini-app) |
| Plataforma | Android nativo y API REST |

---

## 📑 Tabla de Contenidos

- [👥 Equipo de Desarrollo (Grupo 1)](#equipo)
- [🎯 Contexto del Negocio y Alcance](#contexto)
- [🛠️ Tecnologías y Configuración Técnica](#tecnologias)
- [🏗️ Arquitectura MVVM y Organización de Archivos](#arquitectura)
- [🏗️ Arquitectura Distribuida y Microservicios](#microservicios)
- [🎨 Identidad Visual, Atomic Design y Accesibilidad](#diseno)
- [🧭 Navegación, Perfiles y Permisos](#navegacion)
- [🧠 Gestión de Estado, Animaciones y Componentes](#estado)
- [🗄️ Persistencia con MongoDB Atlas, Room y DataStore](#persistencia)
- [🏠 Inicio, Exploración y Catálogo](#catalogo)
- [👨‍🍳 Recetas, Cursos y Videos Técnicos](#contenidos)
- [📍 Puntos de Venta, Ubicación y Escáner](#ubicaciones)
- [🔐 Autenticación, Registro y Validaciones](#seguridad)
- [👤 Perfil, Favoritos y Notificaciones](#perfil)
- [💬 Contacto, Recuperación y Seguimiento de Consultas](#contacto)
- [⚙️ Panel de Gestión y Operaciones CRUD](#administracion)
- [📱 Recursos Nativos e Integraciones](#nativos)
- [☁️ MongoDB Atlas y Variables de Entorno](#atlas)
- [▶️ Arranque del Backend en IntelliJ IDEA](#arranque-backend)
- [🚀 Instalación y Ejecución Local](#ejecucion)
- [📦 Compilación y Generación del APK Debug](#apk)
- [🔏 Generación del APK Release Firmado](#firma)
- [🧪 Validación Funcional y Datos de Demostración](#pruebas)
- [🧪 Pruebas Automatizadas y Reportes HTML](#automatizadas)
- [🩺 Solución de Problemas Frecuentes](#problemas)
- [📚 Funcionalidades Técnicas Implementadas](#funcionalidades-tecnicas)
- [🛡️ Alcance Técnico y Consideraciones](#alcance)
- [🌿 Flujo de Trabajo y Versionado](#versionado)
- [🔗 Documentación Técnica de Referencia](#referencias)

---

<a id="equipo"></a>
## 👥 Equipo de Desarrollo (Grupo 1)

| Integrante | GitHub | Proyecto |
| :--- | :--- | :--- |
| **Benjamín Aliste** | [@shirokamidev](https://github.com/shirokamidev) | Desarrollo móvil y backend |
| **Jesús Amaya** | [@Jesusamayap](https://github.com/Jesusamayap) | Desarrollo móvil y backend |

### Organización colaborativa

El proyecto integra el desarrollo de pantallas, componentes visuales, lógica de presentación, API REST, persistencia documental y funcionalidades nativas. Git y GitHub permiten organizar el código, registrar los cambios y mantener la trazabilidad del trabajo de ambos integrantes. La integración se realiza mediante la rama `develop`, con ramas de funcionalidad para separar los cambios y una rama `main` destinada a la versión estable. El historial de commits permite identificar las contribuciones individuales. Trello se utiliza para la planificación y el seguimiento de tareas del equipo.

---

<a id="contexto"></a>
## 🎯 Contexto del Negocio y Alcance

**Master Martini Chile SPA** comercializa insumos para alimentos y busca fortalecer el vínculo con clientes actuales y potenciales a través de contenido técnico relacionado con sus productos. La aplicación está dirigida a profesionales y emprendedores de panadería, pastelería, chocolatería, heladería, restaurantes, casinos y otros negocios gastronómicos.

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

La versión 2.0.0 conserva las funcionalidades de la aplicación móvil e integra una API REST propia. Los datos de negocio se almacenan en MongoDB Atlas y los cambios se consultan desde distintos dispositivos conectados al mismo backend. El servidor se ejecuta localmente para el MVP.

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
| JDK de Gradle | `25` | Entorno de ejecución configurado en el daemon Gradle |
| Compatibilidad Java del código | `JavaVersion.VERSION_11` | Nivel `sourceCompatibility` y `targetCompatibility` declarado |
| Compile SDK | `37` | API de Android utilizada para compilar |
| Target SDK | `37` | API objetivo declarada |
| Minimum SDK | `26` (Android 8.0) | Límite mínimo de instalación declarado |
| Version code / name | `2` / `2.0.0` | Identificación de la versión |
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
| CameraX (Core, Camera2, Lifecycle, View) | `1.4.2` | Cámara y análisis de imágenes |
| ML Kit Barcode Scanning | `17.3.0` | Reconocimiento de códigos de barras |
| Kotlin Coroutines / Flow | Dependencias utilizadas por el proyecto | Operaciones asíncronas y estado observable |
| Retrofit y Gson Converter | `3.0.0` | Cliente HTTP y conversión JSON |
| Concurrent Futures / KTX | `1.2.0` | Integración de tareas asíncronas |

Las versiones móviles corresponden a `mobile/gradle/libs.versions.toml`, `mobile/app/build.gradle.kts` y `mobile/gradle/wrapper/gradle-wrapper.properties`.

### Backend y herramientas de desarrollo

| Tecnología | Versión o configuración | Responsabilidad |
| :--- | :--- | :--- |
| Java (Eclipse Temurin) | `21` | Compilación y ejecución del backend |
| Spring Boot | `4.2.0` | Servicios REST y configuración |
| Spring Cloud | `2026.0.0` | Eureka, Gateway y OpenFeign |
| Maven Wrapper | Maven `3.9.15`, wrapper `3.3.4` | Construcción y pruebas de los módulos |
| Spring Data MongoDB | Gestionada por Spring Boot | Documentos, repositorios y consultas |
| MongoDB Atlas | Clúster administrado | Persistencia de negocio |
| Spring Security | Gestionada por Spring Boot | Autenticación, autorización y filtros |
| JJWT | `0.13.0` | Firma y validación de JWT |
| Jakarta Validation | Gestionada por Spring Boot | Validaciones de solicitudes |
| springdoc OpenAPI | `3.2.1` | Documentación y Swagger UI |
| Lombok | Gestionada por Spring Boot | Generación de código repetitivo |
| Spring Boot Actuator | Gestionada por Spring Boot | Estado de salud |
| IntelliJ IDEA | IDE Java y Maven | Desarrollo y ejecución de los servicios |
| Visual Studio Code | MongoDB for VS Code | Administración y carga de documentos |

El JDK del backend es Java 21. El proyecto móvil mantiene compatibilidad JVM 11 en el código generado y selecciona JDK 25 para Gradle mediante `mobile/gradle/gradle-daemon-jvm.properties`.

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
| `data/repository` | Operaciones de negocio, sincronización y coordinación de datos |
| `data/remote` | Retrofit, DTO, errores HTTP y acceso a recursos REST |
| `data/local/room` | Base auxiliar, DAO, entidades, migraciones e identificadores remotos |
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
├── backend/                         # mastermartini-api
│   ├── .mvn/wrapper/
│   ├── pom.xml
│   ├── mvnw
│   ├── mvnw.cmd
│   ├── carga_inicial.mongodb.js
│   ├── ms-registry/
│   ├── ms-accesos/
│   ├── ms-usuarios/
│   ├── ms-catalogo/
│   ├── ms-recetas/
│   ├── ms-contenidos/
│   ├── ms-ubicaciones/
│   ├── ms-comunicaciones/
│   ├── ms-archivos/
│   └── ms-gateway/
├── mobile/                          # mastermartini-mobile
│   ├── app/
│   │   ├── build.gradle.kts
│   │   └── src/
│   │       ├── main/
│   │       │   ├── AndroidManifest.xml
│   │       │   ├── java/cl/duoc/mastermartini/
│   │       │   │   ├── MainActivity.kt
│   │       │   │   ├── data/
│   │       │   │   │   ├── local/datastore/
│   │       │   │   │   ├── local/room/
│   │       │   │   │   │   ├── dao/
│   │       │   │   │   │   └── entity/
│   │       │   │   │   ├── remote/
│   │       │   │   │   ├── repository/
│   │       │   │   │   └── notification/
│   │       │   │   ├── domain/model/
│   │       │   │   ├── domain/usecase/validation/
│   │       │   │   ├── presentation/
│   │       │   │   │   ├── auth, home, splash, explorar
│   │       │   │   │   ├── catalogo, recetas, contenido, cursos, videos
│   │       │   │   │   ├── contacto, perfil, favoritos, gestion
│   │       │   │   │   └── dondecomprar, scanner
│   │       │   │   ├── ui/
│   │       │   │   │   ├── components/
│   │       │   │   │   ├── design/ (atoms, molecules, organisms, templates, foundations)
│   │       │   │   │   ├── navigation/
│   │       │   │   │   ├── theme/
│   │       │   │   │   └── utils/
│   │       │   │   └── util/
│   │       │   └── res/
│   │       ├── test/
│   │       └── androidTest/
│   ├── gradle/
│   ├── gradle.properties
│   ├── gradlew.bat
│   └── settings.gradle.kts
├── docs/
│   ├── diagramas/
│   └── pruebas/
├── .gitignore
└── README.md
```

El backend se importa desde `backend/pom.xml`. Android Studio abre `mobile/`, cuyo proyecto se denomina `mastermartini-mobile` y cuyo módulo es `app`. En `backend/` se crea el archivo privado `.env` siguiendo la configuración indicada más adelante.

### Flujo de inicialización

1. `MainActivity.kt` inicia la composición y el entorno de navegación.
2. La pantalla de inicio prepara los datos y el estado de sesión.
3. `BaseDatosAplicacion` obtiene la instancia Room asociada al contexto de aplicación.
4. Los inicializadores y el callback preparan roles y ubicaciones auxiliares. La información comercial y los perfiles se obtienen desde la API.
5. `RouteGuard` determina el destino inicial según el estado de sesión y el rol.
6. Las pantallas consumen estados observables de los ViewModels. Los repositorios sincronizan la información de MongoDB mediante la API y actualizan las representaciones de Room.

---

<a id="microservicios"></a>
## 🏗️ Arquitectura Distribuida y Microservicios

El proyecto se divide en una aplicación Android y diez módulos Maven. Ocho servicios contienen lógica de negocio, mientras Registry registra las instancias y Gateway concentra el acceso de los clientes. Cada servicio de negocio posee su propia base lógica en el mismo clúster Atlas.

![Arquitectura distribuida de Master Martini App](docs/diagramas/arquitectura-distribuida.png)

| Módulo | Puerto | Base de datos | Responsabilidad |
| :--- | :---: | :--- | :--- |
| `ms-registry` | 8761 | — | Registro y descubrimiento mediante Eureka |
| `ms-accesos` | 8081 | `master_martini_accesos` | Cuentas, credenciales, autenticación y emisión de JWT |
| `ms-usuarios` | 8082 | `master_martini_usuarios` | Perfiles, intereses, favoritos, preferencias y suscripciones |
| `ms-catalogo` | 8083 | `master_martini_catalogo` | Productos, categorías, valoraciones y productos por empresa |
| `ms-recetas` | 8084 | `master_martini_recetas` | Recetas, categorías y valoraciones |
| `ms-contenidos` | 8085 | `master_martini_contenidos` | Cursos, videos, módulos, progreso y valoraciones |
| `ms-ubicaciones` | 8086 | `master_martini_ubicaciones` | Regiones, comunas, empresas y puntos de venta |
| `ms-comunicaciones` | 8087 | `master_martini_comunicaciones` | Consultas, mensajes, novedades, notificaciones y lecturas |
| `ms-archivos` | 8088 | `master_martini_archivos` | Archivos multimedia, GridFS y video de ejemplo |
| `ms-gateway` | 8080 | — | Enrutamiento REST hacia los servicios registrados |

### Capas de los servicios

| Componente | Responsabilidad |
| :--- | :--- |
| `controller` | Contratos REST, recepción de DTO y respuestas HTTP |
| `service` | Reglas de negocio y coordinación de operaciones |
| `repository` | Consultas y persistencia mediante Spring Data MongoDB |
| `model` | Documentos y modelos de dominio |
| `dto` | Datos de entrada y salida de la API |
| `security` | Configuración de Spring Security, filtros JWT y control de acceso |
| `exception` | Tratamiento centralizado de errores |
| Clientes Feign | Consultas internas entre servicios según las dependencias del dominio |

Los controladores delegan las operaciones a los servicios. Las solicitudes se validan con Jakarta Validation y las reglas del negocio se comprueban antes de guardar. Los servicios consultan sus repositorios mediante interfaces de Spring Data. Los DTO separan el contrato HTTP de los documentos persistidos.

### Descubrimiento, Gateway y comunicación interna

- Eureka se encuentra en `http://localhost:8761/`. Los ocho servicios y Gateway se registran como clientes, por lo que se esperan nueve aplicaciones registradas.
- Gateway utiliza rutas explícitas con URI `lb://ms-nombre`. Spring Cloud resuelve la instancia a través de Eureka.
- Los servicios de negocio y Registry escuchan en `127.0.0.1`. Gateway escucha en `0.0.0.0:8080` y es el único punto de entrada previsto para los celulares.
- OpenFeign permite validar referencias de otros dominios sin acceder directamente a su base de datos. Existen clientes de acceso, usuarios, catálogo, recetas, contenidos y ubicaciones.
- Las rutas `/api/v1/referencias` son internas y no se publican mediante Gateway. Los servicios aplican sus reglas de autenticación y autorización.

![Flujo de comunicación REST y Feign](docs/diagramas/flujo-api.png)

### Enrutamiento de la API REST

Todas las rutas siguientes utilizan el prefijo `/api/v1/` y se consumen desde Gateway, por ejemplo `http://localhost:8080/api/v1/productos`.

| Servicio | Recursos publicados |
| :--- | :--- |
| Accesos | `accesos`, `cuentas` |
| Usuarios | `perfiles`, `intereses`, `favoritos`, `preferencias`, `suscripciones` |
| Catálogo | `productos`, `categorias-productos`, `valoraciones-productos`, `productos-empresas` |
| Recetas | `recetas`, `categorias-recetas`, `valoraciones-recetas` |
| Contenidos | `contenidos`, `categorias-contenidos`, `modulos`, `progreso-modulos`, `valoraciones-contenidos` |
| Ubicaciones | `puntos-venta`, `empresas`, `regiones`, `comunas` |
| Comunicaciones | `consultas`, `mensajes`, `novedades`, `notificaciones`, `lecturas` |
| Archivos | `archivos` |

| Operación específica | Método y ruta |
| :--- | :--- |
| Iniciar sesión | `POST /api/v1/accesos/login` |
| Registrar cuenta | `POST /api/v1/accesos/registro` |
| Cambiar contraseña | `PUT /api/v1/accesos/clave` |
| Desactivar cuenta | `POST /api/v1/accesos/desactivacion` |
| Consultar catálogo | `GET /api/v1/productos` |
| Crear consulta | `POST /api/v1/consultas` |
| Consultar código de invitado | `POST /api/v1/consultas/seguimiento` |
| Cargar archivo | `POST /api/v1/archivos` (multipart) |
| Descargar archivo | `GET /api/v1/archivos/{id}` |
| Video integrado | `GET /api/v1/archivos/video-ejemplo` |

Los recursos CRUD utilizan los métodos habilitados por cada controlador y sus restricciones de rol. Swagger permite revisar los contratos completos.

### Swagger UI y estado de salud

| Servicio | Swagger UI local | Actuator |
| :--- | :--- | :--- |
| Accesos | [8081](http://localhost:8081/swagger-ui.html) | [Health](http://localhost:8081/actuator/health) |
| Usuarios | [8082](http://localhost:8082/swagger-ui.html) | [Health](http://localhost:8082/actuator/health) |
| Catálogo | [8083](http://localhost:8083/swagger-ui.html) | [Health](http://localhost:8083/actuator/health) |
| Recetas | [8084](http://localhost:8084/swagger-ui.html) | [Health](http://localhost:8084/actuator/health) |
| Contenidos | [8085](http://localhost:8085/swagger-ui.html) | [Health](http://localhost:8085/actuator/health) |
| Ubicaciones | [8086](http://localhost:8086/swagger-ui.html) | [Health](http://localhost:8086/actuator/health) |
| Comunicaciones | [8087](http://localhost:8087/swagger-ui.html) | [Health](http://localhost:8087/actuator/health) |
| Archivos | [8088](http://localhost:8088/swagger-ui.html) | [Health](http://localhost:8088/actuator/health) |
| Registry | [Eureka](http://localhost:8761/) | [Health](http://localhost:8761/actuator/health) |
| Gateway | — | [Health](http://localhost:8080/actuator/health) |

Cada servicio de negocio expone OpenAPI en `/api-docs`. Para probar rutas protegidas se inicia sesión, se obtiene el JWT y se utiliza la autorización Bearer en Swagger o en el cliente HTTP. No se requieren credenciales de Atlas en el cliente REST.

### Respuestas y manejo de errores

| HTTP | Interpretación en la aplicación |
| :---: | :--- |
| 200 / 201 / 204 | Operación correcta según el contrato |
| 400 | Solicitud mal formada o regla de entrada inválida |
| 401 | Credenciales o token inválido, ausente o vencido |
| 403 | Cuenta restringida o permiso insuficiente |
| 404 | Recurso o código no encontrado |
| 409 | Conflicto de datos o registro duplicado |
| 413 | Archivo o solicitud demasiado grande |
| 422 | Validación semántica del formulario |
| 500 | Error interno |
| 503 | Dependencia o servicio no disponible |

Los `GlobalExceptionHandler` manejan las excepciones de negocio y validación. Spring Security responde los errores de autenticación y acceso desde sus filtros. Android interpreta las respuestas mediante `MensajesServicio`, `ErrorServicio` y `ErrorRespuesta`, con mensajes de formulario y diagnóstico técnico en Logcat.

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

Los colores se centralizan en `ui/theme/Color.kt`. Las tipografías se configuran en `Type.kt`. Los archivos `gotham_book.otf`, `gotham_bold.otf` y `cheap_pine_sans.otf` se encuentran en `mobile/app/src/main/res/font/` en el proyecto.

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
## 🗄️ Persistencia con MongoDB Atlas, Room y DataStore

### MongoDB Atlas

MongoDB constituye la fuente de información de negocio. El script `backend/carga_inicial.mongodb.js` crea colecciones, documentos de demostración e índices para ocho bases del clúster. Los servicios utilizan Spring Data MongoDB y referencias mediante identificadores de documentos.

| Base de datos | Colecciones |
| :--- | :--- |
| `master_martini_accesos` | `cuentas` |
| `master_martini_usuarios` | `perfiles`, `intereses`, `favoritos`, `preferencias`, `suscripciones` |
| `master_martini_catalogo` | `productos`, `categorias_productos`, `productos_empresas`, `valoraciones_productos` |
| `master_martini_recetas` | `recetas`, `categorias_recetas`, `valoraciones_recetas` |
| `master_martini_contenidos` | `contenidos`, `categorias_contenidos`, `modulos`, `progreso_modulos`, `valoraciones_contenidos` |
| `master_martini_ubicaciones` | `regiones`, `comunas`, `empresas`, `puntos_venta` |
| `master_martini_comunicaciones` | `consultas`, `mensajes`, `novedades`, `notificaciones`, `lecturas` |
| `master_martini_archivos` | `fs.files`, `fs.chunks` (GridFS) |

El script crea índices únicos para datos como correo, SKU y combinaciones de identificadores según cada colección. Las referencias entre bases se comprueban en la lógica de negocio mediante consultas internas. GridFS divide archivos en fragmentos y conserva sus metadatos. El servicio de archivos limita las solicitudes multipart a 20 MB y sirve también el video integrado en sus recursos.

### Room y SQLite como almacenamiento auxiliar

`BaseDatosAplicacion.kt` mantiene la base `master_martini` con **32 entidades**, esquema `4` y `exportSchema = false`. Room sigue siendo parte de la arquitectura móvil para representar datos sincronizados, mantener relaciones locales y observar cambios desde Compose. No sustituye a MongoDB ni constituye una segunda fuente oficial de información.

| Área | Entidades o tablas auxiliares |
| :--- | :--- |
| Ubicaciones | `region`, `comuna`, `punto_venta` |
| Cuentas | `rol`, `usuario`, `interes`, `usuario_interes` |
| Catálogo | `categoria_producto`, `producto`, `producto_empresa` |
| Recetas y formación | `categoria_receta`, `receta`, `categoria_contenido`, `contenido_tecnico`, `modulo_curso`, `progreso_modulo` |
| Favoritos | `favorito_producto`, `favorito_receta`, `favorito_curso`, `favorito_video` |
| Valoraciones | `valoracion_producto`, `valoracion_receta`, `valoracion_contenido_tecnico` |
| Consultas | `consulta_contacto`, `consulta_mensaje`, `contacto_invitado`, `consulta_invitado`, `respuesta_consulta_invitado` |
| Comunicaciones | `notificacion`, `notificacion_lectura`, `suscripcion` |
| Correspondencia de identificadores | `identificador_remoto` |

`IdentificadorRemotoDao` relaciona los identificadores locales enteros con los identificadores de la API. Room conserva las migraciones 1→2, 2→3 y 3→4 para actualizar el esquema auxiliar. La migración de esquema no significa que los datos de negocio creados en la 1.0.0 se transfieran automáticamente a Atlas.

### Sincronización y actualización de datos

- `InicializadorDatos` prepara roles y el catálogo auxiliar de regiones y comunas.
- `SincronizacionCatalogo` consulta categorías, productos, recetas, contenidos, módulos, empresas, puntos de venta y relaciones comerciales mediante la API pública.
- Las operaciones de sincronización utilizan transacciones de Room y un `Mutex` para coordinar actualizaciones. Las asociaciones remotas permiten actualizar o retirar registros según la información del servidor.
- Los repositorios remotos y sus sincronizadores actualizan la actividad de la cuenta, favoritos, progreso, valoraciones y comunicaciones según las operaciones implementadas.
- `AppNavigation` administra los estados de carga, errores de sincronización y reintentos. Ante una caída del backend no se presenta un conjunto local de demostración como si fuera información vigente.

### DataStore y sesión

`PreferenciasUsuario.kt` mantiene preferencias como alto contraste, escala de texto, notificaciones, vibración y datos de sesión. `TokenSesion.kt` cifra el JWT con AES/GCM y una clave de Android Keystore. Guarda el resultado en el directorio privado sin respaldo automático. La validez y los permisos se comprueban en el servidor al consumir recursos protegidos.

La desinstalación puede eliminar la información auxiliar y preferencias de Android. Los registros de negocio que se guardaron correctamente en Atlas permanecen en el servidor.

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

El reproductor está implementado con Media3 ExoPlayer. Incluye controles de reproducción, progreso, pantalla completa y gestión de errores. El servicio `ms-archivos` entrega el video de ejemplo desde sus recursos mediante `/api/v1/archivos/video-ejemplo`. Las imágenes y otros recursos remotos requieren disponibilidad de su origen.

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

`EscanerScreen.kt` integra **CameraX y ML Kit Barcode Scanning** para analizar códigos mediante la cámara. Los resultados se relacionan con el catálogo sincronizado y permiten identificar un producto cuando el código coincide con un registro disponible. El flujo contempla la solicitud del permiso de cámara y el tratamiento de códigos no disponibles. No realiza transacciones comerciales.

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

### Control de sesión y permisos

- Las cuentas internas disponen de control de vencimiento de sesión por inactividad de 30 minutos, administrado mediante DataStore.
- `LimitadorAccesoLocal` controla intentos fallidos: cinco fallos generan un bloqueo local temporal de diez minutos.
- La navegación y las operaciones administrativas se condicionan al rol de la cuenta.

### Autenticación JWT y Spring Security

![Flujo de autenticación y autorización JWT](docs/diagramas/flujo-jwt.png)

1. Android envía las credenciales a `POST /api/v1/accesos/login` mediante Gateway.
2. `ms-accesos` autentica la cuenta utilizando Spring Security y BCrypt. No almacena la contraseña en texto plano en el documento de credenciales.
3. `JwtUtil` firma el token con el secreto compartido, incluyendo el correo, rol, identificador de usuario, fecha de emisión y expiración de 24 horas.
4. `RetrofitInstance` incorpora `Authorization: Bearer <token>` para las solicitudes autenticadas, excepto login y registro. También existe un cliente público sin token.
5. Cada servicio protegido valida firma y vigencia en `JwtValidationFilter`. Spring Security utiliza sesiones `STATELESS` y comprueba los roles mediante sus reglas y `@PreAuthorize`.
6. Android conserva la sesión cifrada mediante Android Keystore. Cuando la sesión deja de ser válida, debe autenticarse nuevamente.

La contraseña se valida en el backend y la copia auxiliar del perfil en Android no necesita almacenar la clave para autenticar. La autorización de negocio no depende únicamente de que un botón esté oculto en la interfaz. En el entorno local se usa HTTP para depuración. La firma del JWT no cifra el contenido de la petición, por lo que un entorno de distribución requiere HTTPS.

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

Los usuarios pueden organizar productos, recetas, cursos y videos en colecciones personales. Las asociaciones se guardan en el servicio de usuarios y se representan en Room después de sincronizarse. Se visualizan desde `FavoritosScreen.kt`. La acción de agregar un favorito no genera una notificación independiente. Se utiliza la retroalimentación visual del control.

### Notificaciones

La aplicación contempla avisos de respuestas, novedades e intereses mediante `TipoNotificacion`, `EmisorNotificacionesLocales` y `DespachadorNotificacionesPendientes`. Los registros y su estado de lectura se gestionan en el servicio de comunicaciones y se sincronizan con la aplicación. Android puede mostrar avisos locales si el permiso correspondiente se encuentra concedido. No se trata de notificaciones push enviadas desde un servidor.

---

<a id="contacto"></a>
## 💬 Contacto, Recuperación y Seguimiento de Consultas

El módulo reúne formularios de atención, seguimiento de solicitudes y respuestas del administrador. `ContactoScreen.kt`, `ContactoViewModel.kt` y `ContactoRepository.kt` coordinan la interacción con la API de comunicaciones y las representaciones auxiliares de Room.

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

> Para comprobar el flujo completo, enviar una consulta desde un celular, responder desde una cuenta administradora y consultar el código desde otro celular conectado al mismo Gateway. La solicitud y la respuesta quedan registradas en MongoDB Atlas.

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

<a id="atlas"></a>
## ☁️ MongoDB Atlas y Variables de Entorno

### 1. Crear el clúster

1. Ingresar en [MongoDB Atlas](https://cloud.mongodb.com/) y acceder a una cuenta propia.
2. Crear un proyecto, por ejemplo `master-martini-chile`.
3. En **Database / Clusters**, seleccionar **Create** o **Build a Database**.
4. Elegir un plan disponible (Free si satisface las necesidades del MVP), proveedor y región. Asignar el nombre `Cluster0` o uno propio.
5. Esperar que el clúster quede disponible.

### 2. Crear un usuario de base de datos

En **Database & Network Access > Database Users**, seleccionar **Add New Database User** y autenticación mediante contraseña. Definir usuario y contraseña propios. La cuenta que ejecutará la carga debe tener permisos de escritura, creación de colecciones e índices en las ocho bases de Master Martini. No confundir la cuenta de Atlas con el usuario de conexión a la base de datos. En un entorno administrado se pueden separar las credenciales de inicialización de las de ejecución y limitar sus privilegios.

### 3. Autorizar la IP pública

En **IP Access List**, pulsar **Add IP Address > Add Current IP Address** desde el equipo que ejecutará el backend. Confirmar y comprobar el estado `Active`. Si el computador cambia de red, verificar su nueva IP pública de salida y autorizarla si corresponde. No utilizar `0.0.0.0/0` como configuración habitual.

### 4. Obtener la URI de conexión

En el clúster, seleccionar **Connect > Drivers** y copiar la URI que entrega Atlas. Sustituir los marcadores de usuario y contraseña por los datos propios. Si la contraseña contiene caracteres reservados de URI, codificarlos en formato porcentual. Mantener la cadena en una única línea.

```text
mongodb+srv://USUARIO:CLAVE_CODIFICADA@HOST_DEL_CLUSTER/?retryWrites=true&w=majority
```

No se necesita agregar el nombre de una base a esta URI de ejemplo: cada servicio selecciona la suya con `spring.mongodb.database`. Conservar las opciones que entrega Atlas.

### 5. Crear `backend/.env`

En IntelliJ IDEA o Visual Studio Code, crear un archivo llamado exactamente `.env` dentro de `backend/`, junto a `pom.xml` y `carga_inicial.mongodb.js`.

```dotenv
MONGO_URI=mongodb+srv://USUARIO:CLAVE_CODIFICADA@HOST_DEL_CLUSTER/?retryWrites=true&w=majority
JWT_SECRET=REEMPLAZAR_POR_UN_SECRETO_ALEATORIO_PROPIO
```

| Variable | Uso |
| :--- | :--- |
| `MONGO_URI` | Conexión de los ocho servicios de negocio al clúster |
| `JWT_SECRET` | Clave simétrica compartida para firmar y verificar tokens |

Los valores mostrados son marcadores. El archivo utiliza sintaxis de propiedades y debe guardarse sin extensión `.txt`. No incluir comillas innecesarias, saltos de línea dentro de la URI ni credenciales en el README.

`JwtUtil` obtiene los bytes UTF-8 de `JWT_SECRET` y utiliza `Keys.hmacShaKeyFor`. La clave HMAC requiere al menos 32 bytes. Se recomienda generar **64 bytes aleatorios**, representados mediante Base64, y utilizar la misma cadena en todos los servicios. No es necesario generar el JWT manualmente: el servicio de acceso lo emite al autenticar.

**PowerShell**, para generar un valor aleatorio propio:

```powershell
$bytes = New-Object byte[] 64
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
[Convert]::ToBase64String($bytes)
$rng.Dispose()
```

Copiar el resultado como valor de `JWT_SECRET`. La implementación utiliza literalmente sus bytes UTF-8. No se trata de un token ni de la contraseña de Atlas. El `.env` se conserva en un respaldo privado del equipo, separado de GitHub y del APK.

### 6. Instalar las extensiones de VS Code

1. Abrir Visual Studio Code y la vista **Extensions**.
2. Buscar **MongoDB for VS Code**, publicada por MongoDB, e instalarla. [Extensión oficial](https://marketplace.visualstudio.com/items?itemName=mongodb.mongodb-vscode).
3. Si se utiliza **Code Runner** para archivos de otros lenguajes, instalar [Code Runner](https://marketplace.visualstudio.com/items?itemName=formulahendry.code-runner). No se requiere para cargar MongoDB.
4. Abrir la carpeta raíz de Master Martini y seleccionar el icono de MongoDB en la barra lateral.
5. Elegir **Add Connection > Connect with Connection String**, pegar la URI propia y confirmar que figure `Connected`.

### 7. Ejecutar la carga inicial

![Proceso de configuración y carga inicial de MongoDB](docs/diagramas/carga-mongodb.png)

1. Verificar que la conexión activa sea la del clúster destinado a Master Martini y que las bases estén vacías.
2. Abrir `backend/carga_inicial.mongodb.js` desde Explorer.
3. Seleccionar el contenido completo si se va a usar **Run Selected Lines from Playground**, o dejar el cursor en el archivo para ejecutar todo el Playground.
4. Pulsar el triángulo **Run All** de MongoDB en la parte superior derecha o utilizar la paleta de comandos de VS Code para ejecutar el Playground activo. Si no aparece, crear un MongoDB Playground, pegar el script completo y ejecutarlo con la conexión correcta.
5. Confirmar el diálogo de ejecución y revisar **Playground Result / Output**.
6. Refrescar la conexión en la barra lateral. Deben aparecer las ocho bases con sus colecciones, documentos e índices. `files_id_1_n_1` puede aparecer como resultado del último índice creado en GridFS.

El botón genérico **Run Code** de Code Runner no sustituye el comando de MongoDB. El script contiene `use(...)`, operaciones de colecciones e inserciones propias de MongoDB Playground. Ejecutarlo mediante MongoDB evita que se interprete como JavaScript ordinario de Node.js.

La carga inicial está diseñada para una base nueva y contiene inserciones e índices únicos. No repetirla sobre datos existentes para evitar duplicidades o una inicialización parcial. Ante un problema, revisar el resultado y respaldar la información antes de realizar cambios.

### 8. Verificar datos

Expandir las ocho bases `master_martini_*` y revisar, por ejemplo, `cuentas`, `productos`, `recetas` y `consultas`. Las bases administrativas `admin`, `config` y `local` no forman parte de las ocho bases de negocio. Los datos de demostración deben ser ficticios o autorizados.

Referencias: [Conexión a Atlas](https://www.mongodb.com/docs/atlas/connect-to-database-deployment/), [IP Access List](https://www.mongodb.com/docs/atlas/security/add-ip-address-to-list/) y [MongoDB Playgrounds](https://www.mongodb.com/docs/mongodb-vscode/playgrounds/).

---

<a id="arranque-backend"></a>
## ▶️ Arranque del Backend en IntelliJ IDEA

### 1. Importar y configurar Maven

1. Abrir IntelliJ IDEA y seleccionar **Open > backend/pom.xml**, importando como proyecto Maven.
2. En **File > Project Structure**, seleccionar Eclipse Temurin 21 como Project SDK y nivel de lenguaje 21.
3. Revisar **Settings > Build, Execution, Deployment > Build Tools > Maven > Runner** y seleccionar JDK 21.
4. Habilitar Lombok y annotation processing desde **Settings > Build, Execution, Deployment > Compiler > Annotation Processors**.
5. En la ventana Maven, pulsar **Reload All Maven Projects** y esperar la resolución de dependencias.
6. Verificar que `backend/.env` exista con los valores propios. No añadirlo al classpath público ni incluirlo en el APK.

### 2. Perfiles y propiedades

Los ocho servicios de negocio declaran `spring.profiles.active=dev` en `application.properties`. El perfil `application-dev.properties` importa `.env` desde las rutas relativas previstas y configura el puerto, base de datos, Eureka, JWT y Actuator. `application-test.properties` utiliza valores aislados de prueba, puerto aleatorio y desactiva Eureka. Surefire establece el perfil `test` durante las pruebas Maven. Registry y Gateway utilizan su propia configuración en `application.properties`.

### 3. Ejecutar los servicios en orden

![Orden de arranque del backend](docs/diagramas/arranque-backend.png)

Desde cada módulo, abrir su clase `Application` y pulsar el triángulo verde **Run**. Revisar en **Run > Edit Configurations** que el JRE sea Java 21 y que el directorio de trabajo permita resolver `backend/.env`.

| Orden | Módulo | Clase principal | Puerto |
| :---: | :--- | :--- | :---: |
| 1 | Registry | `MsRegistryApplication` | 8761 |
| 2 | Accesos | `MsAccesosApplication` | 8081 |
| 3 | Usuarios | `MsUsuariosApplication` | 8082 |
| 4 | Catálogo | `MsCatalogoApplication` | 8083 |
| 5 | Recetas | `MsRecetasApplication` | 8084 |
| 6 | Contenidos | `MsContenidosApplication` | 8085 |
| 7 | Ubicaciones | `MsUbicacionesApplication` | 8086 |
| 8 | Comunicaciones | `MsComunicacionesApplication` | 8087 |
| 9 | Archivos | `MsArchivosApplication` | 8088 |
| 10 | Gateway | `MsGatewayApplication` | 8080 |

Registry debe estar disponible antes que los clientes. Arrancar Gateway al final facilita comprobar que las instancias de negocio se registraron. Las referencias entre servicios requieren que sus dependencias estén operativas antes de probar transacciones.

### 4. Comprobar el funcionamiento

- Abrir [Eureka](http://localhost:8761/) y comprobar las nueve aplicaciones cliente en estado `UP`.
- Revisar los endpoints Actuator de los diez módulos indicados en la sección de microservicios. El Gateway por sí solo no confirma la salud de MongoDB.
- Abrir [Gateway health](http://localhost:8080/actuator/health) y [catálogo](http://localhost:8080/api/v1/productos). El segundo debe devolver datos del clúster.
- Abrir Swagger de Accesos y autenticar una cuenta de demostración. Probar las operaciones que corresponden al perfil.

### 5. Compilación opcional desde PowerShell

Desde `backend/`:

```powershell
.\mvnw.cmd -version
.\mvnw.cmd clean package -fae
```

Los artefactos se generan en `target/` de cada módulo. Para el flujo de desarrollo habitual es suficiente ejecutar las clases principales desde IntelliJ IDEA.

---

<a id="ejecucion"></a>
## 🚀 Instalación y Ejecución Local

### 1. Requisitos previos

| Herramienta | Configuración |
| :--- | :--- |
| Git | Clonar el repositorio y seleccionar la versión |
| Eclipse Temurin 21 | JDK de los microservicios |
| IntelliJ IDEA | Importar Maven, habilitar Lombok y ejecutar Java |
| MongoDB Atlas | Cuenta, proyecto y clúster accesible |
| Visual Studio Code | MongoDB for VS Code para carga inicial |
| Android Studio | Compatible con AGP 9.5.3 y Gradle 9.6.0 |
| JDK de Gradle | JDK 25 según la configuración del daemon |
| Android SDK | API 37, Platform-Tools y Build-Tools |
| Dispositivo | Emulador o celular Android API 26 o superior |
| Internet | Atlas, dependencias e integraciones externas |

Se recomienda disponer de 16 GB de RAM o más para ejecutar los IDE, los microservicios y el emulador simultáneamente. Maven y Gradle se descargan mediante sus wrappers.

### 2. Obtener el proyecto

```powershell
git clone https://github.com/shirokamidev/master-martini-app.git
cd master-martini-app
```

Para consultar la versión estable mediante su etiqueta:

```powershell
git switch --detach v2.0.0
```

Para trabajar en la rama de integración, utilizar `git switch develop`. También se puede descargar el ZIP del repositorio y extraerlo en una carpeta de trabajo.

### 3. Preparar los datos y el entorno

Completar las secciones [MongoDB Atlas y variables de entorno](#atlas) y [Arranque del backend](#arranque-backend). El servidor debe estar operativo antes de iniciar el cliente Android.

### 4. Abrir el proyecto móvil

1. Abrir Android Studio y seleccionar **Open**.
2. Elegir `MasterMartiniApp/mobile/`, donde se encuentra `settings.gradle.kts`.
3. Abrir **Tools > SDK Manager** e instalar la plataforma API 37, Platform-Tools y Build-Tools.
4. Revisar el JDK de Gradle desde **Settings > Build, Execution, Deployment > Build Tools > Gradle**. El archivo `gradle/gradle-daemon-jvm.properties` selecciona Java 25.
5. Ejecutar **Sync Project with Gradle Files** y comprobar que el módulo `app` esté disponible.

`local.properties` se genera con la ubicación del Android SDK del equipo. No debe copiarse una ruta de otro computador.

### 5. Configurar la URL de la API

El cliente utiliza `MARTINI_API_URL` desde `mobile/gradle.properties`. Gradle incorpora este valor en `BuildConfig.MARTINI_API_URL` al compilar. Retrofit lo usa como dirección base de todos los recursos de la API.

![Conexión de los dispositivos y MongoDB Atlas](docs/diagramas/red-local.png)

| Entorno | Dirección de ejemplo | Dónde se utiliza |
| :--- | :--- | :--- |
| Backend en el PC | `http://localhost:8080/` | Navegador y cliente REST del PC |
| Emulador Android | `http://10.0.2.2:8080/` | Acceso al host del emulador |
| Celular físico | `http://192.168.1.105:8080/` | IPv4 privada real del PC |
| Atlas | URI `mongodb+srv://...` | Solo `backend/.env` |

**Emulador:** dejar comentada la propiedad para utilizar el valor predeterminado, o establecerla explícitamente:

```properties
MARTINI_API_URL=http://10.0.2.2:8080/
```

**Celular físico:** desde PowerShell del PC que ejecuta el backend, obtener la dirección:

```powershell
ipconfig
```

Seleccionar la IPv4 del adaptador de red activo (Wi-Fi o Ethernet), no la puerta de enlace ni las interfaces virtuales. Reemplazar el ejemplo por esa dirección:

```properties
MARTINI_API_URL=http://192.168.1.105:8080/
```

Guardar, sincronizar Gradle y volver a generar el APK. Si cambia la IPv4, actualizar la propiedad y recompilar. El valor debe terminar en `/` para representar la URL base de Retrofit.

Para generar el APK Debug sin modificar `mobile/gradle.properties` ni guardar la IPv4 real en Git, ejecutar desde `mobile/` en PowerShell:

```powershell
$ipv4 = Read-Host "IPv4 privada del PC"
.\gradlew.bat :app:apkMasterMartiniChile "-PMARTINI_API_URL=http://${ipv4}:8080/" --warning-mode fail --no-configuration-cache
```

Mantener comentada la propiedad de ejemplo `MARTINI_API_URL` en el archivo versionado. El APK generado contiene la dirección utilizada al compilar. Se debe conservar fuera del historial Git y compartir únicamente para la demostración autorizada en la red local.

### 6. Comprobar la conexión antes de instalar

- En el PC, comprobar `http://localhost:8080/actuator/health` y `http://localhost:8080/api/v1/productos`.
- En el celular, conectado a la misma red autorizada, abrir `http://192.168.1.105:8080/actuator/health` utilizando la IPv4 real.
- Si el PC responde y el celular no, revisar la conectividad entre dispositivos y las reglas de firewall autorizadas para TCP 8080. No desactivar el firewall ni exponer los puertos internos de los servicios.
- La IP pública autorizada en MongoDB Atlas es diferente de la IPv4 privada del PC. Los celulares no necesitan conectarse directamente al clúster.

### 7. Ejecutar en un emulador

Abrir **Tools > Device Manager**, crear un dispositivo virtual con API 37, iniciarlo y esperar el arranque completo. Seleccionar el módulo `app`, variante `debug`, y pulsar **Run**. Probar la carga del catálogo y el inicio de sesión.

### 8. Ejecutar en un teléfono físico

Activar opciones de desarrollador y depuración USB, conectar el teléfono al PC y aceptar la autorización. Seleccionar el dispositivo en Android Studio y pulsar **Run**, o instalar el APK debug corporativo. Conceder permisos de cámara, ubicación y notificaciones cuando se utilicen las funciones correspondientes.

### ¿Por qué se utiliza IPv4 privada?

El backend del MVP se ejecuta en un computador de desarrollo y no está desplegado en un servidor público. Atlas sí se encuentra en la nube, pero no es el servidor HTTP que consume Retrofit. Por ello la aplicación necesita conocer la dirección accesible del Gateway en la red local. `0.0.0.0` es una dirección de escucha del servidor, no una URL de destino para Android.

En un despliegue remoto se reemplaza la IP privada por la URL HTTPS del Gateway publicado mediante la misma propiedad `MARTINI_API_URL`. El valor local deja de ser necesario. La configuración de red interna, DNS, certificados TLS, secretos, firewall y despliegue de servicios debe adaptarse al entorno correspondiente. No se debe abrir Atlas ni publicar los microservicios individuales directamente para resolver la conexión del teléfono.

---

<a id="apk"></a>
## 📦 Compilación y Generación del APK Debug

### Compilación desde Android Studio

Con `mobile/` abierto en Android Studio y la variante `debug` seleccionada, utilizar **Build > Generate App Bundles or APKs > Generate APKs** (el nombre del menú puede variar según la versión del IDE). Al finalizar, el APK convencional queda en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

### APK con nombre corporativo mediante Gradle

El proyecto incorpora la tarea `apkMasterMartiniChile` en `mobile/app/build.gradle.kts`. Esta ejecuta `assembleDebug`, copia el APK generado y le asigna el nombre corporativo.

**Windows (PowerShell)** — desde la carpeta `mobile/`:

```powershell
.\gradlew.bat :app:apkMasterMartiniChile
```

**Linux / macOS** — desde la carpeta `mobile/`:

```bash
chmod +x gradlew
./gradlew :app:apkMasterMartiniChile
```

Al terminar correctamente, Gradle debe informar `BUILD SUCCESSFUL`. El archivo resultante se encuentra en:

```text
app/build/outputs/apk/master-martini-chile/Master Martini Chile.apk
```

Para abrir la carpeta en Windows desde `mobile/`:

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

El APK debug utiliza firma de depuración y está destinado a la instalación y comprobación del MVP. Si Android rechaza la actualización por una firma incompatible, conservar los datos necesarios antes de desinstalar la aplicación.

---

<a id="firma"></a>
## 🔏 Generación del APK Release Firmado

La firma digital permite a Android verificar la integridad del APK y la identidad de la clave que lo firma. Un archivo `.jks` es un almacén de claves que contiene la clave privada y su certificado. No es el APK ni el secreto JWT. Se conserva en una ubicación privada y se reutiliza para firmar las actualizaciones del mismo paquete.

### 1. Crear o seleccionar el almacén de claves

1. Abrir `mobile/` en Android Studio y seleccionar **Build > Generate Signed App Bundle or APK**.
2. Elegir **APK** y pulsar **Next**. Seleccionar `mastermartini-mobile.app`.
3. En **Key store path**, seleccionar **Create new** si todavía no existe un almacén. Si ya existe, elegir **Choose existing** y reutilizarlo.
4. Definir una ruta privada fuera del repositorio, por ejemplo una carpeta `MasterMartiniApp-firma` dentro del perfil de Windows.
5. Establecer una contraseña propia, alias `mastermartini`, contraseña de clave y validez (por ejemplo, 25 años). Completar los campos del certificado con los datos del responsable y la organización correspondiente.
6. Confirmar la creación del `.jks`, introducir los datos solicitados y pulsar **Next**.

### 2. Generar la variante Release

Seleccionar `release` y pulsar **Create**. El APK firmado puede quedar en `mobile/app/release/app-release.apk` o en `mobile/app/build/outputs/apk/release/app-release.apk`, según el destino seleccionado y la salida de Gradle.

> La configuración actual permite HTTP en `debug`, pero lo deshabilita en `release`. Un APK Release firmado puede instalarse correctamente y aun así no conectarse al Gateway HTTP local. Para la demostración funcional en la red local se utiliza el APK debug. Para usar Release con la API se requiere configurar un endpoint HTTPS accesible y reconstruirlo. La firma por sí sola no cambia la conectividad.

### 3. Buscar los archivos generados

Desde PowerShell en la raíz del repositorio:

```powershell
Get-ChildItem -Path "$env:USERPROFILE\MasterMartiniApp-firma" -Recurse -File
Get-ChildItem -Path ".\mobile" -Filter "*.apk" -Recurse -File | Select-Object FullName, Length, LastWriteTime
```

Para abrir el almacén y la carpeta del APK:

```powershell
explorer.exe "$env:USERPROFILE\MasterMartiniApp-firma"
explorer.exe ".\mobile\app\release"
```

La ruta del almacén depende de la ubicación elegida al crear la clave. El destino del APK se define en el asistente de firma.

### 4. Verificar la firma del APK

Instalar Android SDK Build-Tools desde SDK Manager. Utilizar `apksigner.bat` de una versión instalada y apuntar al APK Release real. Ejemplo desde la raíz del repositorio:

```powershell
$Sdk = "$env:LOCALAPPDATA\Android\Sdk"
$ApkSigner = Get-ChildItem -Path "$Sdk\build-tools" -Filter apksigner.bat -Recurse -File | Select-Object -First 1
& $ApkSigner.FullName verify --verbose --print-certs ".\mobile\app\release\app-release.apk"
```

Si el SDK se encuentra en otra ubicación, utilizar la ruta indicada por Android Studio. Si el APK quedó en `build/outputs/apk/release`, sustituir la ruta del último comando. La verificación debe concluir sin errores y mostrar la información del certificado. Guardar el `.jks` y sus contraseñas de forma privada y respaldada. No publicar claves de firma, archivos `.env` ni rutas personales en GitHub.

El APK debug utiliza automáticamente la firma de depuración. Si existe una instalación con la misma identidad de paquete y una firma diferente, Android puede rechazar una actualización. Respaldar los datos necesarios antes de desinstalar. Un APK Release firmado no equivale a una publicación en Google Play.

Referencia: [Firma de aplicaciones Android](https://developer.android.com/studio/publish/app-signing).

---

<a id="pruebas"></a>
## 🧪 Validación Funcional y Datos de Demostración

### Cuentas de prueba

El script `backend/carga_inicial.mongodb.js` contiene siete cuentas ficticias de demostración para recorrer los perfiles. El inicio de sesión consulta `ms-accesos` y sus documentos de credenciales.

| Cuenta de demostración | Rol |
| :--- | :--- |
| `matias.reyes@tallerlavina.cl` | Persona natural |
| `sebastian.munoz@chocolateriaquillay.cl` | Persona natural |
| `contacto@pasteleriabellaitalia.cl` | Empresa |
| `benjamin.aliste@mastermartini.cl` | Administrador |
| `jesus.amaya@mastermartini.cl` | Administrador |
| `valentina.rojas@mastermartini.cl` | Chef asesor |
| `camila.soto@mastermartini.cl` | Marketing |

Las credenciales de demostración se administran dentro del entorno de prueba. Utilizar los accesos autorizados por el equipo o registrar una nueva persona o empresa con información ficticia. No utilizar credenciales reales en las demostraciones.

### Consulta de ejemplo

| Dato | Valor |
| :--- | :--- |
| Código | `D3A0B2C4E6F819203A4B5C6D` |
| Solicitante ficticia | Camila Isabel Contreras Mella |
| Asunto | Información de productos |
| Estado inicial | Respondida |
| Tema | Formato de cobertura Caravella Dark Disc 60 % y distribuidores |

Para revisar el ejemplo, ingresar como invitado, abrir Contacto y consultar el código. Se debe visualizar la solicitud precargada y su respuesta administrativa. Para comprobar el flujo completo, crear otra solicitud con datos ficticios, ingresar como administrador desde cualquier dispositivo conectado al mismo backend, responder y volver a consultar el código.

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

Ejecutar `lintDebug` para revisar advertencias y utilizar **Logcat** para diagnosticar errores durante la ejecución. Android Studio incluye Layout Inspector, Database Inspector y Logcat para comprobar el comportamiento de la aplicación.

---

<a id="automatizadas"></a>
## 🧪 Pruebas Automatizadas y Reportes HTML

El proyecto combina pruebas de backend, pruebas locales JVM y pruebas instrumentadas de componentes Compose. Los reportes conservados en `docs/pruebas/` permiten consultar los resultados y los casos individuales sin ejecutar nuevamente el proyecto.

| Suite | Casos aprobados | Fallos | Omitidos | Duración registrada |
| :--- | ---: | ---: | ---: | ---: |
| Backend Java | 66/66 | 0 | 0 | 23,30 s |
| Mobile JVM | 60/60 | 0 | 0 | 5,723 s |
| Compose UI | 60/60 | 0 | 0 | 2 min 16,84 s |
| **Total** | **186/186** | **0** | **0** | — |

El reporte Surefire registra además cero errores. Estas cifras corresponden a los HTML incluidos en el repositorio. No representan un porcentaje de cobertura del código ni sustituyen la comprobación de los servicios y dispositivos reales.

![Estrategia de pruebas automatizadas](docs/diagramas/estrategia-pruebas.png)

### Backend Java

| Herramienta | Aplicación |
| :--- | :--- |
| JUnit Jupiter | Casos unitarios, aserciones y ciclo de ejecución |
| Mockito | Simulación de repositorios, servicios, clientes Feign y dependencias |
| MockMvc | Comprobación de contratos HTTP, validaciones y respuestas sin levantar un servidor real |
| Maven Surefire | Ejecución y registro de resultados por módulo |

Los casos incluyen emisión y validación de JWT, autenticación, registro, permisos, validación de DTO, referencias de otros dominios, operaciones de catálogo y comunicaciones, y tratamiento de archivos. Se utilizan dobles de prueba para controlar resultados y comprobar reglas sin modificar documentos de Atlas. El perfil `test` desactiva el descubrimiento y separa la configuración de desarrollo.

### Mobile JVM

| Herramienta | Versión declarada | Aplicación |
| :--- | :--- | :--- |
| JUnit Jupiter | `5.12.2` | Ejecución de pruebas locales y aserciones |
| Kotest Runner JUnit 5 / Assertions | `6.0.4` | Casos declarativos y comprobación de resultados |
| MockK | `1.14.5` | Simulación de API, repositorios y dependencias Kotlin |
| Kotlin Coroutines Test | `1.10.2` | Control de corrutinas, planificador y tiempo virtual |
| MockWebServer | `4.12.0` | Servidor HTTP simulado para verificar Retrofit |

Las pruebas verifican validaciones de formularios, estados de ViewModels, errores de acceso, códigos de seguimiento, transformaciones de datos y solicitudes REST. `runTest` y los dispatchers de prueba permiten avanzar el trabajo asíncrono de forma controlada. MockWebServer entrega respuestas HTTP predefinidas y permite verificar solicitudes sin depender del backend en ejecución. Gradle utiliza `useJUnitPlatform()` para las pruebas JVM.

### Compose UI instrumentado

| Herramienta | Versión declarada | Aplicación |
| :--- | :--- | :--- |
| Compose UI Test JUnit4 | Compose BOM `2026.02.01` | Interacción y comprobación de nodos semánticos |
| AndroidX Test JUnit | `1.3.0` | Aserciones y ejecución instrumentada |
| AndroidX Test Runner | `1.7.0` | Runner en Android |
| Espresso Core | `3.7.0` | Integración de pruebas instrumentadas |
| UI Test Manifest | Compose BOM | Activity de pruebas en debug |

Los casos verifican botones, campos, mensajes de error, estados de carga y componentes de accesibilidad. Se ejecutan en Android, no en la JVM de escritorio. Durante las pruebas pueden aparecer pantallas con un único componente, porque se comprueba cada pieza de interfaz por separado. No es una navegación completa de la aplicación. Se declara Espresso 3.7.0 para la compatibilidad del entorno instrumentado con API 37.

### 1. Consultar los reportes existentes

| Reporte | Archivo incluido |
| :--- | :--- |
| Índice general | [docs/pruebas/index.html](docs/pruebas/index.html) |
| Backend | [Surefire](docs/pruebas/backend/surefire.html) |
| JVM | [Gradle Unit Test](docs/pruebas/mobile-jvm/index.html) |
| Compose | [Connected Android Test](docs/pruebas/mobile-compose/index.html) |

GitHub muestra los archivos HTML como contenido del repositorio. Para navegar por sus tablas, estilos y resultados, descargar el repositorio y abrir el índice local en un navegador. Desde la raíz en PowerShell:

```powershell
Start-Process .\docs\pruebas\index.html
```

Los reportes contienen los nombres de los métodos y resultados individuales, por lo que no se repite el inventario completo en este README.

### 2. Ejecutar nuevamente las pruebas del backend

En IntelliJ IDEA, abrir la terminal de `backend/`:

```powershell
.\mvnw.cmd test -fae
.\mvnw.cmd org.apache.maven.plugins:maven-surefire-report-plugin:3.5.4:report-only -Daggregate=true
Start-Process .\target\reports\surefire.html
```

No es necesario iniciar Eureka ni utilizar Atlas para los casos aislados. `-fae` permite continuar los módulos que pueden ejecutarse aunque otro falle. Comprobar la tabla Summary y los resultados por clase. Los reportes de cada módulo también quedan en `target/surefire-reports/`.

### 3. Ejecutar las pruebas Mobile JVM

Desde la terminal de `mobile/`, con Gradle sincronizado:

```powershell
.\gradlew.bat :app:testDebugUnitTest
Start-Process .\app\build\reports\tests\testDebugUnitTest\index.html
```

No requiere iniciar el emulador, el backend ni MongoDB Atlas.

### 4. Ejecutar las pruebas Compose UI

Iniciar un emulador API 37 desde Device Manager, esperar su arranque completo y desbloquearlo. Mantener un dispositivo de prueba conectado. Desde `mobile/`:

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest
Start-Process .\app\build\reports\androidTests\connected\debug\index.html
```

No manipular el dispositivo mientras se ejecutan las pruebas. El runner instala el APK debug y el APK de pruebas. Revisar `tests`, `failures`, `skipped` y el resultado de cada método.

### 5. Conservar una ejecución nueva

Los reportes generados se encuentran en `target/` o `build/` y no modifican automáticamente los HTML de `docs/pruebas/`. Para actualizar la evidencia, copiar los directorios de reporte completos (incluidos CSS, JavaScript y páginas de clases) a las rutas documentadas y actualizar el índice general con los resultados reales. No es necesario copiar los directorios de compilación completos al repositorio.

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
| Código de consulta sin resultados | Verificar el código y que ambos dispositivos consulten el mismo backend |
| Atlas devuelve error DNS o TLS | Verificar URI, estado del clúster, IP pública autorizada y conectividad DNS/TLS. Solicitar soporte de red si corresponde |
| Gateway devuelve 503 | Revisar Eureka y el servicio de destino |
| El celular no conecta | Verificar IPv4 del PC, URL compilada, variante debug y acceso al puerto 8080 desde el dispositivo |
| Release firmado no conecta por HTTP | Utilizar debug para el entorno local o configurar HTTPS para Release |
| Imágenes remotas o rutas no cargan | Revisar conexión y disponibilidad de servicios externos |
| Cámara, voz o ubicación sin respuesta | Verificar permisos, disponibilidad de hardware o servicio y configuración del dispositivo |
| El video no reproduce | Comprobar ms-archivos, ruta del video, conectividad y Logcat |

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
| Persistencia | MongoDB Atlas, Spring Data, Room y DataStore | Datos de negocio remotos, sincronización y preferencias |
| API REST | Retrofit, Gson, OkHttp, Spring MVC y Gateway | Consumo HTTP, DTO, autenticación y manejo de respuestas |
| Seguridad | Spring Security, BCrypt, JJWT y Android Keystore | Autenticación, roles y conservación cifrada del token |
| Pruebas | JUnit, Mockito, MockMvc, Kotest, MockK y Compose UI Test | Validación aislada de backend, lógica móvil e interfaz |
| Multimedia y documentos | Media3, Coil y PdfDocument | Videos técnicos, imágenes y documentos de recetas |

---

<a id="alcance"></a>
## 🛡️ Alcance Técnico y Consideraciones

- **MVP:** prototipo funcional de la plataforma móvil de Master Martini Chile.
- **Persistencia:** MongoDB Atlas es la fuente de información de negocio. Room representa datos sincronizados y DataStore mantiene preferencias.
- **Datos de prueba:** utilizar datos ficticios, sintéticos o autorizados. No registrar RUT, teléfonos, fotografías o credenciales personales reales durante las demostraciones.
- **Autenticación y roles:** validación de credenciales con BCrypt, JWT y permisos en los servicios. El entorno de demostración utiliza HTTP local en debug.
- **Conectividad:** requiere el backend y una conexión a Atlas. Los celulares se conectan al Gateway y no directamente a la base de datos. Las integraciones externas requieren su conectividad correspondiente.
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
| `bugfix/*` | Corrección de errores durante el desarrollo |
| `release/*` | Preparación de una versión estable |
| `hotfix/*` | Corrección urgente de una versión estable |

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
| `perf` | Rendimiento | `perf(catalogo): optimizar consulta de productos` |

### Versionado

| Versión | Alcance |
| :--- | :--- |
| `1.0.0` | MVP Android: interfaz nativa, MVVM, persistencia local, gestión de estado, navegación y recursos del dispositivo |
| `2.0.0` | Aplicación integrada con API REST, MongoDB Atlas, microservicios, JWT y pruebas automatizadas |

Los archivos generados (`build/`, `target/`, `.gradle/`, `mobile/app/release/`, `local.properties`, APK y AAB), el `.env` y las claves de firma se excluyen mediante `.gitignore`. Los reportes HTML de `docs/pruebas/` se conservan como documentación. Los archivos privados se respaldan de forma separada. El Gradle Wrapper y el código fuente permiten reconstruir el proyecto sin incorporar los artefactos de construcción al historial.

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
| Spring Boot | [Documentación](https://docs.spring.io/spring-boot/index.html) |
| Spring Cloud | [Documentación](https://spring.io/projects/spring-cloud) |
| Spring Security | [Documentación](https://docs.spring.io/spring-security/reference/) |
| Spring Data MongoDB | [Documentación](https://docs.spring.io/spring-data/mongodb/reference/) |
| MongoDB Atlas | [Documentación](https://www.mongodb.com/docs/atlas/) |
| MongoDB for VS Code | [Playgrounds](https://www.mongodb.com/docs/mongodb-vscode/playgrounds/) |
| Retrofit | [Documentación](https://square.github.io/retrofit/) |
| JJWT | [Repositorio oficial](https://github.com/jwtk/jjwt) |
| JUnit | [Guía](https://junit.org/junit5/docs/current/user-guide/) |
| Mockito | [Documentación](https://site.mockito.org/) |
| Kotest | [Documentación](https://kotest.io/) |
| MockK | [Documentación](https://mockk.io/) |
| Coroutines Test | [API](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-test/) |
| Compose Testing | [Android Developers](https://developer.android.com/develop/ui/compose/testing) |
| Firma de APK | [Android Developers](https://developer.android.com/studio/publish/app-signing) |

---

<p align="center">
  <strong>🍫 Master Martini App · 2.0.0</strong><br>
  Grupo 1 · Benjamín Aliste y Jesús Amaya<br>
  DSY1105 - Desarrollo de Aplicaciones Móviles · Duoc UC
</p>
