# Ejercicio 02 — Almacenamiento local o en la nube

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio02`
**Clase ejecutable:** `MainEjercicio02`

## Objetivo

Guardar y recuperar archivos multimedia en almacenamiento local o en la nube mediante fábricas concretas, permitiendo elegir el destino según la preferencia del usuario sin cambiar la lógica de respaldo.

## 🧩 Contexto / problema

Una aplicación multimedia puede guardar archivos en disco o en un bucket S3. Si el código de respaldo conociera ambos destinos, tendría condicionales y detalles de infraestructura mezclados con la lógica de negocio.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `RepositorioArchivos` | Interfaz con `guardar(nombre, contenido)` y `recuperar(nombre)`. |
| `AlmacenamientoLocal` | Producto que usa un directorio base del disco. |
| `AlmacenamientoNube` | Producto que usa una URL de bucket S3. |
| `FactoriaRepositorio` | Creador abstracto con `crearRepositorio()` y `respaldarMultimedia(archivo, datos)`. |
| `FactoriaAlmacenamientoLocal` / `FactoriaAlmacenamientoNube` | Fábricas concretas. |
| `MainEjercicio02` | Elige la nube según `preferenciaUsuario`. |



## 🖨️ Salida esperada

```text
[CLOUD S3] Subiendo 'presentacion.mp4' (1024 bytes) a https://storage.miapp.cloud/media
[CLOUD S3] Descargando 'presentacion.mp4' desde https://storage.miapp.cloud/media
```

Si se cambia la preferencia a `LOCAL`, se usa `C:/MultimediaApp/Archivos`.

## 📚 Conceptos practicados

- Factory Method para infraestructura de almacenamiento.
- Productos con configuración propia (ruta o bucket).
- Inyección de dependencias a través de la fábrica.
- Interfaz común para operaciones de E/S.

## CAPTURA DE PANTALLA DE LA CONSOLA 
![img.png](img.png)