# Ejercicio 07 — Renderizado de componentes UI por plataforma

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio07`
**Clase ejecutable:** `MainEjercicio07`

## Objetivo

Renderizar un componente visual adaptado a la plataforma (escritorio oscuro o móvil minimalista) usando fábricas concretas, sin que la pantalla conozca la clase exacta del botón.

## 🧩 Contexto / problema

Una misma aplicación debe verse y comportarse distinto según el dispositivo. Si el renderizador instanciara botones concretos, el código de UI se llenaría de condicionales y sería difícil agregar una nueva plataforma.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ComponenteUI` | Interfaz con `renderizar()` e `interactuar()`. |
| `BotonOscuroEscritorio` | Producto con estilo oscuro, hover y evento de mouse. |
| `BotonMinimalistaMovil` | Producto plano, táctil y con vibración háptica. |
| `RenderizadorUI` | Creador abstracto con `crearComponentePrincipal()` y `dibujarPantalla()`. |
| `RenderizadorEscritorioOscuro` / `RenderizadorMovilMinimalista` | Fábricas concretas. |
| `MainEjercicio07` | Dibuja la pantalla en ambas plataformas. |

## 🖨️ Salida esperada

```text
[Desktop Dark UI] Renderizando Botón #1E1E1E con borde metálico y hover.
[Desktop Dark UI] Evento onClick ejecutado con puntero de mouse.
---
[Mobile Minimal UI] Renderizando Botón plano redondeado full-width.
[Mobile Minimal UI] Evento onTap táctil con vibración háptica.
```

## 📚 Conceptos practicados

- Factory Method aplicado a interfaces de usuario.
- Productos con comportamiento dependiente de la plataforma.
- Método plantilla de renderizado.
- Extensibilidad a nuevas plataformas.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)