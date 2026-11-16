package ejercitacion_3_e_2_factory_method.ejercicio07;

public class FrameworkEscritorio extends FrameworkUI {
    @Override
    public WidgetVisual crearWidget() {
        return new BotonEscritorio();
    }
}