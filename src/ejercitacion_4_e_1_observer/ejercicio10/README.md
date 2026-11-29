# Ejercicio 10 — Actualización de perfil de riesgo bancario

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio10`
**Clase ejecutable:** `MainEjercicio10` (definida en `MainEjercicio.java`)

## 🎯 Objetivo

Notificar a los subsistemas de cumplimiento legal, prevención de lavado y reportes regulatorios cuando cambia el nivel de riesgo de un cliente bancario, aislando los fallos de cada uno.

## 🧩 Contexto / problema

Un cambio de riesgo obliga a varias áreas de compliance a evaluar al cliente. Si un subsistema falla, los demás deben seguir notificándose y el banco necesita saber cuáles respondieron correctamente.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `RiesgoObserver` | Interfaz con `getNombreSubsistema()` y `evaluarRiesgo(clienteId, nivelRiesgo)`. |
| `ClienteBancario` | Sujeto observado; actualiza el riesgo y notifica con `try/catch` por observador. |
| `CumplimientoLegal` | Verifica las normativas aplicables al cliente. |
| `PrevencionLavado` | Analiza el historial de transacciones del cliente. |
| `ReporteRegulatorio` | Genera el legajo para auditoría externa. |
| `MainEjercicio10` | Registra los tres subsistemas y cambia el perfil de riesgo de `BAJO` a `ALTO`. |

## 🖨️ Salida esperada

```text
--- Actualizando perfil a ALTO RIESGO ---

[Cliente CLI-44552] Cambio de perfil de riesgo detectado -> ALTO
    -> [Legal] Verificando normativas para cliente CLI-44552 (Riesgo: ALTO)
  [Audit] ✓ Cumplimiento Legal notificado exitosamente.
    -> [PLA] Analizando transacciones históricas de CLI-44552
  [Audit] ✓ Prevención de Lavado de Dinero (PLA) notificado exitosamente.
    -> [Reportes] Generando legajo regulatorio para auditoría externa.
  [Audit] ✓ Generador de Reportes Regulatorios notificado exitosamente.
```

## 📚 Conceptos practicados

- Observer con metadatos del observador (`getNombreSubsistema`).
- Aislamiento de fallos para que un error no corte la notificación.
- Flujo de compliance con múltiples áreas interesadas.
- Registro de auditoría de las notificaciones exitosas.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)