# Ejercicio 09 — Colector de métricas concurrente

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio09`
**Clase ejecutable:** `MainEjercicio09`

##  Objetivo

Implementar un colector de métricas global que soporte un alto volumen de operaciones concurrentes, con contadores por operación y una ventana acotada de latencias para no crecer indefinidamente en memoria.

## 🧩 Contexto / problema

Varios componentes necesitan reportar métricas al mismo tiempo. Un contador simple con `++` no es seguro entre hilos y una lista ilimitada de latencias consumiría memoria sin control. Se requiere una estructura concurrente y una política de retención.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ColectorMetricas` | Singleton con instancia `volatile` y doble verificación. |
| `ConcurrentHashMap<String, LongAdder>` | Contadores por nombre de operación, de alta concurrencia y sin bloqueo global. |
| `ConcurrentLinkedQueue<Long>` | Historial de latencias en milisegundos. |
| `MAX_REGISTROS_LATENCIA = 1000` | Ventana deslizante: al superar el límite se descarta la muestra más antigua. |
| `exportarResumen()` | Calcula el promedio de latencias y arma un texto con los contadores. |
| `MainEjercicio09` | Lanza 1200 tareas en un pool de 10 hilos. |


## 🖨️ Salida esperada

```text
=== RESUMEN DE MÉTRICAS ===
Operación 'API_LOGIN': 1200 ejecuciones
Latencia promedio (últimas 1000 muestras): 34,50 ms
```

El promedio puede variar ligeramente porque las tareas terminan en orden no determinista. La cantidad de ejecuciones siempre es 1200 y la ventana conserva como máximo 1000 muestras.

## 📚 Conceptos practicados

- Singleton para infraestructura transversal.
- Estructuras concurrentes: `ConcurrentHashMap`, `LongAdder`, `ConcurrentLinkedQueue`.
- Ventana deslizante y control de memoria.
- Métricas de operaciones y latencias.

 
    
- ## CAPTURA DE PANTALLA EN CONSOLA


![img.png](img.png)