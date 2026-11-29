package ejercitacion_4_e_1_observer.ejercicio07;

public class Lector implements LectorObserver {
    private String nombre;

    public Lector(String nombre) { this.nombre = nombre; }

    @Override
    public void recibirNoticia(String categoria, String tituloNoticia) {
        System.out.println("-> Lector " + nombre + " recibió notificación de [" + categoria + "]: \"" + tituloNoticia + "\"");
    }
}