# Ejercicio 10 — Títulos de propiedad notariales por jurisdicción

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio10`
**Clase ejecutable:** `MainEjercicio10`

##  Objetivo

Emitir títulos de propiedad con formato legal argentino o español mediante fábricas concretas, validando la jurisdicción y el identificador catastral antes de generar el documento oficial.

## 🧩 Contexto / problema

Cada registro notarial tiene requisitos propios: Argentina usa matrículas que comienzan con `MAT-`; España usa referencias catastrales de al menos 10 caracteres. Un flujo único con condicionales sería difícil de auditar y propenso a errores legales.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `SolicitudNotarial` | Jurisdicción, titular e identificador catastral; valida campos obligatorios. |
| `TituloPropiedad` | Interfaz con `obtenerCodigoValidacionNotarial()` y `generarDocumentoOficial()`. |
| `TituloPropiedadArgentina` | Exige matrícula con prefijo `MAT-`; genera sello `RPI-AR-...`. |
| `TituloPropiedadEspana` | Exige referencia de al menos 10 caracteres; genera CSV `CSV-ES-...`. |
| `RegistroNotarialFactory` | Creador abstracto con `construirTitulo(...)`, `getJurisdiccionAutorizada()` y `emitirTituloLegal(...)` final. |
| `RegistroArgentinaFactory` / `RegistroEspanaFactory` | Fábricas por jurisdicción. |
| `MainEjercicio10` | Emite un título argentino y uno español. |


## 🖨️ Salida esperada

```text
[ESCRITURA PÚBLICA AR] Titular: Valentina Quiroga | Matrícula: MAT-04-19842 | Sello Digital: RPI-AR-XXXXXXXXXX
[NOTA SIMPLE REGISTRAL ES] Titular: Yamila Quiroga | Ref. Catastral: 9872023VH5797S | CSV: CSV-ES-XXXXXXXXXX
```

Los códigos son aleatorios en cada ejecución.

## 📚 Conceptos practicados

- Factory Method con validación de contexto en el creador.
- Método `final` para fijar el algoritmo de emisión legal.
- Productos con reglas registrales específicas.
- Validación de formatos catastrales.
- Generación de documentos y códigos de verificación.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)