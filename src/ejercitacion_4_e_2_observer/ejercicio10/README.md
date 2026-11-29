# Ejercicio 10 — Riesgo corporativo y auditoría regulatoria

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio10`
**Clase ejecutable:** `MainEjercicio10`

## 🎯 Objetivo

Notificar a prevención de lavado, análisis legal y al regulador internacional cuando cambia el riesgo de una cuenta corporativa, devolviendo un registro de auditoría inmutable.

## 🧩 Contexto / problema

Una alteración del perfil de riesgo corporativo debe quedar auditada por varias entidades. El proceso necesita saber qué entidad respondió bien y cuál falló, sin exponer una lista modificable del registro.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `CumplimientoObserver` | Interfaz con `getNombreEntidad()` y `auditarCambioRiesgo(cuenta, nuevoNivel)`. |
| `CuentaCorporativa` | Sujeto observado; usa `CopyOnWriteArrayList`, notifica con `try/catch` y devuelve una lista no modificable. |
| `PrevencionLavadoDinero` | Escanea las transferencias internacionales de la cuenta. |
| `AnalisisLegalCorporativo` | Revisa cláusulas contractuales y jurisdicción. |
| `OrganismoRegulatorioInternacional` | Recibe el reporte oficial del cambio. |
| `MainEjercicio10` | Cambia el riesgo de `MODERADO` a `CRÍTICO` y muestra el registro de auditoría. |

## 🖨️ Salida esperada

```text
[Cuenta Corporativa CORP-90012] Alteración de riesgo -> CRÍTICO
  [PLA] Escaneando transferencias internacionales de cuenta CORP-90012
  [Legal] Revisando cláusulas contractuales y jurisdicción para riesgo: CRÍTICO
  [Regulador Global] Reporte oficial recibido para cuenta CORP-90012

--- Registro Inmutable de Auditoría ---
 * OK -> Unidad PLA (Prevención Lavado)
 * OK -> Departamento Análisis Legal
 * OK -> Regulador Financiero Global
```

## 📚 Conceptos practicados

- Observer con registro de auditoría por entidad.
- Resultado inmutable mediante `Collections.unmodifiableList`.
- Aislamiento de fallos en la notificación.
- Estructuras concurrentes para observadores.
- Flujo de cumplimiento regulatorio corporativo.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)