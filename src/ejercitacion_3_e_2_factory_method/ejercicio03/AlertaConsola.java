package ejercitacion_3_e_2_factory_method.ejercicio03;

import java.time.LocalTime;

public class AlertaConsola implements CanalAlerta {
    @Override
    public void emitirAlerta(String mensaje) {
        System.err.println("[CONSOLA - " + LocalTime.now() + "] ALERTA SERVIDOR: " + mensaje);
    }
}