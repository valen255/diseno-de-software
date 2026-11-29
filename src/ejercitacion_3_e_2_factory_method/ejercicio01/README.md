# Ejercicio 01 — Perfiles de usuario con permisos por rol

**Unidad:** Ejercitación 3.2 — Patrón Factory Method
**Paquete:** `ejercitacion_3_e_2_factory_method.ejercicio01`
**Clase ejecutable:** `MainEjercicio01`

##  Objetivo

Crear perfiles de usuario con roles y permisos distintos (estudiante o docente) mediante fábricas concretas, manteniendo un flujo común de registro y visualización.

## 🧩 Contexto / problema

Un sistema educativo debe asignar permisos según el rol. Si el registro construyera cada perfil con condicionales, agregar un rol nuevo (administrador, tutor) obligaría a modificar el flujo y duplicar la lógica de presentación.

## 🏗️ Diseño

| Elemento | Rol |
|---|---|
| `PerfilUsuario` | Interfaz con `getRol()` y `getPermisosBasicos()`. |
| `PerfilEstudiante` | Rol `ESTUDIANTE` con permisos de consulta, entrega y participación. |
| `PerfilDocente` | Rol `DOCENTE` con permisos de creación, calificación y administración. |
| `CreadorPerfil` | Creador abstracto con `crearPerfil()` y `registrarYMostrar(nombreUsuario)`. |
| `CreadorPerfilEstudiante` / `CreadorPerfilDocente` | Fábricas concretas. |
| `MainEjercicio01` | Registra un estudiante y un docente. |



## 🖨️ Salida esperada

```text
Usuario: Valentina Quiroga | Rol: ESTUDIANTE | Permisos: [VER_CURSOS, ENTREGAR_TAREAS, PARTICIPAR_FOROS]
Usuario: Lic. Ignacio Fontaine | Rol: DOCENTE | Permisos: [CREAR_CURSOS, CALIFICAR_ENTREGAS, ADMINISTRAR_FOROS]
```

## 📚 Conceptos practicados

- Factory Method para crear objetos de dominio con roles.
- Permisos encapsulados en cada producto.
- Método plantilla de registro.
- Extensión a nuevos roles sin modificar el creador.

## CAPTURA DE PANTALLA EN LA CONSOLA 
![img.png](img.png)