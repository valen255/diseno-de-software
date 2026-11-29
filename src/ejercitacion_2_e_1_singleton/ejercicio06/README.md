# Ejercicio 06 — Gestor global de temas visuales

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio06`
**Clase ejecutable:** `MainEjercicio06`

## Objetivo

Mantener un único estado de tema visual (claro/oscuro) para toda la interfaz, de modo que cualquier cambio se refleje de inmediato en todas las vistas y componentes.

## 🧩 Contexto / problema

Si cada pantalla administrara su propio tema, el usuario vería combinaciones inconsistentes (por ejemplo, una barra lateral oscura y una vista principal clara). El tema es una preferencia global y debe tener una sola fuente de verdad.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `TemaVisual` | Enumeración con los valores `CLARO` y `OSCURO`. |
| `GestorTemas` | Singleton que almacena el tema activo y los colores de fondo y texto. |
| Constructor privado | Aplica el tema claro como configuración inicial. |
| `cambiarTema(nuevoTema)` | Actualiza el tema y los colores asociados. |
| `obtenerEstilosActuales()` | Devuelve un resumen legible del tema vigente. |
| `MainEjercicio06` | Simula una vista principal y una barra lateral. 

## 🖨️ Salida esperada

```text
Inicio -> Tema: CLARO | Fondo: #FFFFFF | Texto: #1E1E1E
Tras cambio en Vista Principal, Barra Lateral lee -> Tema: OSCURO | Fondo: #121212 | Texto: #F5F5F5
```

## 📚 Conceptos practicados

- Singleton como contenedor de estado global.
- Uso de `enum` para representar estados finitos.
- Centralización de estilos y coherencia visual.
- Acceso compartido sin duplicar datos.

## CAPTURA DE PANTALLA EN CONSOLA 

![img.png](img.png)