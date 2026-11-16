package ejercitacion_3_e_2_factory_method.ejercicio07;

public class BotonMovil implements WidgetVisual {
    @Override
    public void dibujar() {
        System.out.println("[Mobile 390x844] Dibujando Botón táctil amplio (340x52px) de alto contraste.");
    }

    @Override
    public void manejarEvento() {
        System.out.println("[Mobile] Toque capacitivo detectado.");
    }
}