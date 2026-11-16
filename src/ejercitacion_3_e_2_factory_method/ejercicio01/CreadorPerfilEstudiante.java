package ejercitacion_3_e_2_factory_method.ejercicio01;

public class CreadorPerfilEstudiante extends CreadorPerfil {
    @Override
    public PerfilUsuario crearPerfil() {
        return new PerfilEstudiante();
    }
}