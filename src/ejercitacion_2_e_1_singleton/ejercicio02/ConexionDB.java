package ejercitacion_2_e_1_singleton.ejercicio02;

public class ConexionDB {
    private static ConexionDB instancia;
    private boolean conectada;
    private final String url;

    private ConexionDB() {
        this.url = "jdbc:mysql://localhost:3306/sistema_db";
        abrirConexion();
    }

    public static ConexionDB getInstance() {
        if (instancia == null) {
            instancia = new ConexionDB();
        }
        return instancia;
    }

    private void abrirConexion() {
        this.conectada = true;
        System.out.println("[DB] Conexión física abierta hacia: " + url);
    }

    public void ejecutarConsulta(String sql) {
        if (!conectada) throw new IllegalStateException("La conexión está cerrada.");
        System.out.println("[DB SELECT] Ejecutando: " + sql);
    }

    public void ejecutarActualizacion(String sql) {
        if (!conectada) throw new IllegalStateException("La conexión está cerrada.");
        System.out.println("[DB UPDATE] Ejecutando: " + sql);
    }

    public boolean isConectada() {
        return conectada;
    }
}