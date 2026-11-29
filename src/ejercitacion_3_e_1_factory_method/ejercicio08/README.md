# Ejercicio 08 — Servicio de respaldo con compresores ZIP, GZ y TAR

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio08`
**Clase ejecutable:** `MainEjercicio08`

## Objetivo

Permitir que un servicio de respaldo comprima archivos con distintos algoritmos (ZIP, GZ o TAR) recibiendo una fábrica de compresores, sin acoplarse a ninguna implementación concreta.

## 🧩 Contexto / problema

El formato de respaldo puede depender del sistema operativo o de la configuración del usuario. Si el servicio instanciara cada compresor, cambiar el algoritmo requeriría modificarlo y duplicar el flujo de respaldo.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `Compresor` | Interfaz con `comprimir(rutaArchivo)`. |
| `CompresorZIP`, `CompresorGZ`, `CompresorTAR` | Productos concretos que simulan la compresión. |
| `FactoriaCompresor` | Creador abstracto con `crearCompresor()`. |
| `FactoriaZIP`, `FactoriaGZ`, `FactoriaTAR` | Fábricas concretas. |
| `ServicioRespaldo` | Recibe una `FactoriaCompresor` por constructor y ejecuta el respaldo. |
| `MainEjercicio08` | Respalda un proyecto con ZIP y un log con GZ. |


## 🖨️ Salida esperada

```text
[ZIP] Comprimiendo '/usuarios/documentos/proyecto' -> /usuarios/documentos/proyecto.zip
[GZIP] Comprimiendo flujo '/var/log/sistema.log' -> /var/log/sistema.log.gz
```

## 📚 Conceptos practicados

- Factory Method con inyección de la fábrica por constructor.
- Principio de inversión de dependencias.
- Productos intercambiables con una interfaz común.
- Extensión a nuevos formatos sin modificar el servicio.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)