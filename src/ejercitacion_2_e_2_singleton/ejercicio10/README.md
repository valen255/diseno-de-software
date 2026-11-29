# Ejercicio 10 — Agenda única de turnos médicos

**Unidad:** Ejercitación 2.2 — Singleton aplicado a un hospital
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio10`
**Clase ejecutable:** `MainEjercicio10`

##  Objetivo

Administrar una agenda única de turnos médicos, permitiendo cargar horarios disponibles, reservarlos sin sobreasignación y cancelarlos, incluso cuando muchos pacientes intentan reservar el mismo turno a la vez.

## 🧩 Contexto / problema

Recepción y autoservicio pueden recibir solicitudes simultáneas para el mismo profesional, fecha y hora. Sin un estado compartido y sincronizado, dos pacientes podrían quedarse con el mismo turno.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Turno` | Profesional, fecha, hora y paciente asignado; indica disponibilidad. |
| `AdministradorTurnos` | Singleton thread-safe con una agenda `LinkedHashMap`. |
| `generarClave(...)` | Combina profesional, fecha y hora para identificar un turno. |
| `cargarHorarioDisponible(...)` | Agrega un turno libre si la clave no existe. |
| `reservarTurno(...)` | Método `synchronized`; reserva solo si el turno existe y está libre. |
| `cancelarTurno(...)` | Libera un turno ocupado; falla si no existe o ya está libre. |
| `consultarAgenda()` | Devuelve una lista no modificable con el estado de todos los turnos. |
| `MainEjercicio10` | 20 pacientes intentan reservar el mismo horario simultáneamente. |


## 🖨️ Salida esperada

```text
Solicitudes exitosas para las 10:00 (debe ser 1): 1

=== AGENDA VISTA DESDE AUTOSERVICIO ===
Dra. Gómez | 2026-11-20 10:00 -> OCUPADO (Paciente_7)
Dra. Gómez | 2026-11-20 10:30 -> DISPONIBLE

Cancelar horario inexistente (12:00): false
Cancelar turno ocupado (10:00): true
Agenda tras liberación: [Dra. Gómez | 2026-11-20 10:00 -> DISPONIBLE, Dra. Gómez | 2026-11-20 10:30 -> DISPONIBLE]
```

El paciente ganador es no determinista.

## 📚 Conceptos practicados

- Singleton thread-safe para un recurso crítico.
- Concurrencia con `ExecutorService`, `CountDownLatch` y `Future`.
- Operaciones atómicas de reserva y cancelación.
- Claves compuestas y estado disponible/ocupado.
- Validación de resultados concurrentes.

## CAPTURA DE PANTALLA DE LA CONSOLA 

![img.png](img.png)