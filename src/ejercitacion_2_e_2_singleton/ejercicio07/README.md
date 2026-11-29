# Ejercicio 07 — Generador global de turnos de recepción

**Unidad:** Ejercitación 2.2 — Singleton aplicado a un hospital
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio07`
**Clase ejecutable:** `MainEjercicio07`

## Objetivo

Emitir números de turno correlativos y únicos desde cualquier terminal de recepción, manteniendo un historial común de tickets para la atención del hospital.

## 🧩 Contexto / problema

Si cada terminal llevara su propio contador, dos pacientes podrían recibir el mismo número. La numeración debe ser global, creciente y consultable desde cualquier puesto.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `TicketAtencion` | Representa un ticket con número y terminal emisora. |
| `GeneradorTurnosRecepcion` | Singleton con contador actual e historial de tickets. |
| `generarSiguienteNumero(nombreTerminal)` | Incrementa el contador, crea el ticket y lo agrega al historial. |
| `consultarUltimoNumero()` | Devuelve el último número sin generar uno nuevo. |
| `obtenerHistorial()` | Devuelve una vista no modificable del historial. |
| `MainEjercicio07` | Tres referencias simulan tres terminales que emiten 21 turnos. |


## 🖨️ Salida esperada

```text
Último número emitido (sin incrementar): 21
=== HISTORIAL DE TICKETS ===
Ticket #1 (Emitido en Terminal A)
Ticket #2 (Emitido en Terminal B)
Ticket #3 (Emitido en Terminal C)
...
Ticket #21 (Emitido en Terminal C)
```

## 📚 Conceptos practicados

- Singleton como generador de secuencias globales.
- Contador compartido e historial.
- Diferencia entre consultar y generar.
- Vistas no modificables de colecciones.

## CAPTURA DE PANTALLA EN CONSOLA

![img.png](img.png)