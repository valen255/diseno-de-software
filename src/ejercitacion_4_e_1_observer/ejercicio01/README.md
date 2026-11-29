# Ejercicio 01 — Estación meteorológica con múltiples pantallas

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio01`
**Clase ejecutable:** `MainEjercicio01`

## 🎯 Objetivo

Notificar automáticamente cada cambio de temperatura a una pantalla LED y a una app móvil, permitiendo registrar y eliminar observadores en tiempo de ejecución.

## 🧩 Contexto / problema

La estación meteorológica centraliza las mediciones, pero no debe conocer las clases concretas de los dispositivos que muestran la información. Cada pantalla reacciona al mismo dato con un formato propio.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Observador` | Interfaz con `actualizar(double temperatura)`. |
| `EstacionMeteorologica` | Sujeto observado; mantiene la lista de observadores y notifica en `setTemperatura`. |
| `PantallaLED` | Muestra la temperatura para el edificio. |
| `PantallaMovil` | Envía una alerta de clima a la app. |
| `MainEjercicio01` | Suscribe ambas pantallas, cambia la temperatura y luego elimina la pantalla LED. |

## 🖨️ Salida esperada

```text
--- Cambio de temperatura a 24.5 °C ---
[Pantalla LED] Nueva temperatura en edificio: 24.5 °C
[App Móvil] Alerta de clima: La temperatura cambió a 24.5 °C

--- Eliminando pantalla LED y cambiando temperatura a 26.0 °C ---
[App Móvil] Alerta de clima: La temperatura cambió a 26.0 °C
```

## 📚 Conceptos practicados

- Patrón Observer con sujeto y observadores desacoplados.
- Notificación tipo *push* de un dato simple.
- Suscripción y baja dinámica de observadores.
- Polimorfismo sobre la interfaz `Observador`.

## CAPTURA DE PANTALLA DE LA CONSOLA
 ![img.png](img.png)