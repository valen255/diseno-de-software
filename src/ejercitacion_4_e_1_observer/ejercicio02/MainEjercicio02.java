package ejercitacion_4_e_1_observer.ejercicio02;

public class MainEjercicio02 {
    public static void main(String[] args) {
        MotorReproduccion reproductor = new MotorReproduccion();

        reproductor.registrarObservador(new BarraInferior());
        reproductor.registrarObservador(new VentanaMiniatura());
        reproductor.registrarObservador(new WidgetPantallaPrincipal());

        System.out.println("--- Iniciando reproducción ---");
        reproductor.reproducir("Bohemian Rhapsody - Queen");

        System.out.println("\n--- Pausando audio ---");
        reproductor.pausar();

        System.out.println("\n--- Deteniendo reproductor ---");
        reproductor.detener();
    }
}