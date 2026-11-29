# Ejercicio 01 — Configuración única de la biblioteca

**Unidad:** Ejercitación 2.2 — Singleton aplicado a una biblioteca
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio01`
**Clase ejecutable:** `MainEjercicio01`

##  Objetivo

Centralizar los parámetros operativos de una biblioteca (nombre, máximo de libros por socio y plazo de devolución) en una única configuración compartida por todos los módulos.

## 🧩 Contexto / problema

Los módulos de préstamos y consultas deben aplicar las mismas reglas. Si cada uno tuviera su propia configuración, un socio podría recibir plazos o límites distintos según la pantalla utilizada.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ConfiguracionBiblioteca` | Singleton con los parámetros globales de la biblioteca. |
| Constructor privado | Establece valores por defecto: “Biblioteca Central”, 3 libros y 15 días. |
| `getInstance()` | Inicialización perezosa de la instancia. |
| Getters y setters | Acceso controlado a cada parámetro. |
| Setters con validación | Rechazan nombre vacío, cantidades no positivas o plazos inválidos. |
| `MainEjercicio01` | Dos módulos modifican y leen la misma configuración. |


## 🖨️ Salida esperada

```text
¿Ambos módulos comparten la misma instancia?: true
Nombre en Consultas: Biblioteca Municipal Santa Rosa
Máx libros en Consultas: 5
Plazo días en Consultas: 20
```

## 📚 Conceptos practicados

- Singleton con estado configurable.
- Validación de invariantes en setters.
- Fuente única de verdad para reglas de negocio.
- Separación entre configuración y módulos consumidores.


   ## CAPTURA DE PANTALLA EN CONSOLA 

![img.png](img.png)