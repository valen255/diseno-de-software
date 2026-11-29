_# Ejercicio 08 — Pasarela de pago única con inyección de dependencias

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio08`
**Clase ejecutable:** `MainEjercicio08`

## Objetivo

Usar una pasarela de pago única en producción sin acoplar el procesador de pedidos al Singleton, permitiendo inyectar una implementación de prueba en los tests.

## 🧩 Contexto / problema

Un Singleton rígido dificulta las pruebas unitarias: el procesador de pedidos quedaría atado a la pasarela real. La solución combina el Singleton para el recurso compartido con una interfaz e inyección por constructor para desacoplar al consumidor.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ServicioPago` | Interfaz con `procesarPago(cuenta, monto)`. |
| `PasarelaPagoUnica` | Implementación Singleton de `ServicioPago`; simula el cobro real. |
| `ProcesadorPedidos` | Recibe un `ServicioPago` por constructor y confirma la compra según el resultado. |
| `MainEjercicio08` | Inyecta la pasarela real y luego un doble de prueba con expresión lambda. |

## 🖨️ Salida esperada

```text
[PASARELA ÚNICA] Procesando $15400,50 para la cuenta CTA-9981
Pedido confirmado exitosamente.
Pedido confirmado exitosamente.
```

El doble de prueba implementado con lambda no imprime el detalle de la pasarela, solo confirma el pedido. El separador decimal puede variar según la configuración regional de la JVM.

## 📚 Conceptos practicados

- Combinación de Singleton con programación orientada a interfaces.
- Inyección de dependencias por constructor.
- Uso de lambdas como implementación de una interfaz funcional.
- Testabilidad y bajo acoplamiento.

- ##   CAPTURA DE PANTALLA EN CONSOLA

![img.png](img.png)