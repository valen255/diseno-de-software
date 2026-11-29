# Ejercicio 05 — Domótica con sensor fotoeléctrico

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio05`
**Clase ejecutable:** `MainEjercicio05`

## 🎯 Objetivo

Adaptar las persianas motorizadas y las luces interiores al nivel de luminosidad exterior detectado por un sensor fotoeléctrico.

## 🧩 Contexto / problema

En una vivienda inteligente, el sensor mide lux y varios actuadores deben responder con umbrales propios: con mucha luz conviene cerrar persianas y atenuar luces; con poca luz, abrir persianas y encender las luces.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `LuminosidadObserver` | Interfaz con `onCambioLuz(int lux)`. |
| `SensorFotoelectrico` | Sujeto observado; vincula actuadores y notifica cada medición. |
| `PersianasMotorizadas` | Cierra las persianas con más de 800 lux y las abre en caso contrario. |
| `LucesInteriores` | Atenúa o enciende la iluminación según el mismo umbral. |
| `MainEjercicio05` | Simula un mediodía soleado con 950 lux y un atardecer nublado con 200 lux. |

## 🖨️ Salida esperada

```text
[Sensor Solar] Nivel de luz exterior detectado: 950 lux
[Persianas] 🪟 Luz solar intensa. Cerrando persianas al 80%.
[Luces Interiores] 💡 Atenuando iluminación artificial al 10% para ahorrar energía.

[Sensor Solar] Nivel de luz exterior detectado: 200 lux
[Persianas] 🪟 Luz moderada/baja. Abriendo persianas completamente.
[Luces Interiores] 💡 Encendiendo luces interiores al 90%.
```

## 📚 Conceptos practicados

- Observer en un sistema IoT de sensor y actuadores.
- Umbrales de luminosidad en cada observador.
- Difusión de una medición a múltiples dispositivos.
- Desacoplamiento entre sensado y control.

## CAPTURA DE PANTALLA DE LA CONSOLA


![img.png](img.png)