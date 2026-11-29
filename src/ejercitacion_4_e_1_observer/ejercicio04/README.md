# Ejercicio 04 — Alerta de stock bajo en un comercio

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio04`
**Clase ejecutable:** `MainEjercicio04`

## 🎯 Objetivo

Avisar a los departamentos de compras y marketing cuando las ventas de un producto hacen que su stock llegue al umbral mínimo.

## 🧩 Contexto / problema

El producto descuenta unidades con cada venta, pero no todos los departamentos deben reaccionar a cualquier movimiento. La alerta solo tiene sentido cuando el stock cruza el mínimo configurado.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `StockObserver` | Interfaz con `alertaStockBajo(nombreProducto, stockActual, umbral)`. |
| `Producto` | Sujeto observado; controla stock, umbral y valida la venta antes de descontar. |
| `DepartamentoCompras` | Genera la orden de reabastecimiento. |
| `SistemaMarketing` | Prepara una campaña por baja disponibilidad. |
| `MainEjercicio04` | Vende 4 unidades dos veces; la segunda venta cruza el umbral y dispara las alertas. |

## 🖨️ Salida esperada

```text
--- Venta de 4 unidades ---
[Venta] Se vendieron 4 unidades de Laptop Gamer. Stock restante: 6

--- Venta de 4 unidades más (Cruza umbral) ---
[Venta] Se vendieron 4 unidades de Laptop Gamer. Stock restante: 2
[DEPTO. COMPRAS] 🛒 Alerta: 'Laptop Gamer' bajó a 2 unidades. Generando orden de reabastecimiento...
[MARKETING] 📢 Atención: Quedan pocas unidades de 'Laptop Gamer'. Preparando campaña...
```

## 📚 Conceptos practicados

- Observer con notificación condicionada por una regla de negocio.
- Evento de dominio con datos del producto y su umbral.
- Validación de stock antes de modificar el estado.
- Reacciones independientes de dos áreas sobre el mismo evento.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)