# Ejercicio 08 — Ingesta de datos CSV, XML y JSON

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio08`
**Clase ejecutable:** `MainEjercicio08`

##  Objetivo

Importar datos desde archivos CSV, XML o JSON mediante fábricas concretas, manteniendo un procesador de ingesta común que no depende del formato de origen.

## 🧩 Contexto / problema

Una plataforma recibe datos de múltiples fuentes y formatos. Si el procesador conociera cada parser, agregar un formato nuevo implicaría modificarlo y duplicar la lógica de carga.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ImportadorDatos` | Interfaz con `importar(fuente)` que devuelve una lista de registros. |
| `ImportadorCSV`, `ImportadorXML`, `ImportadorJSON` | Productos que simulan el parseo de cada formato. |
| `FactoriaImportador` | Creador abstracto con `crearImportador()`. |
| `FactoriaCSV`, `FactoriaXML`, `FactoriaJSON` | Fábricas concretas. |
| `ProcesadorIngestaDatos` | Recibe la fábrica por constructor y ejecuta la carga. |
| `MainEjercicio08` | Procesa un archivo de cada formato. |

## 🖨️ Salida esperada

```text
[CSV Parser] Leyendo filas delimitadas por punto y coma desde: clientes.csv
Registros procesados: 2 -> [RegistroCSV_1, RegistroCSV_2]

[XML DOM Parser] Analizando nodos etiquetados desde: catalogo.xml
Registros procesados: 2 -> [<item>1</item>, <item>2</item>]

[JSON Mapper] Deserializando objetos desde: eventos.json
Registros procesados: 2 -> [{"id":1}, {"id":2}]
```

## 📚 Conceptos practicados

- Factory Method para parsers de datos.
- Inyección de fábrica por constructor.
- Interfaz común con distintos formatos de entrada.
- Extensión a nuevos formatos sin modificar el procesador.

 ## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)