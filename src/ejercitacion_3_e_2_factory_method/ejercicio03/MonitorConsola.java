package ejercitacion_3_e_2_factory_method.ejercicio03;

public class MonitorConsola extends MonitorServidor {
    @Override
    public CanalAlerta crearCanalAlerta() {
        return new AlertaConsola();
    }
}