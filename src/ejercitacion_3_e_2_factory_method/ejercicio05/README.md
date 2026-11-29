# Ejercicio 05 — Despliegue de enemigos en un videojuego

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio05`
**Clase ejecutable:** `MainEjercicio05`

##  Objetivo

Generar oleadas de enemigos de distintos tipos (soldados o drones) mediante fábricas concretas, aplicando un proceso común de despliegue que asigna el comportamiento táctico.

## 🧩 Contexto / problema

Un juego necesita poblar el mapa con enemigos variados. Si el generador de oleadas instanciara cada tipo con condicionales, agregar un nuevo enemigo o cambiar su táctica obligaría a modificar el núcleo del juego.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Enemigo` | Interfaz con `asignarComportamientoTactico()` y `mostrarEstado()`. |
| `SoldadoRaso` | Enemigo terrestre con salud 100, daño 15 y velocidad 4.5. |
| `DronCombate` | Enemigo aéreo con salud 65, daño 28 y velocidad 9.2. |
| `GeneradorEnemigos` | Creador abstracto con `crearEnemigo()` y `desplegarEnMapa()`. |
| `GeneradorSoldados` / `GeneradorDrones` | Fábricas concretas. |
| `MainEjercicio05` | Despliega una oleada compuesta por soldados y drones. |


## 🖨️ Salida esperada

```text
SOLDADO RASO    | Salud: 100 | Daño: 15 | Vel: 4,5 | Táctica: Cobertura terrestre y avance en escuadra
DRON DE COMBATE | Salud: 65 | Daño: 28 | Vel: 9,2 | Táctica: Flanqueo aéreo rápido y ráfagas láser
SOLDADO RASO    | Salud: 100 | Daño: 15 | Vel: 4,5 | Táctica: Cobertura terrestre y avance en escuadra
```

El separador decimal puede variar según la configuración regional de la JVM.

## 📚 Conceptos practicados

- Factory Method para entidades de juego.
- Método plantilla de creación y configuración.
- Polimorfismo en una colección de generadores.
- Extensión de tipos de enemigo sin tocar el generador base.

## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)