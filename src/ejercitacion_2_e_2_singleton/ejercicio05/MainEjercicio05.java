package ejercitacion_2_e_2_singleton.ejercicio05;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainEjercicio05 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(15);

        for (int i = 1; i <= 30; i++) {
            final String socio = "SOCIO-" + i;
            executor.submit(() -> {
                GestorSalaLectura gestor = GestorSalaLectura.getInstance();
                boolean exito = gestor.reservarLugar(socio);
                if (exito) {
                    System.out.println("[RESERVADO] " + socio + " obtuvo lugar.");
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        GestorSalaLectura gestorFinal = GestorSalaLectura.getInstance();
        System.out.println("\nTotal reservas activas (máx 10): " + gestorFinal.getReservasActivas().size());
        System.out.println("Lugares disponibles (mín 0): " + gestorFinal.getLugaresDisponibles());

        System.out.println("Cancelar inexistente: " + gestorFinal.cancelarReserva("SOCIO-999"));
        System.out.println("Lugares tras cancelar inexistente: " + gestorFinal.getLugaresDisponibles());
    }
}