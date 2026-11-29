# Ejercicio 04 — Administrador único de préstamos

**Unidad:** Ejercitación 2.2 — Singleton aplicado a una biblioteca
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio04`
**Clase ejecutable:** `MainEjercicio04`

## Objetivo

Controlar en un único registro los préstamos activos de la biblioteca, impidiendo que un mismo ejemplar sea prestado dos veces y permitiendo registrar devoluciones y consultas por socio.

## 🧩 Contexto / problema

Dos mostradores pueden atender al mismo tiempo. Si cada uno tuviera su propio registro, el mismo ejemplar podría entregarse a dos socios. Se necesita un estado compartido que aplique la regla de exclusividad.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Prestamo` | Representa un préstamo con ejemplar, socio y fecha. |
| `AdministradorPrestamos` | Singleton con un `Map<String, Prestamo>` indexado por identificador de ejemplar. |
| `registrarPrestamo(...)` | Rechaza el préstamo si el ejemplar ya está activo. |
| `registrarDevolucion(...)` | Solo elimina préstamos existentes. |
| `consultarPrestamosPorSocio(socio)` | Filtra los préstamos activos de un socio. |
| `MainEjercicio04` | Simula dos mostradores compitiendo por el mismo ejemplar. |

## 🖨️ Salida esperada

```text
ÉXITO: Ejemplar EJ-101 prestado a Sofía Sosa
RECHAZADO: El ejemplar EJ-101 ya se encuentra prestado.
RECHAZADO: El ejemplar EJ-999 no tiene préstamo activo.
DEVOLUCIÓN OK: Ejemplar EJ-101 disponible nuevamente.
ÉXITO: Ejemplar EJ-101 prestado a Franco Minelli
Préstamos activos de Franco: [Ejemplar: EJ-101 | Socio: Franco Minelli | Fecha: 2026-11-16]
```

La fecha varía según el día de ejecución.

## 📚 Conceptos practicados

- Singleton como registro de estado transaccional.
- Clave única para evitar duplicados.
- Reglas de negocio de préstamo y devolución.
- Filtrado de colecciones y valores no modificables.

## CAPTURA DE PANTALLA DE LA CONSOLA 

![img.png](img.png)