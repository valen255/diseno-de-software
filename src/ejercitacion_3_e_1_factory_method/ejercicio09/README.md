# Ejercicio 09 — Conectores IoT con registro de fábricas

**Unidad:** Ejercitación 3.1 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_1_factory_method.ejercicio09`
**Clase ejecutable:** `MainEjercicio09`

##  Objetivo

Crear conectores IoT para distintos protocolos (MQTT, HTTP y CoAP) usando un registro dinámico de fábricas, validar la seguridad de cada canal y llevar métricas de los canales inicializados.

## 🧩 Contexto / problema

Una planta industrial puede comunicarse por MQTT, HTTP u otros protocolos. El código cliente no debería tener un `switch` creciente por protocolo ni conocer las clases concretas; además, cada protocolo impone requisitos de seguridad distintos.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ConectorIoT` | Interfaz con `inicializarCanal`, `enviarTelemetria` y `getProtocolo`. |
| `ConectorMQTT`, `ConectorHTTP`, `ConectorCoAP` | Productos concretos con validaciones propias. |
| `FactoriaIoT` | Creador abstracto y registro estático `Map<String, Supplier<FactoriaIoT>>`. |
| `FactoriaMQTT`, `FactoriaHTTP`, `FactoriaCoAP` | Fábricas concretas. |
| `obtenerCanalOperativo(protocolo, endpoint, token)` | Busca la fábrica, crea el conector, inicializa el canal y actualiza métricas. |
| `imprimirMetricasEstado()` | Muestra cuántos canales se inicializaron por protocolo. |
| `MainEjercicio09` | Abre un canal MQTT y otro HTTP, envía telemetría y consulta métricas. |


## 🖨️ Salida esperada

```text
[MQTT Broker] Suscrito a tcp://broker.planta:8883 con TLS activo.
[MQTT Publish] {"temp": 24.7}
[HTTPS REST] Sesión establecida con https://api.planta.io/v1
[HTTPS POST] {"presion": 1013}
=== MÉTRICAS DE CANALES IOT INICIALIZADOS ===
Protocolo MQTT: 1 canales activos
Protocolo HTTPS: 1 canales activos
```

El orden de las métricas puede variar por el `ConcurrentHashMap`.

## 📚 Conceptos practicados

- Factory Method con registro de fábricas y `Supplier`.
- Principio abierto/cerrado: nuevos protocolos sin modificar el cliente.
- Validaciones de seguridad por producto.
- Métricas concurrentes con `AtomicInteger`.
- Manejo de protocolos no soportados.

## CAPTURA DE PANTALLA EN LA CONSOLA 

![img.png](img.png)