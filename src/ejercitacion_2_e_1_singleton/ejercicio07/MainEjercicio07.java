package ejercitacion_2_e_1_singleton.ejercicio07;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainEjercicio07 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService terminales = Executors.newFixedThreadPool(4);

        for (int i = 1; i <= 8; i++) {
            final int id = i;
            terminales.submit(() -> {
                ColaImpresionRed.getInstance().encolar("Contrato_" + id + ".pdf", "Usuario_" + id);
            });
        }

        terminales.shutdown();
        terminales.awaitTermination(3, TimeUnit.SECONDS);

        ColaImpresionRed central = ColaImpresionRed.getInstance();
        while (central.pendientes() > 0) {
            central.procesarSiguiente();
        }
    }
}