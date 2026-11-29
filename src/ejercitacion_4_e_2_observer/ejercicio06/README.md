# Ejercicio 06 — Cotización de divisas y alarma de límite

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio06`
**Clase ejecutable:** `MainEjercicio06`

## 🎯 Objetivo

Actualizar el gráfico de tendencia y la tabla de conversión con cada variación del tipo de cambio, y activar una alarma cuando la cotización supera un límite configurado.

## 🧩 Contexto / problema

El mercado de divisas cambia constantemente y cada suscriptor tiene una función distinta: mostrar la tendencia, convertir importes o vigilar un umbral. El mercado no debe conocer ninguna de esas reglas.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `DivisaObserver` | Interfaz con `onCotizacionDivisa(moneda, tasaActual, diferenciaPorcentual)`. |
| `MercadoDivisas` | Sujeto observado; usa `CopyOnWriteArrayList` y calcula la diferencia al actualizar la tasa. |
| `GraficoTendencia` | Muestra la cotización y la variación porcentual. |
| `TablaConversion` | Calcula el valor de 100 unidades de la divisa. |
| `AlarmaLimiteDivisa` | Avisa cuando la tasa alcanza o supera su límite superior. |
| `MainEjercicio06` | Prueba una fluctuación leve y luego un salto que supera el límite de 1100. |

## 🖨️ Salida esperada

```text
--- Fluctuación leve ---
[Gráfico Tendencia] USD/ARS: $1065.0 (1,43%)
[Tabla Conversión] 100 USD/ARS = $106500,00

--- Salto de cotización ---
[Gráfico Tendencia] USD/ARS: $1110.0 (4,23%)
[Tabla Conversión] 100 USD/ARS = $111000,00
[🚨 ALARMA DIVISA] ¡USD/ARS superó el límite de $1100.0! Valor actual: $1110.0
```

## 📚 Conceptos practicados

- Observer con una lista concurrente de suscriptores.
- Observadores con umbrales y cálculos propios.
- Variación porcentual calculada por el sujeto.
- Actualización de varias vistas financieras en tiempo real.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)