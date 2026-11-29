# Ejercicio 06 — Configuración única de un hospital

**Unidad:** Ejercitación 2.2 — Singleton aplicado a un hospital
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio06`
**Clase ejecutable:** `MainEjercicio06`

## Objetivo

Compartir la configuración operativa del hospital (nombre, horario de atención y duración de turnos) entre recepción y consultorios, demostrando además que el constructor se ejecuta una sola vez.

## 🧩 Contexto / problema

Recepción y consultorios deben manejar el mismo horario y la misma duración de turno. Una configuración duplicada generaría turnos fuera de horario o mensajes contradictorios al paciente.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ConfiguracionHospital` | Singleton con nombre, apertura, cierre y duración de turno. |
| `contadorCreaciones` | Contador estático incrementado en el constructor privado; evidencia cuántas instancias se crearon. |
| `getInstance()` | Inicialización perezosa. |
| `actualizarHorarios(apertura, cierre)` | Valida que el cierre sea posterior a la apertura. |
| `setDuracionTurnoMinutos(...)` | Exige un valor positivo. |
| `getResumen()` | Devuelve el estado completo de la configuración. |
| `MainEjercicio06` | Recepción y consultorios comparten y modifican la configuración. |


## 🖨️ Salida esperada

```text
Instancias creadas antes de solicitar: 0
Instancias creadas tras solicitar en ambos módulos: 1
Vista desde Consultorios: Hospital Central Mendoza | Horario: 07:30 a 21:00 | Turnos: 20 min
```

## 📚 Conceptos practicados

- Singleton y evidencia de instancia única mediante contador.
- Validación de rangos horarios y valores positivos.
- Estado global compartido entre áreas.
- Uso de `LocalTime` para reglas de negocio.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img_1.png](img_1.png)