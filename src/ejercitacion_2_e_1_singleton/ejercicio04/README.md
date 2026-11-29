# Ejercicio 04 — Caché en memoria compartida

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio04`
**Clase ejecutable:** `MainEjercicio04`

##  Objetivo

Proveer una caché única en memoria para toda la aplicación, con operaciones de alta, lectura, actualización y borrado, de forma que los datos guardados por un módulo sean visibles para los demás.

## 🧩 Contexto / problema

Consultar repetidamente una fuente lenta (base de datos, API) degrada el rendimiento. Una caché compartida evita duplicar consultas, pero debe ser única para que todos los módulos vean el mismo estado.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `CacheMemoria` | Singleton thread-safe con instancia `volatile` y doble verificación. |
| `ConcurrentHashMap<String, Object>` | Almacenamiento interno seguro para accesos concurrentes. |
| `guardar(clave, valor)` | Inserta o reemplaza un valor. |
| `obtener(clave)` / `existe(clave)` | Consulta de datos y de presencia de clave. |
| `actualizar(clave, valor)` | Solo actualiza claves existentes; lanza `IllegalArgumentException` si no existe. |
| `eliminar(clave)` | Quita una entrada de la caché. |
| `MainEjercicio04` | Demuestra que dos referencias ven los mismos datos. |


## 🖨️ Salida esperada

```text
[CACHE] Inicializando repositorio en memoria por primera vez...
¿Existe user_10?: true
Dato recuperado: Valentina Quiroga - Admin
Dato actualizado desde cache1: Valentina Quiroga - SuperAdmin
¿Sigue existiendo?: false
```

## 📚 Conceptos practicados

- Singleton con estado mutable compartido.
- Uso de `ConcurrentHashMap`.
- Operaciones CRUD sobre una caché.
- Validación de precondiciones al actualizar.


## CAPTURA DE PANTALLA DE LA CONSOLA 
