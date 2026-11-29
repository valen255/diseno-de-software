# Ejercicio 07 — Notificaciones de streaming por canal

**Unidad:** Ejercitación 4.2 — Patrón Observer aplicado
**Paquete:** `ejercitacion_4_e_2_observer.ejercicio07`
**Clase ejecutable:** `MainEjercicio07`

## 🎯 Objetivo

Avisar a los espectadores suscriptos cuando un canal de streaming publica un video nuevo, permitiendo seguir varios canales a la vez.

## 🧩 Contexto / problema

Una plataforma agrupa suscriptores por canal. Cada usuario elige qué canales seguir y debe recibir solo las novedades de esos canales, sin que la plataforma conozca detalles de cada espectador.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `SuscriptorObserver` | Clase abstracta con `recibirAlertaVideo(nombreCanal, tituloVideo)`. |
| `PlataformaStreaming` | Sujeto observado; mantiene un `Map` de canal a lista de suscriptores. |
| `UsuarioEspectador` | Observador con nombre de usuario que recibe las alertas. |
| `MainEjercicio07` | Lucas sigue JavaMaster; Martina sigue ProGaming y JavaMaster; se sube un video en cada canal. |

## 🖨️ Salida esperada

```text
[Streaming] El canal 'JavaMaster' subió: "Patrones de Diseño en 10 minutos"
-> Notificación emergente para @lucas_dev: [JavaMaster] publicó 'Patrones de Diseño en 10 minutos'
-> Notificación emergente para @marti_games: [JavaMaster] publicó 'Patrones de Diseño en 10 minutos'

[Streaming] El canal 'ProGaming' subió: "Final Mundial en Vivo"
-> Notificación emergente para @marti_games: [ProGaming] publicó 'Final Mundial en Vivo'
```

## 📚 Conceptos practicados

- Observer implementado con una clase abstracta en lugar de interfaz.
- Suscripción por canal mediante un mapa de listas.
- Notificación selectiva a los seguidores de cada canal.
- Un observador suscripto a múltiples sujetos.

## CAPTURA DE PANTALLA DE LA CONSOLA

 ![img.png](img.png)