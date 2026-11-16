package ejercitacion_3_e_2_factory_method.ejercicio07;

public class BotonEscritorio implements WidgetVisual {
    @Override
    public void dibujar() {
        System.out.println("[Desktop 1920x1080] Dibujando Botón compacto (120x36px) con atajo de teclado.");
    }

    @Override
    public void manejarEvento() {
        System.out.println("[Desktop] Clic izquierdo detectado.");
    }
}