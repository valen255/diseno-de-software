package ejercitacion_3_e_1_factory_method.ejercicio01;

public class DocumentoEnriquecido implements Documento {
    @Override
    public void abrir() {
        System.out.println("[RTF/DOCX] Abriendo documento enriquecido con estilos y fuentes...");
    }

    @Override
    public void renderizar(String contenido) {
        System.out.println("Contenido Enriquecido: ***" + contenido.toUpperCase() + "***");
    }
}