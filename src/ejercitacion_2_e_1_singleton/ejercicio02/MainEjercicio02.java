package ejercitacion_2_e_1_singleton.ejercicio02;

public class MainEjercicio02 {
    public static void main(String[] args) {
        ConexionDB moduloUsuarios = ConexionDB.getInstance();
        moduloUsuarios.ejecutarConsulta("SELECT * FROM usuarios");

        ConexionDB moduloVentas = ConexionDB.getInstance();
        moduloVentas.ejecutarActualizacion("UPDATE stock SET cantidad = 10 WHERE id = 5");

        System.out.println("¿Es exactamente el mismo canal de conexión?: " + (moduloUsuarios == moduloVentas));
    }
}