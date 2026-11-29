package ejercitacion_4_e_2_observer.ejercicio08;

public interface InventarioObserver {
    void onStockActualizado(String sku, int stockActual);
}