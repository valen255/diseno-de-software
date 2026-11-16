package ejercitacion_2_e_1_singleton.ejercicio03;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static volatile Logger instancia;
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private Logger() {}

    public static Logger getInstance() {
        if (instancia == null) {
            synchronized (Logger.class) {
                if (instancia == null) {
                    instancia = new Logger();
                }
            }
        }
        return instancia;
    }

    private synchronized void escribir(String nivel, String mensaje) {
        String timestamp = LocalDateTime.now().format(FORMATO);
        System.out.printf("[%s] [%s] %s%n", timestamp, nivel, mensaje);
    }

    public void info(String mensaje) {
        escribir("INFO", mensaje);
    }

    public void warning(String mensaje) {
        escribir("WARNING", mensaje);
    }

    public void error(String mensaje) {
        escribir("ERROR", mensaje);
    }
}