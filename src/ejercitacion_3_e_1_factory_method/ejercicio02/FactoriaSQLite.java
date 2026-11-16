package ejercitacion_3_e_1_factory_method.ejercicio02;

public class FactoriaSQLite extends FactoriaConexion {
    @Override
    public ConexionMotorBD crearConexion() {
        return new ConexionSQLite("./datos/local.db");
    }
}