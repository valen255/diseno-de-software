# Diseño de Software — Ejercicios de Patrones

Repositorio de ejercicios prácticos de **Diseño de Software** en Java, organizados por unidad y por patrón de diseño. Cada ejercicio es un proyecto de consola autocontenido, con su propio `README.md` que resume objetivo, contexto, diseño, salida esperada y conceptos practicados.

## 📚 Contenido

| Unidad | Patrón | Ejercicios |
|---|---|---|
| Ejercitación 2.1 | Singleton | 10 |
| Ejercitación 2.2 | Singleton aplicado (biblioteca / hospital) | 10 |
| Ejercitación 3.1 | Factory Method | 10 |
| Ejercitación 3.2 | Factory Method aplicado | 10 |
| Ejercitación 4.1 | Observer | 10 |
| Ejercitación 4.2 | Observer aplicado | 10 |
| **Total** | | **60** |

## 🗂️ Índice de ejercicios

### Ejercitación 2.1 — Singleton

| # | Ejercicio | Tema | README |
|---|---|---|---|
| 01 | Configuración global | Instancia única y carga inicial | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio01/README.md) |
| 02 | Conexión a base de datos | Recurso costoso compartido | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio02/README.md) |
| 03 | Logger | Singleton thread-safe | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio03/README.md) |
| 04 | Caché en memoria | Estado compartido y CRUD | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio04/README.md) |
| 05 | Puerto serial | Exclusión de hardware | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio05/README.md) |
| 06 | Temas visuales | Estado global de UI | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio06/README.md) |
| 07 | Cola de impresión | Productor-consumidor | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio07/README.md) |
| 08 | Pasarela de pago | Singleton + inyección de dependencias | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio08/README.md) |
| 09 | Colector de métricas | Concurrencia y ventana deslizante | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio09/README.md) |
| 10 | Auditoría de seguridad | Singleton `enum` e inmutabilidad | [Leer](src/ejercitacion_2_e_1_singleton/ejercicio10/README.md) |

### Ejercitación 2.2 — Singleton aplicado

| # | Ejercicio | Tema | README |
|---|---|---|---|
| 01 | Configuración de biblioteca | Parámetros globales validados | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio01/README.md) |
| 02 | Registro de actividades | Bitácora central y filtros | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio02/README.md) |
| 03 | Catálogo de libros | Repositorio único | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio03/README.md) |
| 04 | Préstamos | Exclusividad de ejemplares | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio04/README.md) |
| 05 | Sala de lectura | Capacidad y concurrencia | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio05/README.md) |
| 06 | Configuración de hospital | Instancia única comprobada | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio06/README.md) |
| 07 | Turnos de recepción | Secuencia global de tickets | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio07/README.md) |
| 08 | Insumos hospitalarios | Inventario y saldos | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio08/README.md) |
| 09 | Cola de impresión | Procesamiento exactamente una vez | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio09/README.md) |
| 10 | Agenda de turnos | Reservas concurrentes | [Leer](src/ejercitacion_2_e_2_singleton/ejercicio10/README.md) |

### Ejercitación 3.1 — Factory Method

| # | Ejercicio | Tema | README |
|---|---|---|---|
| 01 | Documentos | Texto plano vs. enriquecido | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio01/README.md) |
| 02 | Conexiones BD | PostgreSQL vs. SQLite | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio02/README.md) |
| 03 | Notificaciones | Email vs. SMS | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio03/README.md) |
| 04 | Reportes financieros | PDF vs. CSV | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio04/README.md) |
| 05 | Personajes de rol | Guerrero, mago y arquero | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio05/README.md) |
| 06 | Medios de pago | Mínimos, recargos y descuentos | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio06/README.md) |
| 07 | Componentes UI | Escritorio vs. móvil | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio07/README.md) |
| 08 | Respaldos | ZIP, GZ y TAR | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio08/README.md) |
| 09 | Conectores IoT | Registro de protocolos y métricas | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio09/README.md) |
| 10 | Comprobantes fiscales | Argentina (AFIP) y México (SAT) | [Leer](src/ejercitacion_3_e_1_factory_method/ejercicio10/README.md) |

### Ejercitación 3.2 — Factory Method aplicado

| # | Ejercicio | Tema | README |
|---|---|---|---|
| 01 | Perfiles de usuario | Roles y permisos | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio01/README.md) |
| 02 | Almacenamiento | Local vs. nube | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio02/README.md) |
| 03 | Alertas de servidor | Consola vs. archivo | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio03/README.md) |
| 04 | Facturación | Factura PDF vs. ticket | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio04/README.md) |
| 05 | Enemigos de juego | Soldados vs. drones | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio05/README.md) |
| 06 | Logística | Postal, expreso y retiro | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio06/README.md) |
| 07 | Framework UI | Escritorio vs. móvil | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio07/README.md) |
| 08 | Ingesta de datos | CSV, XML y JSON | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio08/README.md) |
| 09 | Sensores | ModBus, I2C y SPI | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio09/README.md) |
| 10 | Títulos notariales | Argentina y España | [Leer](src/ejercitacion_3_e_2_factory_method/ejercicio10/README.md) |

### Ejercitación 4.1 — Observer

| # | Ejercicio | Tema | README |
|---|---|---|---|
| 01 | Estación meteorológica | Notificación de temperatura a pantallas | [Leer](src/ejercitacion_4_e_1_observer/ejercicio01/README.md) |
| 02 | Reproductor de audio | Vistas sincronizadas | [Leer](src/ejercitacion_4_e_1_observer/ejercicio02/README.md) |
| 03 | Auditoría de empleados | Altas, bajas y modificaciones | [Leer](src/ejercitacion_4_e_1_observer/ejercicio03/README.md) |
| 04 | Stock bajo | Umbral mínimo y alertas | [Leer](src/ejercitacion_4_e_1_observer/ejercicio04/README.md) |
| 05 | Sensor de humo | Respuesta coordinada de emergencia | [Leer](src/ejercitacion_4_e_1_observer/ejercicio05/README.md) |
| 06 | Mercado bursátil | Cotizaciones y volatilidad | [Leer](src/ejercitacion_4_e_1_observer/ejercicio06/README.md) |
| 07 | Portal de noticias | Suscripción por categorías | [Leer](src/ejercitacion_4_e_1_observer/ejercicio07/README.md) |
| 08 | Estado de tareas | Cambios de estado y métricas | [Leer](src/ejercitacion_4_e_1_observer/ejercicio08/README.md) |
| 09 | EventBus | Eventos de dominio | [Leer](src/ejercitacion_4_e_1_observer/ejercicio09/README.md) |
| 10 | Riesgo bancario | Compliance y aislamiento de fallos | [Leer](src/ejercitacion_4_e_1_observer/ejercicio10/README.md) |

### Ejercitación 4.2 — Observer aplicado

| # | Ejercicio | Tema | README |
|---|---|---|---|
| 01 | Clic de botón | Eventos de interfaz | [Leer](src/ejercitacion_4_e_2_observer/ejercicio01/README.md) |
| 02 | Estado de red | Ícono y barra de estado | [Leer](src/ejercitacion_4_e_2_observer/ejercicio02/README.md) |
| 03 | Puntuación de juego | HUD y récords | [Leer](src/ejercitacion_4_e_2_observer/ejercicio03/README.md) |
| 04 | Bajada de precio | Alertas de descuento | [Leer](src/ejercitacion_4_e_2_observer/ejercicio04/README.md) |
| 05 | Sensor fotoeléctrico | Domótica y umbrales de luz | [Leer](src/ejercitacion_4_e_2_observer/ejercicio05/README.md) |
| 06 | Mercado de divisas | Cotización y alarma de límite | [Leer](src/ejercitacion_4_e_2_observer/ejercicio06/README.md) |
| 07 | Streaming por canales | Suscripción a canales | [Leer](src/ejercitacion_4_e_2_observer/ejercicio07/README.md) |
| 08 | Inventario | Facturación y estadísticas | [Leer](src/ejercitacion_4_e_2_observer/ejercicio08/README.md) |
| 09 | Alertas de servidor | EventBus y autoescalado | [Leer](src/ejercitacion_4_e_2_observer/ejercicio09/README.md) |
| 10 | Riesgo corporativo | Auditoría regulatoria inmutable | [Leer](src/ejercitacion_4_e_2_observer/ejercicio10/README.md) |

## 🧠 Patrones trabajados

### Singleton

Garantiza que una clase tenga una sola instancia y proporciona un punto de acceso global. En la ejercitación se evoluciona desde una versión básica hasta variantes con:

- Inicialización perezosa (*lazy*).
- `volatile` y *double-checked locking*.
- Métodos `synchronized`.
- Estructuras concurrentes (`ConcurrentHashMap`, `LongAdder`, `ConcurrentLinkedQueue`).
- Implementación con `enum` y copias defensivas.
- Combinación con inyección de dependencias para facilitar pruebas.

### Factory Method

Define una interfaz para crear un objeto, pero deja que las subclases decidan qué clase concreta instanciar. En la ejercitación se aplica con:

- Creadores abstractos y productos con interfaz común.
- Métodos plantilla que usan el producto sin conocer su clase.
- Validaciones y políticas de negocio en cada fábrica concreta.
- Registros dinámicos de fábricas (`Map<String, Supplier<...>>`).
- Inyección de fábricas en servicios consumidores.
- Extensibilidad sin modificar el código existente.

### Observer

Define una relación uno-a-muchos entre un sujeto y sus observadores: cuando el sujeto cambia, todos los suscriptores son notificados. En la ejercitación se aplica con:

- Sujetos que mantienen listas de observadores y notifican cambios de estado.
- Interfaces y clases abstractas para el contrato de observación.
- Notificación selectiva por categoría, tipo de evento o regla de negocio.
- Suscripción y baja dinámica de observadores.
- Cálculo de datos derivados (variaciones, descuentos) en el sujeto.
- Aislamiento de fallos y estructuras concurrentes en EventBus.
- Registros de auditoría y resultados inmutables.

## 🛠️ Requisitos

- **Java JDK 21** o superior.
- No se utilizan dependencias externas ni herramientas de build.
- IDE recomendado: IntelliJ IDEA (el proyecto ya incluye `diseno-de-software.iml`).

## ▶️ Cómo compilar y ejecutar

El patrón general, desde la raíz del repositorio en PowerShell, es:

```powershell
javac -d out (Get-ChildItem "src\<unidad>\<ejercicio>" -Filter *.java).FullName
java -cp out <paquete>.<ClaseMain>
```

Ejemplo:

```powershell
javac -d out (Get-ChildItem "src\ejercitacion_2_e_1_singleton\ejercicio01" -Filter *.java).FullName
java -cp out ejercitacion_2_e_1_singleton.ejercicio01.MainEjercicio01
```

También se puede abrir el proyecto en IntelliJ IDEA y ejecutar la clase `MainEjercicioNN` de cada paquete.

## 📁 Estructura del repositorio

```text
diseno-de-software/
├── src/
│   ├── ejercitacion_2_e_1_singleton/    # Singleton: 10 ejercicios
│   ├── ejercitacion_2_e_2_singleton/    # Singleton aplicado: 10 ejercicios
│   ├── ejercitacion_3_e_1_factory_method/ # Factory Method: 10 ejercicios
│   ├── ejercitacion_3_e_2_factory_method/ # Factory Method aplicado: 10 ejercicios
│   ├── ejercitacion_4_e_1_observer/      # Observer: 10 ejercicios
│   └── ejercitacion_4_e_2_observer/      # Observer aplicado: 10 ejercicios
├── out/                                  # Clases compiladas (generado)
└── diseno-de-software.iml                # Configuración de IntelliJ IDEA
```

Cada carpeta `ejercicioNN` contiene las clases Java del ejercicio y su `README.md`.

## 📝 Notas

- Los ejercicios son **didácticos**: la infraestructura (bases de datos, pagos, hardware, archivos, servicios externos) está simulada con salida por consola.
- Algunos ejercicios incluyen deliberadamente versiones no thread-safe para contrastarlas con variantes sincronizadas posteriores.
- Las fechas, horas, códigos de autorización y nombres de pacientes pueden variar entre ejecuciones.
- El separador decimal de los montos depende de la configuración regional de la JVM.
- Algunos textos de los fuentes originales presentan vocales acentuadas con codificación inconsistente. Por eso, al ejecutar puede verse `Versi¾n` en lugar de `Versión`. Los READMEs usan la escritura correcta; el fenómeno es de codificación de archivos, no de la lógica de los ejercicios.
- Cada README resume el objetivo, el contexto, el diseño y la salida esperada del ejercicio.
