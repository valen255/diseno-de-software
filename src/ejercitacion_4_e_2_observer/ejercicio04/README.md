# Ejercicio 04 — Notificación de bajada de precio

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio04`
**Clase ejecutable:** `MainEjercicio04`

## 🎯 Objetivo

Avisar por correo y en el panel web cuando el precio de un producto del catálogo baja, informando el precio anterior, el nuevo y el porcentaje de descuento.

## 🧩 Contexto / problema

Un catálogo cambia precios con frecuencia, pero los interesados solo quieren recibir alertas cuando el precio disminuye. Las subidas o los precios mantenidos no deben generar notificaciones de descuento.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `PrecioObserver` | Interfaz con `onBajadaPrecio(producto, anterior, nuevo, porcentajeRebaja)`. |
| `ProductoCatalogo` | Sujeto observado; compara el precio nuevo con el actual y notifica solo si baja. |
| `NotificadorEmail` | Envía la alerta de descuento al interesado. |
| `PanelNotificacionesWeb` | Muestra el descuento detectado en la web. |
| `MainEjercicio04` | Sube el precio a 210 (sin alerta) y luego lo baja a 150 (alerta del 28,6%). |

## 🖨️ Salida esperada

```text
[Catálogo] Actualizando precio de 'Auriculares Noise Cancelling' a $210.0
[Catálogo] El precio subió o se mantuvo; no se envían alertas de descuento.

[Catálogo] Actualizando precio de 'Auriculares Noise Cancelling' a $150.0
[Email] 📧 ¡Tu favorito 'Auriculares Noise Cancelling' bajó un 28,6%! Antes: $210.0 -> Ahora: $150.0
[Panel Web] 🔔 Descuento detectado en 'Auriculares Noise Cancelling': -$60,00
```

## 📚 Conceptos practicados

- Observer con notificación selectiva según una regla de negocio.
- Cálculo del porcentaje y del monto de descuento.
- Evento con precio anterior y nuevo.
- Canales de notificación independientes.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)