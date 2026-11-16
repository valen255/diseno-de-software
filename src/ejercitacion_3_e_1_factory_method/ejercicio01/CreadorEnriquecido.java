package ejercitacion_3_e_1_factory_method.ejercicio01;

public class CreadorEnriquecido extends CreadorDocumento {
    @Override
    public Documento crearDocumento() {
        return new DocumentoEnriquecido();
    }
}