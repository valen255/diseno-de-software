package ejercitacion_3_e_1_factory_method.ejercicio02;

public class ConexionSQLite implements ConexionMotorBD {
    private final String rutaArchivo;

    public ConexionSQLite(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void conectar() {
        System.out.println("[SQLite] Conectando a base embebida en: " + rutaArchivo);
    }

    @Override
    public void ejecutarConsultaPrueba(String query) {
        System.out.println("[SQLite Query] Ejecutando: " + query);
    }
}