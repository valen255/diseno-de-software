# Ejercicio 01 — Creador de documentos (texto plano y enriquecido)

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio01`
**Clase ejecutable:** `MainEjercicio01`

##  Objetivo

Delegar en subclases la creación del tipo concreto de documento, manteniendo un algoritmo común que lo abre y lo renderiza sin conocer su implementación.

## 🧩 Contexto / problema

El procesamiento de un documento (abrir y renderizar) es similar para texto plano y enriquecido, pero cada formato tiene su propia lógica. Si el cliente usara `new` directamente, el código quedaría lleno de condicionales y acoplado a las clases concretas.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Documento` | Interfaz *product* con `abrir()` y `renderizar(contenido)`. |
| `DocumentoTextoPlano` | Producto concreto para archivos `.txt`. |
| `DocumentoEnriquecido` | Producto concreto para formato RTF/DOCX. |
| `CreadorDocumento` | *Creator* abstracto; declara `crearDocumento()` y define el método plantilla `procesarNuevoDocumento(...)`. |
| `CreadorTextoPlano` / `CreadorEnriquecido` | Fábricas concretas que devuelven el producto correspondiente. |
| `MainEjercicio01` | Usa ambos creadores a través de la abstracción. |

## 🖨️ Salida esperada

```text
[TXT] Abriendo archivo de texto plano sin formato...
Contenido TXT: Apuntes de Diseño de Software
---
[RTF/DOCX] Abriendo documento enriquecido con estilos y fuentes...
Contenido Enriquecido: ***INFORME EJECUTIVO ANUAL***
```

## 📚 Conceptos practicados

- Factory Method con *creator* abstracto y *product* interface.
- Principio abierto/cerrado: agregar un formato no modifica el creador.
- Método plantilla que usa el producto sin conocer su clase.
- Polimorfismo y bajo acoplamiento.

## CAPTURA DE PANTALLA DE LA CONSOLA 

![img.png](img.png)