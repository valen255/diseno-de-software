package ejercitacion_2_e_2_singleton.ejercicio09;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MainEjercicio09 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(10);
        String[] sectores = {"Recepción", "Facturación", "Archivo"};

        for (int i = 1; i <= 30; i++) {
            final int num = i;
            pool.submit(() -> {
                ColaImpresion cola = ColaImpresion.getInstance();
                String sector = sectores[num % 3];
                cola.encolarDocumento(new DocumentoImpresion("DOC-" + num, "Informe_" + num + ".pdf", sector, (num % 5) + 1));
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        ColaImpresion gestor = ColaImpresion.getInstance();
        while (gestor.procesarSiguiente() != null) {
            // Procesando secuencialmente
        }

        System.out.println("\nTotal trabajos procesados exactamente una vez: " + gestor.generarInformeProcesados().size());
    }
}