# Ejercicio 07 — Portal de noticias por categorías

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio07`
**Clase ejecutable:** `MainEjercicio07`

## 🎯 Objetivo

Notificar cada artículo publicado únicamente a los lectores suscriptos a su categoría, permitiendo que un mismo lector siga varios temas.

## 🧩 Contexto / problema

Un portal publica noticias de distintas categorías y cada lector elige qué temas seguir. Enviar todas las noticias a todos los lectores generaría avisos irrelevantes y un acoplamiento innecesario.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `LectorObserver` | Interfaz con `recibirNoticia(categoria, tituloNoticia)`. |
| `PortalNoticias` | Sujeto observado; agrupa suscriptores por categoría en un `Map<String, List<LectorObserver>>`. |
| `Lector` | Observador con nombre que recibe las noticias de sus temas. |
| `MainEjercicio07` | Carlos sigue Tecnología; Sofía sigue Deportes y Tecnología; publica una noticia de cada categoría. |

## 🖨️ Salida esperada

```text
[Portal] Nuevo artículo publicado en [Tecnología]: Lanzamiento del nuevo procesador cuántico.
-> Lector Carlos recibió notificación de [Tecnología]: "Lanzamiento del nuevo procesador cuántico."
-> Lector Sofía recibió notificación de [Tecnología]: "Lanzamiento del nuevo procesador cuántico."

[Portal] Nuevo artículo publicado en [Deportes]: ¡Final de la copa ganada en prórroga!
-> Lector Sofía recibió notificación de [Deportes]: "¡Final de la copa ganada en prórroga!"
```

## 📚 Conceptos practicados

- Observer basado en tópicos o categorías.
- Uso de `Map` con listas de suscriptores.
- Notificación selectiva según el interés del observador.
- Suscripción múltiple de un mismo lector.

## CAPTURA DE PANTALLA DE LA CONSOLA
![img.png](img.png)