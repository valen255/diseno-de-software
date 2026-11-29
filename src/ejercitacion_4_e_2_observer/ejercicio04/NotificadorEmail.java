package ejercitacion_4_e_2_observer.ejercicio04;

public class NotificadorEmail implements PrecioObserver {
    @Override
    public void onBajadaPrecio(String producto, double anterior, double nuevo, double porcentajeRebaja) {
        System.out.println("[Email] 📧 ¡Tu favorito '" + producto + "' bajó un " + String.format("%.1f", porcentajeRebaja) + "%! Antes: $" + anterior + " -> Ahora: $" + nuevo);
    }
}