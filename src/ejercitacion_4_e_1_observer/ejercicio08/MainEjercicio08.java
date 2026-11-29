package ejercitacion_4_e_1_observer.ejercicio08;

public class MainEjercicio08 {
    public static void main(String[] args) {
        Tarea tarea = new Tarea("Diseñar Base de Datos");

        tarea.agregarOyente(new NotificadorCorreo());
        tarea.agregarOyente(new ModuloEstadisticas());

        System.out.println("--- Cambiando estado de tarea ---");
        tarea.cambiarEstado("EN PROGRESO");

        System.out.println("\n--- Finalizando tarea ---");
        tarea.cambiarEstado("COMPLETADA");
    }
}