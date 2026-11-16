package ejercitacion_3_e_2_factory_method.ejercicio03;

public abstract class MonitorServidor {
    public abstract CanalAlerta crearCanalAlerta();

    public void reportarIncidente(String detalle) {
        CanalAlerta canal = crearCanalAlerta();
        canal.emitirAlerta(detalle);
    }
}