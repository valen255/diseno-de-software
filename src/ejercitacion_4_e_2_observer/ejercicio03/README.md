# Ejercicio 03 — Puntuación de juego y récords

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio03`
**Clase ejecutable:** `MainEjercicio03`

## 🎯 Objetivo

Actualizar el HUD del jugador y el registro histórico de récords a medida que se suman puntos durante la partida.

## 🧩 Contexto / problema

Cada acción del juego incrementa el puntaje. La pantalla debe reflejarlo siempre, mientras que el módulo de récords solo debe reaccionar cuando se supera la marca anterior.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `PuntuacionObserver` | Interfaz con `onPuntuacionCambiada(int puntajeTotal)`. |
| `GestorPuntuacion` | Sujeto observado; acumula puntos y notifica el total actualizado. |
| `PantallaPrincipalJuego` | Muestra el puntaje en el HUD. |
| `RegistroHistoricoRecords` | Conserva el récord máximo y avisa cuando se supera. |
| `MainEjercicio03` | Suma 100 puntos por un obstáculo y 250 por una moneda. |

## 🖨️ Salida esperada

```text
--- Obstáculo destruido (+100) ---
[HUD Pantalla] 🎮 SCORE: 100 pts
[Sistema Récords] 🏆 ¡Nuevo récord histórico registrado!: 100 pts

--- Moneda recolectada (+250) ---
[HUD Pantalla] 🎮 SCORE: 350 pts
[Sistema Récords] 🏆 ¡Nuevo récord histórico registrado!: 350 pts
```

## 📚 Conceptos practicados

- Observer con observadores que mantienen estado propio.
- Actualización del HUD en cada evento de puntaje.
- Notificación condicionada al superar un récord.
- Desacoplamiento entre la lógica del juego y la interfaz.

## CAPTURA DE PANTALLA DE LA CONSOLA


![img.png](img.png)