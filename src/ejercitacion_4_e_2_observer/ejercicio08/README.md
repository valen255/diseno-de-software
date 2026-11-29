# Ejercicio 08 — Sincronización de inventario

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio08`
**Clase ejecutable:** `MainEjercicio08`

## 🎯 Objetivo

Notificar al módulo de facturación y al de estadísticas de ventas cada vez que cambia el stock de un producto.

## 🧩 Contexto / problema

Un movimiento de inventario impacta en áreas distintas: facturación necesita la disponibilidad fiscal y el tablero BI registra el movimiento. El producto no debería invocar directamente a cada módulo.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `InventarioObserver` | Interfaz con `onStockActualizado(sku, stockActual)`. |
| `InventarioProducto` | Sujeto observado; aplica un delta al stock y notifica el valor resultante. |
| `ModuloFacturacion` | Sincroniza la disponibilidad fiscal del SKU. |
| `ModuloEstadisticasVentas` | Registra el movimiento en el tablero de BI. |
| `MainEjercicio08` | Descuenta 5 unidades de un producto con stock inicial 50. |

## 🖨️ Salida esperada

```text
--- Descontando 5 unidades por venta ---
[Facturación] Sincronizando disponibilidad fiscal para SKU SKU-8890 (Stock: 45)
[Estadísticas] Registrando movimiento de inventario en tablero BI para SKU SKU-8890
```

## 📚 Conceptos practicados

- Observer sobre cambios incrementales de inventario.
- Notificación con el stock resultante como dato de contexto.
- Consumidores independientes de un mismo movimiento.
- Desacoplamiento entre inventario, facturación y analítica.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)