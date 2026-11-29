# Ejercicio 06 — Cotizaciones bursátiles y alerta de volatilidad

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio06`
**Clase ejecutable:** `MainEjercicio06`

## 🎯 Objetivo

Actualizar los paneles gráfico y tabular con cada nueva cotización y emitir una alerta cuando la variación porcentual del activo supere el 3%.

## 🧩 Contexto / problema

Los paneles de seguimiento muestran el precio de un activo, mientras que el módulo de riesgo solo debe intervenir ante movimientos bruscos. Todos dependen del mismo precio de mercado, pero con criterios distintos.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `CotizacionObserver` | Interfaz con `actualizarCotizacion(simbolo, precio, variacionPorcentual)`. |
| `MercadoBursatil` | Sujeto observado; calcula la variación al cambiar el precio y notifica a todos. |
| `PanelGrafico` | Muestra el precio y la variación en un gráfico de líneas. |
| `PanelTabla` | Resume la cotización actualizada. |
| `AlertaVolatilidad` | Filtra el evento y avisa solo si la variación absoluta supera 3%. |
| `MainEjercicio06` | Simula una actualización leve y luego una brusca para activar la alerta. |

## 🖨️ Salida esperada

```text
--- Actualización leve ---
[Gráfico de Líneas] Activo: AAPL | Nuevo Precio: $152.0 (Var: 1,33%)
[Tabla Resumen] AAPL -> Cotización actualizada: $152.0

--- Actualización brusca (Volatilidad) ---
[Gráfico de Líneas] Activo: AAPL | Nuevo Precio: $160.5 (Var: 5,59%)
[Tabla Resumen] AAPL -> Cotización actualizada: $160.5
[⚠️ ALERTA VOLATILIDAD] El activo AAPL sufrió una variación fuerte de 5,59%
```

## 📚 Conceptos practicados

- Observer con datos derivados calculados por el sujeto.
- Observadores que aplican filtros propios sobre el evento.
- Actualización simultánea de varias vistas financieras.
- Notificación desacoplada de las reglas de alerta.

## CAPTURA DE PANTALLA DE LA CONSOLA
![img.png](img.png)