# Ejercicio 09 — Cola de impresión con procesamiento exactamente una vez

**Unidad:** Ejercitación 2.2 — Singleton aplicado a un hospital
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio09`
**Clase ejecutable:** `MainEjercicio09`

##  Objetivo

Compartir una única cola de impresión entre los sectores de recepción, facturación y archivo, garantizando que cada documento se procese exactamente una vez y permitiendo generar un informe de los trabajos completados.

## 🧩 Contexto / problema

Varios sectores envían documentos a la misma impresora. Sin una cola central, dos sectores podrían imprimir a la vez, duplicar trabajos o perderlos. Se necesita una estructura concurrente con un único punto de procesamiento.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `DocumentoImpresion` | Documento con id, nombre, sector y cantidad de páginas. |
| `ColaImpresion` | Singleton thread-safe con cola de pendientes y lista de procesados. |
| `encolarDocumento(doc)` | Método `synchronized` que agrega al final. |
| `procesarSiguiente()` | Extrae el primero; si existe, lo imprime y lo registra como procesado. |
| `generarInformeProcesados()` | Devuelve una copia no modificable de los procesados. |
| `MainEjercicio09` | 30 documentos encolados por 10 hilos y procesados secuencialmente. |

## 🖨️ Salida esperada

```text
Imprimiendo -> [DOC-1] 'Informe_1.pdf' (Facturación - 2 págs)
Imprimiendo -> [DOC-2] 'Informe_2.pdf' (Archivo - 3 págs)
...
Imprimiendo -> [DOC-30] 'Informe_30.pdf' (Recepción - 1 págs)

Total trabajos procesados exactamente una vez: 30
```

El orden depende del orden en que los hilos encolaron los documentos.

## 📚 Conceptos practicados

- Singleton thread-safe con `volatile` y doble verificación.
- Productor-consumidor y procesamiento FIFO.
- Garantía de procesamiento único mediante `poll()`.
- Separación entre pendientes y procesados.
- Informes y copias defensivas.

## CAPTURA DE PANTALLA DE LA CONSOLA 

![img.png](img.png)
