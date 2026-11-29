# Ejercicio 08 — Registro único de movimientos de insumos

**Unidad:** Ejercitación 2.2 — Singleton aplicado a un hospital
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio08`
**Clase ejecutable:** `MainEjercicio08`

##  Objetivo

Centralizar los movimientos de entrada y salida de insumos hospitalarios para calcular saldos confiables y evitar que un sector retire más unidades de las disponibles.

## 🧩 Contexto / problema

Depósito, consultorios y laboratorio mueven el mismo stock. Sin un registro compartido, cada sector tendría una visión parcial y podrían generarse salidas sin respaldo, dejando saldos negativos.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `TipoMovimiento` | Enumeración `ENTRADA` / `SALIDA`. |
| `MovimientoInsumo` | Registra insumo, tipo, cantidad, sector y fecha. |
| `RegistroInsumos` | Singleton con la lista de movimientos. |
| `registrarMovimiento(...)` | Valida cantidad positiva y, en salidas, verifica saldo suficiente. |
| `calcularSaldo(codigoInsumo)` | Suma entradas y resta salidas del insumo. |
| `obtenerHistorialCompleto()` | Devuelve la lista no modificable. |
| `filtrar(insumo, sector)` | Consulta movimientos por ambos criterios. |
| `MainEjercicio08` | Depósito, consultorios y laboratorio comparten el registro. |

## 🖨️ Salida esperada

```text
Saldo actual GUANTES-M: 300
=== HISTORIAL COMPLETO ===
[2026-11-16] ENTRADA | Insumo: GUANTES-M | Cant: 500 | Sector: Depósito
[2026-11-16] SALIDA | Insumo: GUANTES-M | Cant: 120 | Sector: Consultorios
[2026-11-16] SALIDA | Insumo: GUANTES-M | Cant: 80 | Sector: Laboratorio
```

La fecha varía según el día de ejecución.

## 📚 Conceptos practicados

- Singleton como libro mayor de inventario.
- Cálculo de saldo por suma algebraica.
- Validación de stock antes de una salida.
- Enumeraciones para tipos de movimiento.
- Filtros combinados con streams.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)