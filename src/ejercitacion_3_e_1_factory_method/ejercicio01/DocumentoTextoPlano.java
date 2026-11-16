package ejercitacion_3_e_1_factory_method.ejercicio01;

public class DocumentoTextoPlano implements Documento {
    @Override
    public void abrir() {
        System.out.println("[TXT] Abriendo archivo de texto plano sin formato...");
    }

    @Override
    public void renderizar(String contenido) {
        System.out.println("Contenido TXT: " + contenido);
    }
}