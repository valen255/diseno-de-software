package ejercitacion_2_e_1_singleton.ejercicio03;

public class MainEjercicio03 {
    public static void main(String[] args) {
        Logger.getInstance().info("Aplicación iniciada correctamente.");
        Logger.getInstance().warning("Memoria caché al 80% de su capacidad.");
        Logger.getInstance().error("Fallo al conectar con el servicio externo.");
    }
}