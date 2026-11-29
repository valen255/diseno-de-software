# Ejercicio 01 — Configuración global con Singleton

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio01`
**Clase ejecutable:** `MainEjercicio01`

##  Objetivo

Centralizar la configuración de una aplicación en una única instancia compartida, de modo que todos los módulos lean los mismos parámetros y la carga inicial se realice una sola vez.

## 🧩 Contexto / problema

Si cada módulo cargara su propia configuración, podrían existir valores duplicados o inconsistentes (por ejemplo, dos versiones distintas del mismo parámetro). Se necesita un punto de acceso global y controlado.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `AppConfig` | Singleton. Guarda las propiedades en un `HashMap` y controla que la carga inicial ocurra una sola vez. |
| `AppConfig.getInstance()` | Devuelve siempre la misma instancia; la crea de forma perezosa (*lazy*) la primera vez. |
| `cargarConfiguracionInicial(...)` | Carga el mapa de parámetros y marca la configuración como cargada. Si se intenta recargar, solo emite un aviso. |
| `obtenerParametro(clave)` | Devuelve el valor asociado o `CLAVE_NO_ENCONTRADA`. |
| `MainEjercicio01` | Simula dos módulos (inicio y reportes) que comparten la configuración. |


## 🖨️ Salida esperada

```text
Misma instancia: true
Host BD: localhost:3306
Versión: 1.0.4
```

## 📚 Conceptos practicados

- Patrón Singleton con inicialización perezosa.
- Constructor privado y atributo estático.
- Estado global controlado y carga única.
- Separación entre configuración y módulos consumidores.


## CAPTURA DE PANTALLA DE LA CONSOLA 

![img.png](img.png)