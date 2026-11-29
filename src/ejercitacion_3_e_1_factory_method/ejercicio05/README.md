# Ejercicio 05 — Reclutamiento de personajes de rol

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio05`
**Clase ejecutable:** `MainEjercicio05`

## Objetivo

Crear distintos tipos de héroe (guerrero, mago, arquero) mediante fábricas concretas, aplicando un proceso común de reclutamiento que equipa al personaje con su arma inicial.

## 🧩 Contexto / problema

Un videojuego necesita generar personajes con estadísticas y equipo propio. Si el código de reclutamiento usara condicionales por clase, agregar un nuevo arquetipo requeriría modificar el flujo existente y duplicar lógica de equipamiento.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Personaje` | Interfaz con `equiparArmaInicial()` y `mostrarFicha()`. |
| `Guerrero`, `Mago`, `Arquero` | Productos concretos con vida, ataque, defensa y arma. |
| `CreadorPersonaje` | Creador abstracto con `crearPersonaje()` y `reclutarHeroe()`. |
| `CreadorGuerrero`, `CreadorMago`, `CreadorArquero` | Fábricas concretas. |
| `MainEjercicio05` | Recorre una lista de creadores y recluta un héroe de cada tipo. |


## 🖨️ Salida esperada

```text
GUERRERO | Vida: 150 | Ataque: 25 | Defensa: 20 | Equipo: Espada Bastarda y Escudo de Hierro
MAGO     | Vida: 80 | Ataque: 40 | Defensa: 8 | Equipo: Báculo de Cristal Arcano
ARQUERO  | Vida: 110 | Ataque: 32 | Defensa: 12 | Equipo: Arco Largo de Fresno y Carcaj
```

## 📚 Conceptos practicados

- Factory Method con productos que exponen comportamiento propio.
- Método plantilla para un proceso de creación y configuración.
- Polimorfismo sobre una colección de fábricas.
- Extensión de arquetipos sin modificar el creador.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)