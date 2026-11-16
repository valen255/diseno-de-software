package ejercitacion_2_e_2_singleton.ejercicio09;

import java.util.*;

public class ColaImpresion {
    private static volatile ColaImpresion instancia;
    private final Queue<DocumentoImpresion> colaPendientes;
    private final List<DocumentoImpresion> procesados;

    private ColaImpresion() {
        this.colaPendientes = new LinkedList<>();
        this.procesados = new ArrayList<>();
    }

    public static ColaImpresion getInstance() {
        if (instancia == null) {
            synchronized (ColaImpresion.class) {
                if (instancia == null) {
                    instancia = new ColaImpresion();
                }
            }
        }
        return instancia;
    }

    public synchronized void encolarDocumento(DocumentoImpresion doc) {
        colaPendientes.offer(doc);
    }

    public synchronized DocumentoImpresion procesarSiguiente() {
        DocumentoImpresion doc = colaPendientes.poll();
        if (doc != null) {
            System.out.println("Imprimiendo -> " + doc);
            procesados.add(doc);
        }
        return doc;
    }

    public synchronized List<DocumentoImpresion> generarInformeProcesados() {
        return Collections.unmodifiableList(new ArrayList<>(procesados));
    }
}