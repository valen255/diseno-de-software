package ejercitacion_3_e_1_factory_method.ejercicio07;

public class RenderizadorMovilMinimalista extends RenderizadorUI {
    @Override
    public ComponenteUI crearComponentePrincipal() {
        return new BotonMinimalistaMovil();
    }
}