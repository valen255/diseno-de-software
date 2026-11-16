package ejercitacion_3_e_1_factory_method.ejercicio01;

public class CreadorTextoPlano extends CreadorDocumento {
    @Override
    public Documento crearDocumento() {
        return new DocumentoTextoPlano();
    }
}