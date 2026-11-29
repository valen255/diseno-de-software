# Ejercicio 03 — Notificaciones por email y SMS

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio03`
**Clase ejecutable:** `MainEjercicio03`

## Objetivo

Crear notificadores de distintos canales (email o SMS) mediante fábricas concretas, manteniendo un flujo común de envío de alertas y desacoplando al cliente de los detalles de cada canal.

## 🧩 Contexto / problema

El servicio de alertas debe enviar el mismo mensaje por canales diferentes. Si el código de negocio conociera las clases de email y SMS, agregar un canal nuevo implicaría modificarlo y duplicar la lógica de envío.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Notificador` | Interfaz con `enviar(mensaje)`. |
| `NotificadorEmail` | Producto concreto que conoce el destinatario. |
| `NotificadorSMS` | Producto concreto que conoce el teléfono. |
| `ServicioNotificacion` | Creador abstracto con `crearNotificador()` y `notificarAlerta(mensaje)`. |
| `ServicioEmail` / `ServicioSMS` | Fábricas concretas que guardan el destino y crean el notificador. |
| `MainEjercicio03` | Envía una alerta por cada canal. |

## 🖨️ Salida esperada

```text
[EMAIL -> valentina@sistema.edu.ar] Su entrega fue registrada con éxito.
[SMS -> +5492615551234] Código de verificación: 849201
```

## 📚 Conceptos practicados

- Factory Method con parámetros de configuración en las fábricas concretas.
- Productos con estado propio (destinatario o teléfono).
- Reutilización de un flujo común de envío.
- Extensión a nuevos canales sin modificar el cliente.

## CAPTURA DE PÁNTALLA EN LA CONSOLA 
![img.png](img.png)