package ejercitacion_2_e_1_singleton.ejercicio09;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainEjercicio09 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(10);

        for (int i = 0; i < 1200; i++) {
            final long latencia = (i % 50) + 10;
            pool.submit(() -> {
                ColectorMetricas colector = ColectorMetricas.getInstance();
                colector.incrementarOperacion("API_LOGIN");
                colector.registrarLatencia(latencia);
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println(ColectorMetricas.getInstance().exportarResumen());
    }
}