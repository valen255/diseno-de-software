package ejercitacion_2_e_1_singleton.ejercicio05;

public class ControladorPuertoSerial {
    private static volatile ControladorPuertoSerial instancia;
    private boolean ocupado;
    private String ultimoEstado;

    private ControladorPuertoSerial() {
        this.ocupado = false;
        this.ultimoEstado = "LISTO_EN_ESPERA";
    }

    public static ControladorPuertoSerial getInstance() {
        if (instancia == null) {
            synchronized (ControladorPuertoSerial.class) {
                if (instancia == null) {
                    instancia = new ControladorPuertoSerial();
                }
            }
        }
        return instancia;
    }

    public synchronized boolean estaDisponible() {
        return !ocupado;
    }

    public synchronized void enviarComando(String comando) {
        if (ocupado) {
            throw new IllegalStateException("Puerto COM1 ocupado. Comando rechazado: " + comando);
        }
        ocupado = true;
        ultimoEstado = "EJECUTANDO: " + comando;
        System.out.println("[HARDWARE COM1] " + ultimoEstado);
        // Simulamos liberación tras ejecutar
        ocupado = false;
        ultimoEstado = "COMPLETADO: " + comando;
    }

    public synchronized String leerEstado() {
        return ultimoEstado;
    }
}