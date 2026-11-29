# Ejercicio 03 — Auditoría de cambios de empleados

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio03`
**Clase ejecutable:** `MainEjercicio03`

## 🎯 Objetivo

Registrar las altas, modificaciones y bajas de empleados en dos destinos de auditoría distintos sin acoplar el gestor de empleados a ninguno de ellos.

## 🧩 Contexto / problema

Recursos Humanos necesita trazabilidad de cada operación. La auditoría puede enviarse a la consola, a un archivo de bitácora o a cualquier otro destino futuro, y el gestor no debería cambiar cuando se agrega o quita un destino.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `AuditoriaObserver` | Interfaz con `registrarEvento(String mensajeAccion)`. |
| `GestorEmpleados` | Sujeto observado; dispara eventos de alta, modificación y baja. |
| `ModuloConsola` | Escribe el evento de auditoría en la consola. |
| `ModuloArchivoBitacora` | Simula el guardado del evento en `log.txt`. |
| `MainEjercicio03` | Registra ambos auditores, realiza un alta y luego quita el auditor de archivo antes de modificar. |

## 🖨️ Salida esperada

```text
--- Operación 1 ---
[AUDITORÍA CONSOLA] 🖥️ ALTA: Se registró un nuevo empleado: Ana Pérez
[AUDITORÍA ARCHIVO] 📁 Guardando en log.txt -> ALTA: Se registró un nuevo empleado: Ana Pérez

--- Operación 2 (Quitando auditor de archivo temporalmente) ---
[AUDITORÍA CONSOLA] 🖥️ MODIFICACIÓN: Se actualizaron los datos del empleado: Ana Pérez
```

## 📚 Conceptos practicados

- Observer aplicado a una bitácora de auditoría.
- Eventos de dominio con mensajes descriptivos.
- Alta y baja de auditores en tiempo de ejecución.
- Separación de responsabilidades entre gestión y registro.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)