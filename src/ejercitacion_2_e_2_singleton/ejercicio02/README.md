# Ejercicio 02 — Registro global de actividades

**Unidad:** Ejercitación 2.2 — Singleton aplicado a una biblioteca
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio02`
**Clase ejecutable:** `MainEjercicio02`

##  Objetivo

Concentrar en un único historial las actividades de todos los sectores de la biblioteca (atención a socios, préstamos y devoluciones), permitiendo consultar el total y filtrar por sector.

## 🧩 Contexto / problema

Cada sector genera eventos que deben quedar registrados en una bitácora común. Si se usaran listas separadas, se perdería la visión cronológica global y sería difícil auditar la operación diaria.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Actividad` | Representa un evento con fecha, hora, sector y descripción. |
| `RegistroActividades` | Singleton que mantiene una `List<Actividad>` compartida. |
| `registrar(sector, descripcion)` | Agrega un evento con la fecha y hora actuales. |
| `obtenerHistorialCompleto()` | Devuelve una vista no modificable del historial. |
| `filtrarPorSector(sector)` | Filtra sin distinguir mayúsculas mediante streams. |
| `MainEjercicio02` | Tres referencias al registro generan eventos y consultan el historial. |


## 🖨️ Salida esperada

```text
=== HISTORIAL COMPLETO (4 eventos) ===
[2026-11-16 10:20:31] (Atención a Socios) - Alta de socio #104 - Valentina
[2026-11-16 10:20:31] (Préstamos) - Préstamo de 'Clean Code' al socio #104
[2026-11-16 10:20:31] (Devoluciones) - Devolución de 'Patrones de Diseño' por socio #88
[2026-11-16 10:20:31] (Préstamos) - Préstamo de 'Java Efectivo' al socio #92

=== FILTRADO POR PRÉSTAMOS ===
[2026-11-16 10:20:31] (Préstamos) - Préstamo de 'Clean Code' al socio #104
[2026-11-16 10:20:31] (Préstamos) - Préstamo de 'Java Efectivo' al socio #92
```

Las fechas y horas varían en cada ejecución.

## 📚 Conceptos practicados

- Singleton como bitácora central.
- Listas compartidas y vistas no modificables.
- Streams y filtrado por atributo.
- Captura de marcas temporales.


## CAPTURA DE PANTALLA EN CONSOLA 

![img.png](img.png)