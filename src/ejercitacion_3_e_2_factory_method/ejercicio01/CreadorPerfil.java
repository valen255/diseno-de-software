package ejercitacion_3_e_2_factory_method.ejercicio01;

public abstract class CreadorPerfil {
    public abstract PerfilUsuario crearPerfil();

    public void registrarYMostrar(String nombreUsuario) {
        PerfilUsuario perfil = crearPerfil();
        System.out.println("Usuario: " + nombreUsuario + " | Rol: " + perfil.getRol()
                + " | Permisos: " + perfil.getPermisosBasicos());
    }
}