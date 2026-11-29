# Ejercicio 01 — Evento de clic en un botón

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio01`
**Clase ejecutable:** `MainEjercicio01`

## 🎯 Objetivo

Notificar el clic de un botón a la ventana principal y al registrador de interacciones, sin que el componente visual conozca a sus oyentes.

## 🧩 Contexto / problema

En una interfaz gráfica, un botón puede disparar varias acciones: ejecutar la operación de la ventana y dejar trazabilidad para analítica. El botón debe emitir el evento y cada interesado decidir qué hacer.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ClickObserver` | Interfaz con `onClick(String nombreBoton)`. |
| `Boton` | Sujeto observado; representa un botón con etiqueta y notifica en `simularClic`. |
| `VentanaPrincipal` | Ejecuta la acción asociada al botón. |
| `LoggerInteracciones` | Registra el clic para auditoría de UI. |
| `MainEjercicio01` | Crea el botón «Guardar Cambios», registra ambos oyentes y simula el clic. |

## 🖨️ Salida esperada

```text
[Componente Botón] Usuario hizo clic en: 'Guardar Cambios'
[Ventana Principal] Ejecutando acción asociada al botón: Guardar Cambios
[Registro UI] Clic capturado en botón 'Guardar Cambios'
```

## 📚 Conceptos practicados

- Observer aplicado a eventos de interfaz.
- Sujeto que representa un componente de UI.
- Múltiples oyentes para un mismo clic.
- Separación entre emisión del evento y lógica de respuesta.

## CAPTURA DE PANTALLA DE LA CONSOLA

![img.png](img.png)