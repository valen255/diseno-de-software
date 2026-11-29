# Ejercicio 04 — Exportación de reportes financieros (PDF y CSV)

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio04`
**Clase ejecutable:** `MainEjercicio04`

## Objetivo

Generar y exportar reportes financieros en PDF o CSV reutilizando un mismo flujo de validación y delegando en fábricas concretas la creación del exportador adecuado.

## 🧩 Contexto / problema

El área financiera necesita el mismo conjunto de datos en distintos formatos. Si la lógica de exportación estuviera llena de condicionales por formato, cada nuevo tipo de archivo aumentaría la complejidad y el riesgo de errores.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ExportadorReporte` | Interfaz con `exportar(encabezado, filas)`. |
| `ExportadorPDF` | Producto que imprime el reporte con formato de PDF simulado. |
| `ExportadorCSV` | Producto que transforma los datos a filas separadas por punto y coma. |
| `GeneradorReporteFinanciero` | Creador abstracto con `crearExportador()` y el método plantilla `generarYExportar(...)`. |
| `GeneradorReportePDF` / `GeneradorReporteCSV` | Fábricas concretas. |
| `MainEjercicio04` | Exporta el mismo balance en ambos formatos. |


## 🖨️ Salida esperada

```text
=== GENERANDO ARCHIVO PDF ===
TÍTULO: Balance Mensual Noviembre
  | Ingresos Operativos - $450000 |
  | Gastos Administrativos - $120000 |
  | Resultado Neto - $330000 |
=== FIN PDF ===

=== GENERANDO ARCHIVO CSV ===
Concepto;Monto
Ingresos Operativos;$450000
Gastos Administrativos;$120000
Resultado Neto;$330000
=== FIN CSV ===
```

## 📚 Conceptos practicados

- Factory Method combinado con método plantilla.
- Validaciones previas centralizadas en el creador.
- Separación entre lógica de negocio y formato de salida.
- Transformación de datos según el producto.

## CAPTURA DE PANTALLA DE LA CONSOLA 

![img.png](img.png)