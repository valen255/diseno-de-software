package ejercitacion_2_e_1_singleton.ejercicio04;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class CacheMemoria {
    private static volatile CacheMemoria instancia;
    private final Map<String, Object> almacenamiento;

    private CacheMemoria() {
        System.out.println("[CACHE] Inicializando repositorio en memoria por primera vez...");
        this.almacenamiento = new ConcurrentHashMap<>();
    }

    public static CacheMemoria getInstance() {
        if (instancia == null) {
            synchronized (CacheMemoria.class) {
                if (instancia == null) {
                    instancia = new CacheMemoria();
                }
            }
        }
        return instancia;
    }

    public void guardar(String clave, Object valor) {
        almacenamiento.put(clave, valor);
    }

    public Object obtener(String clave) {
        return almacenamiento.get(clave);
    }

    public boolean existe(String clave) {
        return almacenamiento.containsKey(clave);
    }

    public void actualizar(String clave, Object nuevoValor) {
        if (!existe(clave)) {
            throw new IllegalArgumentException("No se puede actualizar: clave inexistente (" + clave + ")");
        }
        almacenamiento.put(clave, nuevoValor);
    }

    public void eliminar(String clave) {
        almacenamiento.remove(clave);
    }
}