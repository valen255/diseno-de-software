# Ejercicio 03 — Alertas de monitoreo por consola o archivo

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio03`
**Clase ejecutable:** `MainEjercicio03`

##  Objetivo

Reportar incidentes de servidores por distintos canales (consola o archivo de log) mediante fábricas concretas, manteniendo un flujo único de monitoreo y alerta.

## 🧩 Contexto / problema

Un monitor debe avisar cuando la CPU o el disco superan umbrales. Según el entorno, la alerta puede ir a la consola o a un archivo de registro. Si el monitor conociera ambos canales, el código de detección quedaría acoplado a la salida.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `CanalAlerta` | Interfaz con `emitirAlerta(mensaje)`. |
| `AlertaConsola` | Producto que escribe en `System.err` con hora. |
| `AlertaArchivoRegistro` | Producto que simula escribir en un archivo de log con fecha y hora. |
| `MonitorServidor` | Creador abstracto con `crearCanalAlerta()` y `reportarIncidente(detalle)`. |
| `MonitorConsola` / `MonitorArchivo` | Fábricas concretas. |
| `MainEjercicio03` | Reporta un incidente de CPU por consola y uno de disco por archivo. |

## 🖨️ Salida esperada

```text
[CONSOLA - 10:30:05.123] ALERTA SERVIDOR: Uso de CPU superior al 92% en Nodo-01
[LOG FILE -> /var/log/monitoreo_alertas.log] 2026-11-16T10:30:05.123 - Disco /dev/sda1 alcanzó el 88% de ocupación
```

La primera línea se emite por `stderr`; el orden visual puede variar. Las marcas de tiempo incluyen fracciones de segundo.

## 📚 Conceptos practicados

- Factory Method para canales de notificación.
- Método plantilla de reporte de incidentes.
- Formateo de mensajes con fecha y hora.
- Bajo acoplamiento entre detección y salida.
 

## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)