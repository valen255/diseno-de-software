package ejercitacion_4_e_2_observer.ejercicio04;

public interface PrecioObserver {
    void onBajadaPrecio(String producto, double precioAnterior, double precioNuevo, double porcentajeRebaja);
}