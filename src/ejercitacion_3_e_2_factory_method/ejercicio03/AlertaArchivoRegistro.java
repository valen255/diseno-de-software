package ejercitacion_3_e_2_factory_method.ejercicio03;

import java.time.LocalDateTime;

public class AlertaArchivoRegistro implements CanalAlerta {
    private final String rutaLog;

    public AlertaArchivoRegistro(String rutaLog) {
        this.rutaLog = rutaLog;
    }

    @Override
    public void emitirAlerta(String mensaje) {
        System.out.println("[LOG FILE -> " + rutaLog + "] " + LocalDateTime.now() + " - " + mensaje);
    }
}