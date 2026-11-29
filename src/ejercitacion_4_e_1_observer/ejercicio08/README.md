# Ejercicio 08 — Seguimiento del estado de tareas

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio08`
**Clase ejecutable:** `MainEjercicio08`

## 🎯 Objetivo

Notificar por correo y registrar métricas cada vez que una tarea de proyecto cambia de estado.

## 🧩 Contexto / problema

El estado de una tarea evoluciona durante el proyecto y distintos módulos necesitan enterarse: el servicio de correo avisa a los involucrados y el módulo de estadísticas actualiza sus métricas. La tarea no debe conocer a ninguno de los dos.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `TareaObserver` | Interfaz con `onTareaActualizada(nombreTarea, estado)`. |
| `Tarea` | Sujeto observado; nace en estado `PENDIENTE` y notifica en `cambiarEstado`. |
| `NotificadorCorreo` | Envía un correo con el nuevo estado. |
| `ModuloEstadisticas` | Registra la métrica de la tarea en el tablero. |
| `MainEjercicio08` | Cambia la tarea a `EN PROGRESO` y luego a `COMPLETADA`. |

## 🖨️ Salida esperada

```text
--- Cambiando estado de tarea ---
[Email Service] Enviando correo: La tarea 'Diseñar Base de Datos' cambió a estado: EN PROGRESO
[Métrica de Proyecto] Registrando en estadísticas métrica de tarea: Diseñar Base de Datos [EN PROGRESO]

--- Finalizando tarea ---
[Email Service] Enviando correo: La tarea 'Diseñar Base de Datos' cambió a estado: COMPLETADA
[Métrica de Proyecto] Registrando en estadísticas métrica de tarea: Diseñar Base de Datos [COMPLETADA]
```

## 📚 Conceptos practicados

- Observer sobre eventos de ciclo de vida.
- Notificación de cambios de estado con datos de contexto.
- Reacciones independientes de comunicación y analítica.
- Bajo acoplamiento entre la tarea y sus consumidores.

## CAPTURA DE PANTALLA DE LA CONSOLA
  ![img.png](img.png)