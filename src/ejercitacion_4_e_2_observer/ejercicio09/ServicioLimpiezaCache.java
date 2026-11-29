package ejercitacion_4_e_2_observer.ejercicio09;

public class ServicioLimpiezaCache implements AlertaServidorListener {
    @Override
    public void onAlerta(String severidad, String detalle) {
        System.out.println("  -> [CacheCleaner] Liberando bloques de memoria RAM por: " + detalle);
    }
}