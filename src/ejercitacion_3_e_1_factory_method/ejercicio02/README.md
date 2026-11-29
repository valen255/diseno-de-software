# Ejercicio 02 — Fábricas de conexión a motores de base de datos

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio02`
**Clase ejecutable:** `MainEjercicio02`

##  Objetivo

Crear conexiones a distintos motores de base de datos (PostgreSQL o SQLite) mediante fábricas concretas, de modo que el código de prueba de entorno desconozca la tecnología elegida.

## 🧩 Contexto / problema

Una aplicación puede ejecutarse contra PostgreSQL en producción y SQLite en desarrollo. Si el código cliente instanciara las conexiones directamente, cambiar de motor obligaría a modificar y recompilar la lógica de negocio.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ConexionMotorBD` | Interfaz con `conectar()` y `ejecutarConsultaPrueba(query)`. |
| `ConexionPostgreSQL` | Producto concreto con host y puerto. |
| `ConexionSQLite` | Producto concreto con ruta de archivo embebido. |
| `FactoriaConexion` | Creador abstracto con `crearConexion()` y el método `probarEntornoBD()`. |
| `FactoriaPostgreSQL` / `FactoriaSQLite` | Fábricas concretas que configuran los datos de conexión. |
| `MainEjercicio02` | Elige la fábrica según un parámetro de configuración simulado. |


## 🖨️ Salida esperada

```text
[PostgreSQL] Conectando al servidor 192.168.1.50:5432
[PostgreSQL Query] Ejecutando: SELECT 1;
```

Si se cambia `motorConfigurado` a `SQLITE`, la salida usa la base embebida `./datos/local.db`.

## 📚 Conceptos practicados

- Factory Method para seleccionar implementaciones de infraestructura.
- Configuración por parámetro frente a `new` disperso.
- Abstracción de detalles de conexión.
- Polimorfismo de fábricas y productos.

## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)