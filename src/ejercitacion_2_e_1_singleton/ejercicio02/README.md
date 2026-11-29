# Ejercicio 02 — Conexión única a base de datos

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio02`
**Clase ejecutable:** `MainEjercicio02`

## 🎯 Objetivo

Garantizar que toda la aplicación utilice un único canal de conexión a la base de datos, evitando abrir conexiones físicas redundantes y centralizando las operaciones SQL.

## 🧩 Contexto / problema

Abrir una conexión nueva por cada módulo consume recursos, complica el cierre ordenado y puede provocar inconsistencia en el estado de la sesión. La conexión debe ser un recurso compartido.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ConexionDB` | Singleton que representa la conexión física al motor MySQL. |
| Constructor privado | Abre la conexión una sola vez e imprime el aviso correspondiente. |
| `getInstance()` | Crea la instancia de forma perezosa y la reutiliza. |
| `ejecutarConsulta(sql)` | Ejecuta una operación de lectura; valida que la conexión esté abierta. |
| `ejecutarActualizacion(sql)` | Ejecuta una operación de escritura bajo la misma conexión. |
| `MainEjercicio02` | Simula los módulos de usuarios y ventas compartiendo el canal. |


## 🖨️ Salida esperada

```text
[DB] Conexión física abierta hacia: jdbc:mysql://localhost:3306/sistema_db
[DB SELECT] Ejecutando: SELECT * FROM usuarios
[DB UPDATE] Ejecutando: UPDATE stock SET cantidad = 10 WHERE id = 5
¿Es exactamente el mismo canal de conexión?: true
```

## 📚 Conceptos practicados

- Singleton como administrador de un recurso costoso.
- Inicialización perezosa.
- Reutilización de una conexión lógica frente a múltiples conexiones físicas.
- Validación de estado antes de operar.

# CAPTURA DE PANTALLA DE LA CONSOLA 

![img_1.png](img_1.png)