# Ejercicio 09 — Sensores de hardware con registro de protocolos

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio09`
**Clase ejecutable:** `MainEjercicio09`

##  Objetivo

Inicializar sensores industriales conectados por ModBus, I2C o SPI mediante un registro dinámico de fábricas, validando la configuración de cada bus y llevando métricas de dispositivos activos.

## 🧩 Contexto / problema

Una planta puede usar distintos buses de comunicación según el sensor. El código de adquisición no debería conocer las clases concretas ni crecer con un `switch` por protocolo; además, cada bus tiene rangos y parámetros válidos diferentes.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `SensorHardware` | Interfaz con `configurarBus(direccion, frecuencia)`, `leerValor()` y `getBusProtocolo()`. |
| `SensorModBus` | Valida dirección de esclavo entre 1 y 247. |
| `SensorI2C` | Valida dirección de 7 bits entre 0x08 y 0x77. |
| `SensorSPI` | Exige frecuencia de reloj positiva. |
| `FactoriaSensoresHardware` | Creador abstracto con registro estático de protocolos y métricas. |
| `FactoriaModBus`, `FactoriaI2C`, `FactoriaSPI` | Fábricas concretas. |
| `MainEjercicio09` | Inicializa un sensor ModBus y uno I2C, lee valores y muestra métricas. |

## 🖨️ Salida esperada

```text
[ModBus RTU] Esclavo 0x0C inicializado a 9600 baud.
Lectura ModBus: 23.8 °C
[Bus I2C] Dispositivo en 0x40 configurado a 400000 Hz.
Lectura I2C: 61.2 %
=== SENSORES ACTIVOS POR BUS ===
MODBUS: 1 dispositivo(s) inicializado(s)
I2C: 1 dispositivo(s) inicializado(s)
```

El orden de las métricas puede variar por el `ConcurrentHashMap`.

## 📚 Conceptos practicados

- Factory Method con registro de fábricas y `Supplier`.
- Validación de parámetros de hardware por protocolo.
- Métricas concurrentes con `AtomicInteger`.
- Extensión a nuevos buses sin modificar el cliente.

## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)