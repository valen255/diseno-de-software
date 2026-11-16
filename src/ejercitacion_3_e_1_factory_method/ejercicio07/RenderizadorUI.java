package ejercitacion_3_e_1_factory_method.ejercicio07;

public abstract class RenderizadorUI {
    public abstract ComponenteUI crearComponentePrincipal();

    public void dibujarPantalla() {
        ComponenteUI componente = crearComponentePrincipal();
        componente.renderizar();
        componente.interactuar();
    }
}