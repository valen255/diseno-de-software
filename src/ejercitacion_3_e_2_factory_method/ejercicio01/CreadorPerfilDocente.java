package ejercitacion_3_e_2_factory_method.ejercicio01;

public class CreadorPerfilDocente extends CreadorPerfil {
    @Override
    public PerfilUsuario crearPerfil() {
        return new PerfilDocente();
    }
}