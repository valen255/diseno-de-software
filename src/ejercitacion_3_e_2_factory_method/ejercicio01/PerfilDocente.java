package ejercitacion_3_e_2_factory_method.ejercicio01;

import java.util.List;

public class PerfilDocente implements PerfilUsuario {
    @Override
    public String getRol() {
        return "DOCENTE";
    }

    @Override
    public List<String> getPermisosBasicos() {
        return List.of("CREAR_CURSOS", "CALIFICAR_ENTREGAS", "ADMINISTRAR_FOROS");
    }
}