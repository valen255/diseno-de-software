package ejercitacion_3_e_2_factory_method.ejercicio01;

import java.util.List;

public class PerfilEstudiante implements PerfilUsuario {
    @Override
    public String getRol() {
        return "ESTUDIANTE";
    }

    @Override
    public List<String> getPermisosBasicos() {
        return List.of("VER_CURSOS", "ENTREGAR_TAREAS", "PARTICIPAR_FOROS");
    }
}