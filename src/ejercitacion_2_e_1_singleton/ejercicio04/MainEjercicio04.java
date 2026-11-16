package ejercitacion_2_e_1_singleton.ejercicio04;

public class MainEjercicio04 {
    public static void main(String[] args) {
        CacheMemoria cache1 = CacheMemoria.getInstance();
        cache1.guardar("user_10", "Valentina Quiroga - Admin");

        CacheMemoria cache2 = CacheMemoria.getInstance();
        System.out.println("¿Existe user_10?: " + cache2.existe("user_10"));
        System.out.println("Dato recuperado: " + cache2.obtener("user_10"));

        cache2.actualizar("user_10", "Valentina Quiroga - SuperAdmin");
        System.out.println("Dato actualizado desde cache1: " + cache1.obtener("user_10"));

        cache1.eliminar("user_10");
        System.out.println("¿Sigue existiendo?: " + cache2.existe("user_10"));
    }
}