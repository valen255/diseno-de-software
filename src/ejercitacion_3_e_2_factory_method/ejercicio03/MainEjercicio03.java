package ejercitacion_3_e_2_factory_method.ejercicio03;

public class MainEjercicio03 {
    public static void main(String[] args) {
        MonitorServidor monitor1 = new MonitorConsola();
        monitor1.reportarIncidente("Uso de CPU superior al 92% en Nodo-01");

        MonitorServidor monitor2 = new MonitorArchivo();
        monitor2.reportarIncidente("Disco /dev/sda1 alcanzó el 88% de ocupación");
    }
}