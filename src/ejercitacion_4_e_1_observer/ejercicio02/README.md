# Ejercicio 02 — Reproductor de audio con vistas sincronizadas

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio02`
**Clase ejecutable:** `MainEjercicio02`

## 🎯 Objetivo

Mantener sincronizadas la barra inferior, la ventana miniatura y el widget de pantalla principal cuando el reproductor cambia de canción o de estado.

## 🧩 Contexto / problema

Un mismo motor de reproducción alimenta varias vistas de la interfaz. El motor no debería depender de cada componente visual ni actualizarlos manualmente uno por uno.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ReproductorObserver` | Interfaz con `actualizarEstado(estado, cancionActual)`. |
| `MotorReproduccion` | Sujeto observado; expone `reproducir`, `pausar` y `detener`, y notifica a las vistas. |
| `BarraInferior` | Muestra estado y canción en la barra de reproducción. |
| `VentanaMiniatura` | Refleja la reproducción en la ventana compacta. |
| `WidgetPantallaPrincipal` | Muestra la canción actual en el widget del escritorio. |
| `MainEjercicio02` | Registra las tres vistas y recorre los estados reproduciendo, pausando y deteniendo. |

## 🖨️ Salida esperada

```text
--- Iniciando reproducción ---
[Barra Inferior] Estado: REPRODUCIENDO | Canción: Bohemian Rhapsody - Queen
[Ventana Miniatura] 🪟 -> Bohemian Rhapsody - Queen (REPRODUCIENDO)
[Widget Home] 🎵 Reproduciendo actualmente: Bohemian Rhapsody - Queen [REPRODUCIENDO]

--- Pausando audio ---
[Barra Inferior] Estado: PAUSADO | Canción: Bohemian Rhapsody - Queen
[Ventana Miniatura] 🪟 -> Bohemian Rhapsody - Queen (PAUSADO)
[Widget Home] 🎵 Reproduciendo actualmente: Bohemian Rhapsody - Queen [PAUSADO]

--- Deteniendo reproductor ---
[Barra Inferior] Estado: DETENIDO | Canción: Ninguna
[Ventana Miniatura] 🪟 -> Ninguna (DETENIDO)
[Widget Home] 🎵 Reproduciendo actualmente: Ninguna [DETENIDO]
```

## 📚 Conceptos practicados

- Observer con múltiples vistas del mismo modelo.
- Propagación de estado y datos asociados en una sola notificación.
- Desacoplamiento entre lógica de reproducción e interfaz.
- Observadores que reaccionan con formatos distintos al mismo evento.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)