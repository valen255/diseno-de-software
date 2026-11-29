# Ejercicio 09 — EventBus de dominio

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio09`
**Clase ejecutable:** `MainEjercicio09`

## 🎯 Objetivo

Desacoplar los productores de eventos de sus consumidores mediante un bus que enruta cada tipo de evento a los oyentes suscriptos.

## 🧩 Contexto / problema

El registro de un usuario debe enviar un correo de bienvenida, mientras que la aprobación de un pago debe generar una factura. Si cada servicio conociera a los demás, el flujo se volvería rígido y difícil de extender.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `EventListener` | Interfaz con `onEvent(String payload)`. |
| `EventBus` | Sujeto observado; mantiene un `Map` de tipo de evento a lista de oyentes y publica los eventos. |
| `ServicioEmail` | Reacciona a `UsuarioRegistrado` enviando el correo de bienvenida. |
| `ServicioFacturacion` | Reacciona a `PagoAprobado` generando la factura fiscal. |
| `MainEjercicio09` | Suscribe cada servicio a su evento y publica un registro de usuario y un pago aprobado. |

## 🖨️ Salida esperada

```text
[EventBus] Publicando evento: UsuarioRegistrado
[Servicio Email] Enviando correo de bienvenida a: juan.perez@email.com

[EventBus] Publicando evento: PagoAprobado
[Servicio Facturación] Generando factura fiscal para transacción: TXN-998823
```

## 📚 Conceptos practicados

- Patrón publish/subscribe sobre un EventBus.
- Enrutamiento de eventos por tipo.
- Desacoplamiento entre productores y consumidores.
- Aislamiento de errores por oyente dentro del bus.

## CAPTURA DE PANTALLA DE LA CONSOLA


![img.png](img.png)