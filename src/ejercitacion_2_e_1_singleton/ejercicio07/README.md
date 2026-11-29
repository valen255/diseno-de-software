# Ejercicio 07 — Cola de impresión de red compartida

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio07`
**Clase ejecutable:** `MainEjercicio07`

## Objetivo

Implementar una cola de impresión única para toda la red, donde varias terminales encolan documentos concurrentemente y un único consumidor los procesa en orden FIFO.

## 🧩 Contexto / problema

Varias terminales compiten por la misma impresora. Si cada una tuviera su propia cola, los trabajos se imprimirían en paralelo o se perderían. Se necesita una cola central, compartida y segura ante accesos concurrentes.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `TrabajoImpresion` | Representa un documento con nombre de archivo y autor. |
| `ColaImpresionRed` | Singleton con una `Queue<TrabajoImpresion>` (`LinkedList`). |
| `encolar(archivo, autor)` | Método `synchronized`; crea el trabajo y lo agrega al final. |
| `procesarSiguiente()` | Extrae el primer trabajo con `poll()` y simula su impresión. |
| `pendientes()` | Informa cuántos trabajos quedan. |
| `MainEjercicio07` | Usa un pool de 4 hilos para encolar 8 documentos y luego procesa la cola. |


## 🖨️ Salida esperada

```text
[ENCOLADO] 'Contrato_1.pdf' (Autor: Usuario_1)
[ENCOLADO] 'Contrato_2.pdf' (Autor: Usuario_2)
...
[ENCOLADO] 'Contrato_8.pdf' (Autor: Usuario_8)
[IMPRIMIENDO Y COMPLETADO] 'Contrato_1.pdf' (Autor: Usuario_1)
...
[IMPRIMIENDO Y COMPLETADO] 'Contrato_8.pdf' (Autor: Usuario_8)
```

El orden exacto de encolado puede variar por la concurrencia, pero se procesa en FIFO.

## 📚 Conceptos practicados

- Singleton thread-safe con `volatile` y doble verificación.
- Cola FIFO y operaciones `offer`/`poll`.
- Productor-consumidor simple.
- Sincronización de estructuras no concurrentes.


## CAPTURA DE PANTALLA EN CONSOLA 

![img.png](img.png)