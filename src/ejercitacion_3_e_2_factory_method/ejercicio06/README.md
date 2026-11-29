# Ejercicio 06 — Cotización logística con validaciones por transporte

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio06`
**Clase ejecutable:** `MainEjercicio06`

## Objetivo

Cotizar envíos con correo postal, envío expreso o retiro en sucursal mediante fábricas concretas, aplicando validaciones de destino y peso propias de cada servicio.

## 🧩 Contexto / problema

Cada operador logístico tiene tarifas, plazos y restricciones diferentes. Si la cotización usara condicionales por servicio, agregar un operador o cambiar una restricción afectaría el flujo central de ventas.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `ServicioTransporte` | Interfaz con `calcularEnvio(pesoKg, distanciaKm)`. |
| `CotizacionEnvio` | Resultado con servicio, costo total y días estimados. |
| `CorreoPostalTradicional` | Tarifa base + peso + distancia; 5 días; máximo 30 kg. |
| `EnvioExpresoPrivado` | Tarifa más alta; 1 día; máximo 50 kg. |
| `RetiroEnSucursal` | Sin costo ni entrega; solo disponible en Mendoza. |
| `LogisticaEnvioFactory` | Creador abstracto con `crearTransporte()`, `validarDestino(...)` y `cotizarOrden(...)`. |
| `FactoryCorreoTradicional`, `FactoryEnvioExpreso`, `FactoryRetiroSucursal` | Fábricas con sus validaciones. |
| `MainEjercicio06` | Cotiza un envío por cada servicio. |


## 🖨️ Salida esperada

```text
[Correo Postal Tradicional] Costo total: $4025,00 | Entrega estimada: 5 día(s)
[Envío Expreso Privado] Costo total: $9650,00 | Entrega estimada: 1 día(s)
[Retiro en Sucursal] Costo total: $0,00 | Entrega estimada: 0 día(s)
```

Cálculos: postal = 1500 + 4.5×200 + 650×2.5; expreso = 3500 + 2×450 + 1050×5; retiro = 0.

## 📚 Conceptos practicados

- Factory Method con validaciones específicas por fábrica.
- Métodos abstractos auxiliares usados por el método plantilla.
- Objetos de resultado (`CotizacionEnvio`).
- Políticas de negocio encapsuladas por producto.
 
## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)