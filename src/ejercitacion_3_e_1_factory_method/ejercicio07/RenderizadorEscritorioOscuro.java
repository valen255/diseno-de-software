package ejercitacion_3_e_1_factory_method.ejercicio07;

public class RenderizadorEscritorioOscuro extends RenderizadorUI {
    @Override
    public ComponenteUI crearComponentePrincipal() {
        return new BotonOscuroEscritorio();
    }
}