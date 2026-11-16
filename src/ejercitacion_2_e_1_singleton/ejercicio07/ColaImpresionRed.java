package ejercitacion_2_e_1_singleton.ejercicio07;

import java.util.LinkedList;
import java.util.Queue;

public class ColaImpresionRed {
    private static volatile ColaImpresionRed instancia;
    private final Queue<TrabajoImpresion> cola;

    private ColaImpresionRed() {
        this.cola = new LinkedList<>();
    }

    public static ColaImpresionRed getInstance() {
        if (instancia == null) {
            synchronized (ColaImpresionRed.class) {
                if (instancia == null) {
                    instancia = new ColaImpresionRed();
                }
            }
        }
        return instancia;
    }

    public synchronized void encolar(String archivo, String autor) {
        TrabajoImpresion trabajo = new TrabajoImpresion(archivo, autor);
        cola.offer(trabajo);
        System.out.println("[ENCOLADO] " + trabajo);
    }

    public synchronized void procesarSiguiente() {
        TrabajoImpresion siguiente = cola.poll();
        if (siguiente == null) {
            System.out.println("[IMPRESORA] No hay documentos pendientes.");
            return;
        }
        System.out.println("[IMPRIMIENDO Y COMPLETADO] " + siguiente);
    }

    public synchronized int pendientes() {
        return cola.size();
    }
}