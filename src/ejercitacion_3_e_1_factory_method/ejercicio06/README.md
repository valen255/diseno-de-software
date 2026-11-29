# Ejercicio 06 — Procesamiento de pagos con mínimos por medio

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio06`
**Clase ejecutable:** `MainEjercicio06`

##  Objetivo

Procesar cobros con tarjeta de crédito, transferencia o monedero digital mediante fábricas concretas, aplicando el monto mínimo y las reglas de recargo o descuento propias de cada medio de pago.

## 🧩 Contexto / problema

Cada medio de pago tiene un mínimo y un cálculo diferente. Si el procesador usara condicionales por tipo, agregar una billetera nueva o cambiar una comisión obligaría a modificar el flujo central y aumentaría el riesgo de errores.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `PasarelaPago` | Interfaz con `procesarTransaccion(montoBase)`. |
| `PagoTarjetaCredito` | Aplica 10 % de recargo. |
| `PagoTransferencia` | Aplica 5 % de bonificación. |
| `PagoMonederoDigital` | No aplica comisiones. |
| `ProcesadorPagoFactory` | Creador abstracto con `crearPasarela()`, `getMontoMinimo()` y `ejecutarCobro(monto)`. |
| `FactoryTarjetaCredito`, `FactoryTransferencia`, `FactoryMonederoDigital` | Fábricas con mínimos de 1000, 5000 y 100 respectivamente. |
| `MainEjercicio06` | Procesa un cobro por cada medio. |


## 🖨️ Salida esperada

```text
COMPROBANTE-TC | Base: $12000,00 | Recargo 10% | Total cobrado: $13200,00
COMPROBANTE-TRF | Base: $25000,00 | Desc. 5% | Total cobrado: $23750,00
COMPROBANTE-WALLET | Sin comisiones | Total cobrado: $850,00
```

El separador decimal depende de la configuración regional de la JVM.

## 📚 Conceptos practicados

- Factory Method con lógica de validación en el creador.
- Métodos abstractos auxiliares (`getMontoMinimo`) usados por el método plantilla.
- Políticas de negocio encapsuladas en cada producto.
- Desacoplamiento cliente–medio de pago.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)