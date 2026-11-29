# Ejercicio 10 — Auditoría de seguridad con Singleton tipo enum

**Unidad:** Ejercitación 2.1 — Patrón Singleton
**Paquete:** `ejercitacion_2_e_1_singleton.ejercicio10`
**Clase ejecutable:** `MainEjercicio10`

##  Objetivo

Registrar de forma centralizada y segura los eventos críticos de una aplicación, generando una traza cronológica, secuencial e inmutable que varios operadores pueden consultar.

## 🧩 Contexto / problema

Las acciones sensibles (transferencias, accesos, cambios de permisos) deben quedar auditadas. Si cada módulo guardara su propio registro, se perdería el orden global y sería imposible reconstruir una secuencia confiable. Además, la traza no debe poder modificarse desde afuera.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `AuditorSeguridad` | Singleton implementado como `enum` con una única constante `INSTANCIA`. |
| `registrarEvento(idSesion, accion)` | Método `synchronized`; valida datos, incrementa la secuencia y agrega el evento. |
| `EventoAuditoria` | Clase inmutable con secuencia, `Instant`, sesión y acción. |
| `contadorSecuencia` | Garantiza numeración global creciente. |
| `consultarTrazaCompleta()` | Devuelve una copia no modificable de la lista. |
| `MainEjercicio10` | Registra 15 eventos desde 5 hilos concurrentes. |


## 🖨️ Salida esperada

```text
Total registros auditados: 15
=== TRAZA CRONOLÓGICA INMUTABLE ===
#0001 | 2026-11-16T13:45:10.123Z | Sesión: SES-104 | Acción: Transferencia autorizada por operador #4
#0002 | 2026-11-16T13:45:10.124Z | Sesión: SES-105 | Acción: Transferencia autorizada por operador #5
#0003 | 2026-11-16T13:45:10.124Z | Sesión: SES-101 | Acción: Transferencia autorizada por operador #1
...
#0015 | 2026-11-16T13:45:10.130Z | Sesión: SES-112 | Acción: Transferencia autorizada por operador #12
```

La secuencia siempre va de 1 a 15, pero el orden en que los hilos obtienen los números es no determinista: el operador #1 puede quedar registrado en cualquier posición.

## 📚 Conceptos practicados

- Singleton con `enum`: serialización segura y protección frente a reflexión.
- Inmutabilidad y copias defensivas.
- Secuencias globales y auditoría.
- Sincronización de colecciones no concurrentes.
- Validación de datos obligatorios.


## CAPTURA DE PANTALLA EN CONSOLA 

![img.png](img.png)