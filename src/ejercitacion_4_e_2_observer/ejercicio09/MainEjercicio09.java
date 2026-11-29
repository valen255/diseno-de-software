package ejercitacion_4_e_2_observer.ejercicio09;

public class MainEjercicio09 {
    public static void main(String[] args) {
        ServerEventBus bus = new ServerEventBus();

        bus.suscribir("CPU al 90%", new ServicioAutoEscalado());
        bus.suscribir("Memoria Insuficiente", new ServicioLimpiezaCache());

        bus.publicarAlerta("CPU al 90%", "CRÍTICA", "Nodo-Prod-01 alcanzó 94% de carga");
        bus.publicarAlerta("Memoria Insuficiente", "ALTA", "Heap JVM al 98% en Nodo-Prod-02");
    }
}