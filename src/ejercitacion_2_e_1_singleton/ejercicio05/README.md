# Ejercicio 05 — Controlador único de puerto serial

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio05`
**Clase ejecutable:** `MainEjercicio05`

## 🎯 Objetivo

Modelar el acceso exclusivo a un recurso de hardware (puerto serial COM1) mediante una única instancia, de modo que distintos módulos no puedan abrir ni usar el puerto de forma simultánea.

## 🧩 Contexto / problema

Un puerto físico solo admite un controlador a la vez. Si dos componentes intentan enviar comandos concurrentemente, se producen conflictos, comandos perdidos o estados inconsistentes. Se necesita un acceso centralizado y sincronizado.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ControladorPuertoSerial` | Singleton que representa el controlador físico del puerto COM1. |
| `volatile` + doble verificación | Garantiza una única instancia en entornos concurrentes. |
| `estaDisponible()` | Método `synchronized` que informa si el puerto está libre. |
| `enviarComando(comando)` | Marca el puerto como ocupado, simula la ejecución y lo libera; rechaza comandos si está ocupado. |
| `leerEstado()` | Devuelve el último estado registrado de forma sincronizada. |
| `MainEjercicio05` | Simula un brazo robótico y un sensor óptico compartiendo el controlador. |


## 🖨️ Salida esperada

```text
Mismo controlador físico: true
[HARDWARE COM1] EJECUTANDO: MOVER_EJE_X_45
Estado leído desde módulo sensor: COMPLETADO: MOVER_EJE_X_45
```

## 📚 Conceptos practicados

- Singleton para exclusión de recursos físicos.
- Sincronización de métodos y estado compartido.
- Manejo de estado ocupado/libre.
- Separación entre el recurso y sus consumidores.

- ## CAPTURA DE PANTALLA EN CONSOLA

![img.png](img.png)