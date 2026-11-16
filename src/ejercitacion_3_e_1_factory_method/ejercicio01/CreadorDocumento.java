package ejercitacion_3_e_1_factory_method.ejercicio01;

public abstract class CreadorDocumento {
    public abstract Documento crearDocumento();

    public void procesarNuevoDocumento(String contenido) {
        Documento doc = crearDocumento();
        doc.abrir();
        doc.renderizar(contenido);
    }
}