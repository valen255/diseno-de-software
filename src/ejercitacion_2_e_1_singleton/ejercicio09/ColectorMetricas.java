package ejercitacion_2_e_1_singleton.ejercicio09;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.LongAdder;

public class ColectorMetricas {
    private static volatile ColectorMetricas instancia;
    private static final int MAX_REGISTROS_LATENCIA = 1000;

    // Contadores de alta concurrencia sin bloqueo global
    private final ConcurrentHashMap<String, LongAdder> contadores;
    private final ConcurrentLinkedQueue<Long> latenciasMs;

    private ColectorMetricas() {
        this.contadores = new ConcurrentHashMap<>();
        this.latenciasMs = new ConcurrentLinkedQueue<>();
    }

    public static ColectorMetricas getInstance() {
        if (instancia == null) {
            synchronized (ColectorMetricas.class) {
                if (instancia == null) {
                    instancia = new ColectorMetricas();
                }
            }
        }
        return instancia;
    }

    public void incrementarOperacion(String nombreOperacion) {
        contadores.computeIfAbsent(nombreOperacion, k -> new LongAdder()).increment();
    }

    public void registrarLatencia(long milisegundos) {
        // Estrategia de control de memoria: ventana deslizante si alcanza el umbral
        if (latenciasMs.size() >= MAX_REGISTROS_LATENCIA) {
            latenciasMs.poll();
        }
        latenciasMs.offer(milisegundos);
    }

    public String exportarResumen() {
        double promedioLatencia = latenciasMs.stream()
                .mapToLong(Long::longValue)
                .average()
                .orElse(0.0);

        StringBuilder sb = new StringBuilder("=== RESUMEN DE MÉTRICAS ===\n");
        for (Map.Entry<String, LongAdder> entry : contadores.entrySet()) {
            sb.append("Operación '").append(entry.getKey()).append("': ")
                    .append(entry.getValue().sum()).append(" ejecuciones\n");
        }
        sb.append(String.format("Latencia promedio (últimas %d muestras): %.2f ms",
                latenciasMs.size(), promedioLatencia));
        return sb.toString();
    }
}