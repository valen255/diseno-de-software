# Ejercicio 09 — Alertas de infraestructura con EventBus

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio09`
**Clase ejecutable:** `MainEjercicio09`

## 🎯 Objetivo

Enrutar alertas de servidor según su tipo hacia los servicios de autoescalado y limpieza de caché, aislando los fallos de cada suscriptor.

## 🧩 Contexto / problema

El monitoreo genera alertas de CPU y memoria con distinta severidad. Cada tipo de alerta requiere una respuesta automática diferente y un microservicio que falla no debe impedir que los demás procesen el evento.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `AlertaServidorListener` | Interfaz con `onAlerta(severidad, detalle)`. |
| `ServerEventBus` | Sujeto observado; usa `ConcurrentHashMap` y `CopyOnWriteArrayList` para enrutar alertas por tipo. |
| `ServicioAutoEscalado` | Levanta una nueva instancia ante alertas de CPU. |
| `ServicioLimpiezaCache` | Libera memoria ante alertas de memoria insuficiente. |
| `MainEjercicio09` | Publica una alerta crítica de CPU y una alerta alta de memoria. |

## 🖨️ Salida esperada

```text
[ServerEventBus] Despachando alerta [CPU al 90%] (Severidad: CRÍTICA)
  -> [AutoScaling] Levantando nueva instancia de contenedor por: Nodo-Prod-01 alcanzó 94% de carga

[ServerEventBus] Despachando alerta [Memoria Insuficiente] (Severidad: ALTA)
  -> [CacheCleaner] Liberando bloques de memoria RAM por: Heap JVM al 98% en Nodo-Prod-02
```

## 📚 Conceptos practicados

- EventBus con enrutamiento por tipo de alerta.
- Estructuras concurrentes para suscriptores.
- Aislamiento de fallos por listener.
- Respuesta automática ante eventos de infraestructura.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)