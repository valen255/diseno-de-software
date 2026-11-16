package ejercitacion_3_e_2_factory_method.ejercicio03;

public class MonitorArchivo extends MonitorServidor {
    @Override
    public CanalAlerta crearCanalAlerta() {
        return new AlertaArchivoRegistro("/var/log/monitoreo_alertas.log");
    }
}