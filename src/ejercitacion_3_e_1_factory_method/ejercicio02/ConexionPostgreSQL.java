package ejercitacion_3_e_1_factory_method.ejercicio02;

public class ConexionPostgreSQL implements ConexionMotorBD {
    private final String host;
    private final int puerto;

    public ConexionPostgreSQL(String host, int puerto) {
        this.host = host;
        this.puerto = puerto;
    }

    @Override
    public void conectar() {
        System.out.println("[PostgreSQL] Conectando al servidor " + host + ":" + puerto);
    }

    @Override
    public void ejecutarConsultaPrueba(String query) {
        System.out.println("[PostgreSQL Query] Ejecutando: " + query);
    }
}