package ejercitacion_3_e_1_factory_method.ejercicio02;

public class FactoriaPostgreSQL extends FactoriaConexion {
    @Override
    public ConexionMotorBD crearConexion() {
        return new ConexionPostgreSQL("192.168.1.50", 5432);
    }
}