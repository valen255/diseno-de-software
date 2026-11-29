package ejercitacion_4_e_2_observer.ejercicio02;

public class MainEjercicio02 {
    public static void main(String[] args) {
        MonitorRed monitor = new MonitorRed();
        monitor.suscribir(new IconoBarraHerramientas());
        monitor.suscribir(new TextoBarraEstado());

        System.out.println("--- Cambiando a Conectado ---");
        monitor.cambiarEstado("Conectado");

        System.out.println("\n--- Cambiando a Intermitente ---");
        monitor.cambiarEstado("Intermitente");

        System.out.println("\n--- Cambiando a Desconectado ---");
        monitor.cambiarEstado("Desconectado");
    }
}