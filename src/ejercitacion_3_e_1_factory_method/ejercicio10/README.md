# Ejercicio 10 — Comprobantes fiscales de Argentina y México

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio10`
**Clase ejecutable:** `MainEjercicio10`

##  Objetivo

Emitir comprobantes fiscales electrónicos según la jurisdicción del emisor, con validación de CUIT/RFC, cálculo de IVA local y generación de un XML firmado con código de autorización.

## 🧩 Contexto / problema

La facturación electrónica cambia por país: Argentina usa CUIT, CAE e IVA del 21 %; México usa RFC, folio fiscal CFDI e IVA del 16 %. Un flujo único con condicionales sería difícil de mantener y propenso a errores legales.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ContextoFiscal` | Datos de entrada: país, identificación tributaria e importe neto; valida campos obligatorios. |
| `ComprobanteFiscal` | Interfaz con `generarXMLFirmado()` y `obtenerCodigoAutorizacion()`. |
| `FacturaArgentinaAFIP` | Valida CUIT de 11 dígitos, aplica 21 % de IVA y genera CAE. |
| `FacturaMexicoSAT` | Valida RFC de al menos 12 caracteres, aplica 16 % de IVA y genera folio CFDI. |
| `EmisorFiscalFactory` | Creador abstracto con `construirComprobante(...)`, `getJurisdiccionSoportada()` y `emitirDocumentoLegal(...)` final. |
| `EmisorArgentinaFactory` / `EmisorMexicoFactory` | Fábricas por jurisdicción. |
| `MainEjercicio10` | Emite una factura argentina y una mexicana. |




## 🖨️ Salida esperada

```text
Autorización AR: CAE-XXXXXXXXXXXX
<FacturaAR><CUIT>20304050607</CUIT><Total>121000,00</Total><CAE>CAE-XXXXXXXXXXXX</CAE></FacturaAR>
---
Autorización MX: CFDI-XXXXXXXXXXXX
<CFDI_MX><RFC>ABC010203XYZ</RFC><Total>58000,00</Total><Folio>CFDI-XXXXXXXXXXXX</Folio></CFDI_MX>
```

Los códigos son aleatorios y el separador decimal depende de la configuración regional.

## 📚 Conceptos practicados

- Factory Method con validación de contexto en el creador.
- Método `final` para fijar el algoritmo de emisión.
- Productos con reglas fiscales específicas.
- Validación de identificaciones tributarias.
- Generación de XML y códigos de autorización.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)