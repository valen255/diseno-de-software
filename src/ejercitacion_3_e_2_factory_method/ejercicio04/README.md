# Ejercicio 04 — Factura estándar PDF o ticket simplificado

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio04`
**Clase ejecutable:** `MainEjercicio04`

## Objetivo

Emitir comprobantes de venta en dos formatos (factura estándar PDF o ticket simplificado de caja) mediante fábricas concretas, validando los datos comunes antes de generar el documento.

## 🧩 Contexto / problema

Una empresa necesita facturas formales para clientes corporativos y tickets rápidos para ventas de mostrador. Si el sistema de facturación tuviera un condicional por formato, cada cambio de presentación afectaría el flujo de venta.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `GeneradorComprobante` | Interfaz con `emitir(cliente, subtotal)`. |
| `FacturaEstandarPDF` | Discrimina subtotal, IVA 21 % y total. |
| `TicketSimplificadoCaja` | Emite un ticket compacto con total final IVA incluido. |
| `SistemaFacturacion` | Creador abstracto con `crearGenerador()` y `procesarComprobante(cliente, importe)`. |
| `FacturacionPDFFactory` / `FacturacionTicketFactory` | Fábricas concretas. |
| `MainEjercicio04` | Emite una factura corporativa y un ticket de consumidor final. |



## 🖨️ Salida esperada

```text
=== FACTURA ESTÁNDAR PDF ===
Cliente: TechSolutions S.A.
Subtotal: $50000,00 | IVA (21%): $10500,00 | TOTAL: $60500,00
============================

--- TICKET CAJA ---
Consumidor: Consumidor Final | Total Final (IVA inc.): $3500,00
-------------------
```

## 📚 Conceptos practicados

- Factory Method para documentos comerciales.
- Validación centralizada en el creador.
- Distintas políticas de presentación e impuestos.
- Extensión a nuevos formatos sin modificar el flujo de venta.


## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)