package ejercitacion_3_e_2_factory_method.ejercicio01;

public class MainEjercicio01 {
    public static void main(String[] args) {
        CreadorPerfil regEstudiante = new CreadorPerfilEstudiante();
        regEstudiante.registrarYMostrar("Valentina Quiroga");

        CreadorPerfil regDocente = new CreadorPerfilDocente();
        regDocente.registrarYMostrar("Lic. Ignacio Fontaine");
    }
}