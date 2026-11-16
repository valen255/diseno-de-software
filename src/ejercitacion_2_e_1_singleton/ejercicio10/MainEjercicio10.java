package ejercitacion_2_e_1_singleton.ejercicio10;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainEjercicio10 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService operadores = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 15; i++) {
            final int op = i;
            operadores.submit(() -> {
                AuditorSeguridad.INSTANCIA.registrarEvento(
                        "SES-" + (100 + op),
                        "Transferencia autorizada por operador #" + op
                );
            });
        }

        operadores.shutdown();
        operadores.awaitTermination(3, TimeUnit.SECONDS);

        System.out.println("Total registros auditados: " + AuditorSeguridad.INSTANCIA.obtenerTotalRegistros());
        System.out.println("=== TRAZA CRONOLÓGICA INMUTABLE ===");
        AuditorSeguridad.INSTANCIA.consultarTrazaCompleta().forEach(System.out::println);
    }
}