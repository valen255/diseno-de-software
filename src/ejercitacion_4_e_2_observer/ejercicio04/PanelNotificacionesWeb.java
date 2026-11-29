package ejercitacion_4_e_2_observer.ejercicio04;

public class PanelNotificacionesWeb implements PrecioObserver {
    @Override
    public void onBajadaPrecio(String producto, double anterior, double nuevo, double porcentajeRebaja) {
        System.out.println("[Panel Web] 🔔 Descuento detectado en '" + producto + "': -$" + String.format("%.2f", (anterior - nuevo)));
    }
}