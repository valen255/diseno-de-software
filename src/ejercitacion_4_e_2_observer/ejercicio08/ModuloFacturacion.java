package ejercitacion_4_e_2_observer.ejercicio08;

public class ModuloFacturacion implements InventarioObserver {
    @Override
    public void onStockActualizado(String sku, int stockActual) {
        System.out.println("[Facturación] Sincronizando disponibilidad fiscal para SKU " + sku + " (Stock: " + stockActual + ")");
    }
}