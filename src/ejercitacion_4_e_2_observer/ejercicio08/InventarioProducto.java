package ejercitacion_4_e_2_observer.ejercicio08;

import java.util.ArrayList;
import java.util.List;

public class InventarioProducto {
    private String sku;
    private int cantidad;
    private List<InventarioObserver> oyentes = new ArrayList<>();

    public InventarioProducto(String sku, int cantidadInicial) {
        this.sku = sku;
        this.cantidad = cantidadInicial;
    }

    public void agregarOyente(InventarioObserver obs) { oyentes.add(obs); }
    public void removerOyente(InventarioObserver obs) { oyentes.remove(obs); }

    public void modificarStock(int delta) {
        this.cantidad += delta;
        notificarCambio();
    }

    private void notificarCambio() {
        for (InventarioObserver obs : oyentes) {
            obs.onStockActualizado(sku, cantidad);
        }
    }
}