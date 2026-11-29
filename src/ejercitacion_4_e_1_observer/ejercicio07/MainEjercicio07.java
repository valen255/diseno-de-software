package ejercitacion_4_e_1_observer.ejercicio07;

public class MainEjercicio07 {
    public static void main(String[] args) {
        PortalNoticias portal = new PortalNoticias();

        Lector carlos = new Lector("Carlos");
        Lector sofia = new Lector("Sofía");

        portal.suscribir("Tecnología", carlos);
        portal.suscribir("Deportes", sofia);
        portal.suscribir("Tecnología", sofia); // Sofía se suscribe a dos tópicos

        portal.publicarArticulo("Tecnología", "Lanzamiento del nuevo procesador cuántico.");
        portal.publicarArticulo("Deportes", "¡Final de la copa ganada en prórroga!");
    }
}