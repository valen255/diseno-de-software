package ejercitacion_4_e_2_observer.ejercicio01;

public class MainEjercicio01 {
    public static void main(String[] args) {
        Boton btnGuardar = new Boton("Guardar Cambios");

        btnGuardar.agregarOyente(new VentanaPrincipal());
        btnGuardar.agregarOyente(new LoggerInteracciones());

        btnGuardar.simularClic();
    }
}