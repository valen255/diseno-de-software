package ejercitacion_4_e_2_observer.ejercicio04;

public class MainEjercicio04 {
    public static void main(String[] args) {
        ProductoCatalogo auriculares = new ProductoCatalogo("Auriculares Noise Cancelling", 200.0);

        auriculares.agregarInteresado(new NotificadorEmail());
        auriculares.agregarInteresado(new PanelNotificacionesWeb());

        auriculares.actualizarPrecio(210.0); // Sube: no notifica
        auriculares.actualizarPrecio(150.0); // Baja 25%: notifica
    }
}