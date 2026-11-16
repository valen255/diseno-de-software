package ejercitacion_3_e_2_factory_method.ejercicio07;

public abstract class FrameworkUI {
    public abstract WidgetVisual crearWidget();

    public void renderizarVista() {
        WidgetVisual widget = crearWidget();
        widget.dibujar();
        widget.manejarEvento();
    }
}