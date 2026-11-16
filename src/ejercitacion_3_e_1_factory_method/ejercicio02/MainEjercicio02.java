package ejercitacion_3_e_1_factory_method.ejercicio02;

public class MainEjercicio02 {
    public static void main(String[] args) {
        String motorConfigurado = "POSTGRES"; // Simulando parámetro de configuración

        FactoriaConexion factoria = motorConfigurado.equalsIgnoreCase("SQLITE")
                ? new FactoriaSQLite()
                : new FactoriaPostgreSQL();

        factoria.probarEntornoBD();
    }
}