# Ejercicio 05 — Sensor de humo y respuesta coordinada

**Unidad:** Ejercitación 4.1 — Patrón Observer
**Paquete:** `ejercitacion_4_e_1_observer.ejercicio05`
**Clase ejecutable:** `MainEjercicio05`

## 🎯 Objetivo

Coordinar la respuesta de la central de alarmas, el sistema de rociadores y la conserjería cuando un sensor detecta humo en un sector del edificio.

## 🧩 Contexto / problema

Un sistema de emergencia debe activar varios subsistemas independientes a partir de un único evento. El sensor no puede depender de las clases concretas de cada actuador ni asumir cuántos existen.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `SensorObserver` | Interfaz con `actualizarAlerta(String ubicacionSensor)`. |
| `SensorHumo` | Sujeto observado; conoce su ubicación, registra receptores y dispara la alerta. |
| `CentralAlarmas` | Emite las sirenas generales. |
| `SistemaRociadores` | Activa las válvulas de agua en la zona afectada. |
| `ServicioConserjeria` | Llama a bomberos y coordina la evacuación. |
| `MainEjercicio05` | Registra los tres receptores y simula una detección de humo. |

## 🖨️ Salida esperada

```text
[SENSOR] 🔥 ¡HUMO DETECTADO en Planta 3 - Ala Norte!
[Central de Alarmas] 🚨 Emitiendo sirenas generales por emergencia en: Planta 3 - Ala Norte
[Sistema Rociadores] 💧 Activando válvulas de agua en la zona: Planta 3 - Ala Norte
[Conserjería] 📞 Llamando a bomberos y evacuando planta: Planta 3 - Ala Norte
```

## 📚 Conceptos practicados

- Observer como mecanismo de difusión de una emergencia.
- Múltiples observadores independientes sobre un mismo sujeto.
- Evento con contexto compartido, como la ubicación del sensor.
- Bajo acoplamiento entre sensores y actuadores.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)