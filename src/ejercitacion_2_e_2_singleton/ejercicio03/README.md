# Ejercicio 03 — Catálogo único de libros

**Unidad:** Ejercitación 2.2 — Singleton aplicado a una biblioteca
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio03`
**Clase ejecutable:** `MainEjercicio03`

##  Objetivo

Administrar un catálogo de libros único para toda la biblioteca, con alta de ejemplares, actualización de disponibilidad y búsquedas por título o autor.

## 🧩 Contexto / problema

Si el personal y los socios consultaran catálogos diferentes, un libro recién agregado podría no aparecer en la pantalla de consulta. El catálogo debe ser una fuente de datos compartida y consistente.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Libro` | Entidad con código, título, autor y cantidad de ejemplares. |
| `CatalogoLibros` | Singleton que guarda los libros en un `LinkedHashMap` para conservar el orden de alta. |
| `agregarLibro(...)` | Valida código, título, cantidad no negativa y unicidad del código. |
| `actualizarEjemplares(codigo, cantidad)` | Modifica la disponibilidad; falla si el libro no existe. |
| `buscarPorTituloOAutor(criterio)` | Búsqueda parcial sin distinguir mayúsculas. |
| `listarTodos()` | Devuelve una colección no modificable. |
| `MainEjercicio03` | Simula las pantallas de personal y de consulta. |


## 🖨️ Salida esperada

```text
Consulta inmediata desde pantalla de usuario:
[L001] 'Refactoring' - Martin Fowler (Disponibles: 4)
[L002] 'Design Patterns' - Erich Gamma (Disponibles: 2)

Búsqueda por autor 'Gamma' en pantalla consulta:
[L002] 'Design Patterns' - Erich Gamma (Disponibles: 5)
```

## 📚 Conceptos practicados

- Singleton como repositorio en memoria.
- `Map` con clave de negocio y orden de inserción.
- Validación de entradas y unicidad.
- Búsquedas con streams.
- Exposición segura de colecciones.


## CAPTURA DE PANTALLA DE LA CONSOLA 

![img.png](img.png)