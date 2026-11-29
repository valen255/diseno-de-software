# Ejercicio 03 — Logger global thread-safe

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio03`
**Clase ejecutable:** `MainEjercicio03`

## Objetivo

Implementar un registro de logs único y seguro para aplicaciones concurrentes, con niveles de severidad y marcas de tiempo, evitando la creación de múltiples logger y la mezcla de mensajes entre hilos.

## 🧩 Contexto / problema

Si cada clase creara su propio logger, los mensajes quedarían dispersos y podrían escribirse simultáneamente sobre la consola, produciendo líneas corruptas o intercaladas. Se necesita una instancia compartida y serializada.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Logger` | Singleton con instancia `volatile` y constructor privado. |
| `getInstance()` | Aplica *double-checked locking*: primer `if` sin bloqueo y segundo `if` dentro de `synchronized`. |
| `escribir(nivel, mensaje)` | Método `synchronized` que formatea la fecha y escribe en consola de forma atómica. |
| `info`, `warning`, `error` | API pública para emitir mensajes con distinto nivel. |
| `DateTimeFormatter` | Formato común `yyyy-MM-dd HH:mm:ss`. |

## 🖨️ Salida esperada

```text
[2026-11-16 10:15:02] [INFO] Aplicación iniciada correctamente.
[2026-11-16 10:15:02] [WARNING] Memoria caché al 80% de su capacidad.
[2026-11-16 10:15:02] [ERROR] Fallo al conectar con el servicio externo.
```

La fecha y la hora varían en cada ejecución.

## 📚 Conceptos practicados

- Singleton con concurrencia.
- `volatile` y *double-checked locking*.
- Métodos `synchronized` para escritura atómica.
- Formateo de marcas de tiempo y niveles de log.

## CAPTURA DE PANTALLA DE LA CONSOLA 


![img.png](img.png)