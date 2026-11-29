# Ejercicio 05 — Reservas de sala de lectura con capacidad limitada

**Unidad:** Ejercitación 2.2 — Singleton aplicado a una biblioteca
**Paquete:** `ejercitacion_2_e_2_singleton.ejercicio05`
**Clase ejecutable:** `MainEjercicio05`

##  Objetivo

Gestionar de forma centralizada y thread-safe las reservas de una sala de lectura con capacidad máxima de 10 personas, evitando sobrecupo y reservas duplicadas.

## 🧩 Contexto / problema

Varios socios pueden intentar reservar al mismo tiempo desde distintos canales. El control de cupo debe ser global y atómico: una plaza no puede asignarse dos veces ni superarse el límite de la sala.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `GestorSalaLectura` | Singleton thread-safe con `volatile` y doble verificación. |
| `CAPACIDAD_MAXIMA = 10` | Límite fijo de la sala. |
| `HashSet<String> sociosReservados` | Identifica reservas activas y evita duplicados. |
| `reservarLugar(idSocio)` | Método `synchronized`; comprueba duplicado y capacidad antes de agregar. |
| `cancelarReserva(idSocio)` | Libera una plaza solo si existe. |
| `getLugaresDisponibles()` / `getReservasActivas()` | Consultas sincronizadas; la segunda devuelve una copia. |
| `MainEjercicio05` | Lanza 30 solicitudes concurrentes con un pool de 15 hilos. |

## 🖨️ Salida esperada

```text
[RESERVADO] SOCIO-1 obtuvo lugar.
[RESERVADO] SOCIO-2 obtuvo lugar.
... (hasta 10 reservas exitosas, en orden no determinista)

Total reservas activas (máx 10): 10
Lugares disponibles (mín 0): 0
Cancelar inexistente: false
Lugares tras cancelar inexistente: 0
```

## 📚 Conceptos practicados

- Singleton thread-safe.
- Sección crítica y operaciones atómicas.
- Control de capacidad y duplicados.
- Copias defensivas en consultas concurrentes.
- Pruebas de estrés con `ExecutorService`.


 ## CAPTURA DE PANTALLA DE LA CONSOLA 
![img.png](img.png)