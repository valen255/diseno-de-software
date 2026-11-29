# Ejercicio 07 — Framework de UI para escritorio y móvil

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio07`
**Clase ejecutable:** `MainEjercicio07`

##  Objetivo

Construir un framework de interfaz que cree widgets adaptados a escritorio o móvil mediante fábricas concretas, manteniendo un flujo común de renderizado y manejo de eventos.

## 🧩 Contexto / problema

Una aplicación multiplataforma necesita botones con tamaños, estilos y eventos distintos. Si la vista conociera las clases concretas, el código estaría lleno de condicionales y sería difícil incorporar una nueva plataforma.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `WidgetVisual` | Interfaz con `dibujar()` y `manejarEvento()`. |
| `BotonEscritorio` | Widget compacto 120×36 px con clic de mouse. |
| `BotonMovil` | Widget táctil 340×52 px con toque capacitivo. |
| `FrameworkUI` | Creador abstracto con `crearWidget()` y `renderizarVista()`. |
| `FrameworkEscritorio` / `FrameworkMovil` | Fábricas concretas. |
| `MainEjercicio07` | Renderiza la vista en ambas plataformas. |

## 🖨️ Salida esperada

```text
[Desktop 1920x1080] Dibujando Botón compacto (120x36px) con atajo de teclado.
[Desktop] Clic izquierdo detectado.
---
[Mobile 390x844] Dibujando Botón táctil amplio (340x52px) de alto contraste.
[Mobile] Toque capacitivo detectado.
```

## 📚 Conceptos practicados

- Factory Method aplicado a frameworks de UI.
- Productos con comportamiento específico de plataforma.
- Método plantilla de renderizado y eventos.
- Extensibilidad a nuevas plataformas.
 
## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)