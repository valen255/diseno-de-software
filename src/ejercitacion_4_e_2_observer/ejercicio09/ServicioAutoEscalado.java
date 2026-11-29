package ejercitacion_4_e_2_observer.ejercicio09;

public class ServicioAutoEscalado implements AlertaServidorListener {
    @Override
    public void onAlerta(String severidad, String detalle) {
        System.out.println("  -> [AutoScaling] Levantando nueva instancia de contenedor por: " + detalle);
    }
}