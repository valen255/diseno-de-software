package ejercitacion_3_e_1_factory_method.ejercicio02;

public abstract class FactoriaConexion {
    public abstract ConexionMotorBD crearConexion();

    public void probarEntornoBD() {
        ConexionMotorBD conexion = crearConexion();
        conexion.conectar();
        conexion.ejecutarConsultaPrueba("SELECT 1;");
    }
}