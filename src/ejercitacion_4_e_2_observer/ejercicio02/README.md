# Ejercicio 02 — Estado de red en la interfaz

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio02`
**Clase ejecutable:** `MainEjercicio02`

## 🎯 Objetivo

Actualizar el ícono de la barra de herramientas y el texto de la barra de estado cada vez que cambia la conectividad de red.

## 🧩 Contexto / problema

El monitor de red detecta transiciones entre conectado, intermitente y desconectado. Varios elementos de la interfaz deben reflejar el mismo estado con representaciones distintas.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `RedObserver` | Interfaz con `actualizarEstadoRed(String nuevoEstado)`. |
| `MonitorRed` | Sujeto observado; mantiene el estado actual y notifica en `cambiarEstado`. |
| `IconoBarraHerramientas` | Traduce el estado a un ícono de Wi-Fi. |
| `TextoBarraEstado` | Muestra el estado como texto en la barra inferior. |
| `MainEjercicio02` | Recorre los estados `Conectado`, `Intermitente` y `Desconectado`. |

## 🖨️ Salida esperada

```text
--- Cambiando a Conectado ---
[Barra Herramientas] Icono actualizado -> 🟢 [Wi-Fi Full]
[Barra de Estado] Mensaje inferior: Estado de red actual -> Conectado

--- Cambiando a Intermitente ---
[Barra Herramientas] Icono actualizado -> 🟡 [Wi-Fi Débil]
[Barra de Estado] Mensaje inferior: Estado de red actual -> Intermitente

--- Cambiando a Desconectado ---
[Barra Herramientas] Icono actualizado -> 🔴 [Sin Red]
[Barra de Estado] Mensaje inferior: Estado de red actual -> Desconectado
```

## 📚 Conceptos practicados

- Observer para estados de infraestructura.
- Traducción de un mismo dato a distintas representaciones visuales.
- Notificación de transiciones de estado.
- Desacoplamiento entre monitoreo y presentación.

## CAPTURA DE PANTALLA DE LA CONSOLA
  
![img.png](img.png)